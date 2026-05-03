package com.tarik.yumbul.portfolio.controller;

import com.tarik.yumbul.portfolio.dto.*;
import com.tarik.yumbul.portfolio.service.PortfolioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Public portfolio REST API.
 * All endpoints are read-only and publicly accessible.
 */
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class PortfolioController {

    private final PortfolioService portfolioService;

    /**
     * Aggregated portfolio — single request for full page load.
     * GET /api/v1/portfolio
     */
    @GetMapping("/portfolio")
    public ResponseEntity<PortfolioDto> getPortfolio() {
        return ResponseEntity.ok(portfolioService.getFullPortfolio());
    }

    /**
     * GET /api/v1/profile
     */
    @GetMapping("/profile")
    public ResponseEntity<ProfileDto> getProfile() {
        return ResponseEntity.ok(portfolioService.getProfile());
    }

    /**
     * GET /api/v1/experiences
     */
    @GetMapping("/experiences")
    public ResponseEntity<List<ExperienceDto>> getExperiences() {
        return ResponseEntity.ok(portfolioService.getExperiences());
    }

    /**
     * GET /api/v1/educations
     */
    @GetMapping("/educations")
    public ResponseEntity<List<EducationDto>> getEducations() {
        return ResponseEntity.ok(portfolioService.getEducations());
    }

    /**
     * GET /api/v1/skills
     * Returns skills grouped by category.
     */
    @GetMapping("/skills")
    public ResponseEntity<Map<String, List<SkillDto>>> getSkills() {
        return ResponseEntity.ok(portfolioService.getSkillsByCategory());
    }

    /**
     * GET /api/v1/projects
     */
    @GetMapping("/projects")
    public ResponseEntity<List<ProjectDto>> getProjects() {
        return ResponseEntity.ok(portfolioService.getProjects());
    }

    /**
     * GET /api/v1/certifications
     */
    @GetMapping("/certifications")
    public ResponseEntity<List<CertificationDto>> getCertifications() {
        return ResponseEntity.ok(portfolioService.getCertifications());
    }
}
