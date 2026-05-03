package com.tarik.yumbul.portfolio.dto;

import lombok.*;

import java.util.List;
import java.util.Map;

/**
 * Aggregate DTO that bundles the entire portfolio data in a single response.
 * Useful for an initial page load to avoid multiple round trips.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PortfolioDto {
    private ProfileDto profile;
    private List<ExperienceDto> experiences;
    private List<EducationDto> educations;
    private Map<String, List<SkillDto>> skillsByCategory;
    private List<ProjectDto> projects;
    private List<CertificationDto> certifications;
}
