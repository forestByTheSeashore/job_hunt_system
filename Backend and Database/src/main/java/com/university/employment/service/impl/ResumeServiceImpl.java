package com.university.employment.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.entity.Resume;
import com.university.employment.mapper.ResumeMapper;
import com.university.employment.service.ResumeService;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Resume service implementation.
 */
@Service
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, Resume> implements ResumeService {

    @Override
    @Transactional
    public void createResume(Resume resume) {
        if (resume.getStudentId() == null) {
            throw new RuntimeException("Student ID must not be null");
        }

        // If marked as the default resume, clear other defaults first.
        Integer isDefault = resume.getIsDefault();
        if (Objects.equals(isDefault, 1)) {
            clearDefaultFlag(resume.getStudentId());
        } else {
            // Automatically set as default if the student has no resume yet.
            long count = lambdaQuery()
                    .eq(Resume::getStudentId, resume.getStudentId())
                    .count();
            resume.setIsDefault(count == 0 ? 1 : 0);
        }

        resume.setCompleteness(calculateCompleteness(resume));
        save(resume);
    }

    @Override
    @Transactional
    public void updateResume(Resume resume) {
        if (resume.getId() == null || resume.getStudentId() == null) {
            throw new RuntimeException("Invalid parameters");
        }

        Resume existing = getOwnedResume(resume.getId(), resume.getStudentId());

        resume.setCompleteness(calculateCompleteness(resume));

        if (Objects.equals(resume.getIsDefault(), 1)) {
            clearDefaultFlag(resume.getStudentId());
            resume.setIsDefault(1);
        } else if (resume.getIsDefault() == null) {
            // Retain the original value when the default flag is not specified.
            resume.setIsDefault(existing.getIsDefault());
        }

        updateById(resume);
    }

    @Override
    public List<Resume> getStudentResumes(Long studentId) {
        LambdaQueryWrapper<Resume> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Resume::getStudentId, studentId)
               .orderByDesc(Resume::getIsDefault)
               .orderByDesc(Resume::getCreateTime);

        return list(wrapper);
    }

    @Override
    @Transactional
    public void setDefaultResume(Long resumeId, Long studentId) {
        getOwnedResume(resumeId, studentId);

        clearDefaultFlag(studentId);

        Resume resume = new Resume();
        resume.setId(resumeId);
        resume.setIsDefault(1);
        updateById(resume);
    }

    @Override
    public Integer calculateCompleteness(Resume resume) {
        int completeness = 0;
        
        // Basic information 20%
        if (StrUtil.isNotBlank(resume.getBasicInfo())) {
            completeness += 20;
        }
        
        // Education background 25%
        if (StrUtil.isNotBlank(resume.getEducationInfo())) {
            completeness += 25;
        }
        
        // Project experience 25%
        if (StrUtil.isNotBlank(resume.getProjectInfo())) {
            completeness += 25;
        }
        
        // Skills 15%
        if (StrUtil.isNotBlank(resume.getSkillInfo())) {
            completeness += 15;
        }
        
        // Awards 15%
        if (StrUtil.isNotBlank(resume.getAwardInfo())) {
            completeness += 15;
        }
        
        return Math.min(completeness, 100);
    }

    @Override
    public byte[] exportResumePdf(Long resumeId) {
        Resume resume = getById(resumeId);
        if (resume == null) {
            throw new RuntimeException("Resume not found");
        }

        try (PDDocument document = new PDDocument();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            PDFont contentFont = resolveContentFont(document);
            PDFont headingFont = contentFont;

            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float usableWidth = page.getMediaBox().getWidth() - 100;

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(headingFont, 18);
                contentStream.setLeading(22f);
                contentStream.newLineAtOffset(50, page.getMediaBox().getHeight() - 60);
                contentStream.showText(StrUtil.isNotBlank(resume.getTitle()) ? resume.getTitle() : "Resume");
                contentStream.newLine();

                contentStream.setLeading(18f);

                writeSection(contentStream, headingFont, contentFont, "Basic Information", resume.getBasicInfo(), usableWidth);
                writeSection(contentStream, headingFont, contentFont, "Education", resume.getEducationInfo(), usableWidth);
                writeSection(contentStream, headingFont, contentFont, "Projects", resume.getProjectInfo(), usableWidth);
                writeSection(contentStream, headingFont, contentFont, "Skills", resume.getSkillInfo(), usableWidth);
                writeSection(contentStream, headingFont, contentFont, "Awards", resume.getAwardInfo(), usableWidth);

                contentStream.endText();
            }

            document.save(outputStream);
            return outputStream.toByteArray();
        } catch (IOException ex) {
            throw new RuntimeException("Failed to export resume", ex);
        }
    }

    // /**
    //  * Resolve the content font, preferring system fonts with CJK support before falling back.
    //  */
    private PDFont resolveContentFont(PDDocument document) throws IOException {
        // Common CJK font candidates (Windows / macOS / Linux).
        List<String> candidates = Arrays.asList(
                System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts\\msyh.ttc",      // Microsoft YaHei
                System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts\\simhei.ttf",     // SimHei
                System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts\\simsun.ttc",     // SimSun
                System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts\\simfang.ttf",    // FangSong
                "/System/Library/Fonts/STHeiti Light.ttc",                                                      // macOS Heiti
                "/System/Library/Fonts/PingFang.ttc",                                                           // macOS PingFang
                "/usr/share/fonts/truetype/noto/NotoSansCJK-Regular.ttc",                                       // Linux Noto CJK
                "/usr/share/fonts/truetype/arphic/ukai.ttf",                                                    // Linux AR PL UKai
                "/usr/share/fonts/truetype/arphic/uming.ttc"                                                     // Linux AR PL UMing
        );

        for (String path : candidates) {
            if (StrUtil.isBlank(path)) continue;
            File f = new File(path);
            if (f.exists() && f.isFile()) {
                try {
                    return PDType0Font.load(document, f);
                } catch (Exception ignore) {
                    // Try the next candidate.
                }
            }
        }
        // Fallback: western fonts only; CJK glyphs render as squares.
        return PDType1Font.HELVETICA;
    }

    // private PDFont resolveContentFont(PDDocument document) throws IOException {
    //     for (String path : buildFontCandidateList()) {
    //         if (StrUtil.isBlank(path)) {
    //             continue;
    //         }
    //         File fontFile = new File(path);
    //         if (fontFile.exists()) {
    //             return PDType0Font.load(document, fontFile, true);
    //         }
    //     }
    //     return PDType1Font.HELVETICA;
    // }

    private List<String> buildFontCandidateList() {
        List<String> candidates = new ArrayList<>();
        String winDir = System.getenv("WINDIR");
        if (StrUtil.isNotBlank(winDir)) {
            candidates.add(winDir + "\\\\Fonts\\\\msyh.ttc");
            candidates.add(winDir + "\\\\Fonts\\\\msyh.ttf");
            candidates.add(winDir + "\\\\Fonts\\\\msyhbd.ttc");
            candidates.add(winDir + "\\\\Fonts\\\\simhei.ttf");
            candidates.add(winDir + "\\\\Fonts\\\\simfang.ttf");
        }

        candidates.addAll(Arrays.asList(
                "/System/Library/Fonts/PingFang.ttc",
                "/System/Library/Fonts/STHeiti Light.ttc",
                "/System/Library/Fonts/STSongti.ttc",
                "/usr/share/fonts/truetype/wqy/wqy-zenhei.ttc",
                "/usr/share/fonts/truetype/noto/NotoSansCJK-Regular.otf",
                "/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc"
        ));

        return candidates;
    }

    private void clearDefaultFlag(Long studentId) {
        LambdaUpdateWrapper<Resume> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Resume::getStudentId, studentId)
                .set(Resume::getIsDefault, 0);
        update(updateWrapper);
    }

    private Resume getOwnedResume(Long resumeId, Long studentId) {
        Resume resume = getById(resumeId);
        if (resume == null) {
            throw new RuntimeException("Resume not found");
        }
        if (!Objects.equals(resume.getStudentId(), studentId)) {
            throw new RuntimeException("Not authorized to modify this resume");
        }
        return resume;
    }

    private void writeSection(PDPageContentStream contentStream, PDFont headingFont, PDFont bodyFont,
                              String title, String content, float maxWidth) throws IOException {
        if (StrUtil.isBlank(content)) {
            return;
        }

        contentStream.setFont(headingFont, 13);
        contentStream.showText(title + ":");
        contentStream.newLine();

        contentStream.setFont(bodyFont, 12);
        for (String line : wrapText(content, bodyFont, 12f, maxWidth)) {
            contentStream.showText(line);
            contentStream.newLine();
        }

        contentStream.newLine();
    }

    private List<String> wrapText(String text, PDFont font, float fontSize, float maxWidth) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String rawLine : text.split("\\r?\\n")) {
            String sanitizedLine = sanitizeForFont(rawLine, font);
            if (StrUtil.isBlank(sanitizedLine)) {
                lines.add("");
                continue;
            }

            StringBuilder current = new StringBuilder();
            for (int i = 0; i < sanitizedLine.length(); i++) {
                char ch = sanitizedLine.charAt(i);
                current.append(ch);
                float width = measureText(font, fontSize, current.toString());
                if (width > maxWidth) {
                    current.deleteCharAt(current.length() - 1);
                    if (current.length() > 0) {
                        lines.add(current.toString());
                    }
                    current = new StringBuilder().append(ch);
                    if (measureText(font, fontSize, current.toString()) > maxWidth) {
                        lines.add(current.toString());
                        current.setLength(0);
                    }
                }
            }
            if (current.length() > 0) {
                lines.add(current.toString());
            }
        }
        return lines;
    }

    private float measureText(PDFont font, float fontSize, String text) throws IOException {
        if (StrUtil.isBlank(text)) {
            return 0F;
        }
        try {
            return font.getStringWidth(text) / 1000 * fontSize;
        } catch (IllegalArgumentException ex) {
            return Float.MAX_VALUE / 2;
        }
    }

    private String sanitizeForFont(String text, PDFont font) throws IOException {
        if (text == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            String candidate = String.valueOf(text.charAt(i));
            try {
                font.getStringWidth(candidate);
                builder.append(candidate);
            } catch (IllegalArgumentException ex) {
                builder.append('?');
            }
        }
        return builder.toString();
    }
}
