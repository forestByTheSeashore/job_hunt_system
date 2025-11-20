package com.university.employment.controller;

import com.university.employment.common.Result;
import com.university.employment.entity.Resume;
import com.university.employment.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * Resume controller.
 */
@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    /**
     * Create a resume.
     */
    @PostMapping
    public Result<Void> createResume(@Valid @RequestBody Resume resume,
                                    @RequestHeader("User-Id") Long studentId) {
        resume.setStudentId(studentId);
        resumeService.createResume(resume);
        return Result.success();
    }

    /**
     * Update a resume.
     */
    @PutMapping("/{resumeId}")
    public Result<Void> updateResume(@PathVariable Long resumeId,
                                    @Valid @RequestBody Resume resume,
                                    @RequestHeader("User-Id") Long studentId) {
        resume.setId(resumeId);
        resume.setStudentId(studentId);
        resumeService.updateResume(resume);
        return Result.success();
    }

    /**
     * Retrieve the resume list for a student.
     */
    @GetMapping("/student")
    public Result<List<Resume>> getStudentResumes(@RequestHeader("User-Id") Long studentId) {
        List<Resume> result = resumeService.getStudentResumes(studentId);
        return Result.success(result);
    }

    /**
     * Set the default resume.
     */
    @PutMapping("/{resumeId}/default")
    public Result<Void> setDefaultResume(@PathVariable Long resumeId,
                                        @RequestHeader("User-Id") Long studentId) {
        resumeService.setDefaultResume(resumeId, studentId);
        return Result.success();
    }

    /**
     * Export the resume as a PDF.
     */
    @GetMapping("/{resumeId}/export")
    public Result<byte[]> exportResumePdf(@PathVariable Long resumeId,
                                         @RequestHeader("User-Id") Long studentId) {
        byte[] result = resumeService.exportResumePdf(resumeId);
        return Result.success(result);
    }
}

