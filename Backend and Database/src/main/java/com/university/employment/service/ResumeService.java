package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.entity.Resume;

import java.util.List;

/**
 * Resume service interface.
 */
public interface ResumeService extends IService<Resume> {

    /**
     * Create a resume.
     */
    void createResume(Resume resume);

    /**
     * Update a resume.
     */
    void updateResume(Resume resume);

    /**
     * Retrieve the resume list for a student.
     */
    List<Resume> getStudentResumes(Long studentId);

    /**
     * Set the default resume.
     */
    void setDefaultResume(Long resumeId, Long studentId);

    /**
     * Calculate resume completeness.
     */
    Integer calculateCompleteness(Resume resume);

    /**
     * Export the resume as a PDF.
     */
    byte[] exportResumePdf(Long resumeId);
}

