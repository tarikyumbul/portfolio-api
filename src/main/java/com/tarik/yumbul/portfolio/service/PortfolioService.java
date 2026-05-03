package com.tarik.yumbul.portfolio.service;

import com.tarik.yumbul.portfolio.dto.*;
import com.tarik.yumbul.portfolio.exception.ResourceNotFoundException;
import com.tarik.yumbul.portfolio.mapper.PortfolioMapper;
import com.tarik.yumbul.portfolio.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PortfolioService {

    private final ProfileRepository profileRepository;
    private final SkillRepository skillRepository;
    private final ExperienceRepository experienceRepository;
    private final EducationRepository educationRepository;
    private final ProjectRepository projectRepository;
    private final CertificationRepository certificationRepository;
    private final PortfolioMapper mapper;

    /**
     * Returns the full portfolio aggregated in one shot.
     * Suitable for initial page load.
     */
    public PortfolioDto getFullPortfolio() {
        ProfileDto profile = getProfile();
        List<ExperienceDto> experiences = getExperiences();
        List<EducationDto> educations = getEducations();
        Map<String, List<SkillDto>> skillsByCategory = getSkillsByCategory();
        List<ProjectDto> projects = getProjects();
        List<CertificationDto> certifications = getCertifications();

        return PortfolioDto.builder()
                .profile(profile)
                .experiences(experiences)
                .educations(educations)
                .skillsByCategory(skillsByCategory)
                .projects(projects)
                .certifications(certifications)
                .build();
    }

    public ProfileDto getProfile() {
        return profileRepository.findAll()
                .stream()
                .findFirst()
                .map(mapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));
    }

    public List<ExperienceDto> getExperiences() {
        return mapper.toExperienceDtoList(experienceRepository.findAllWithBulletsOrdered());
    }

    public List<EducationDto> getEducations() {
        return mapper.toEducationDtoList(educationRepository.findAllByOrderBySortOrderAsc());
    }

    public Map<String, List<SkillDto>> getSkillsByCategory() {
        return skillRepository.findAllByOrderByCategoryAscSortOrderAsc()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.groupingBy(SkillDto::getCategory));
    }

    public List<ProjectDto> getProjects() {
        return mapper.toProjectDtoList(projectRepository.findAllByOrderBySortOrderAsc());
    }

    public List<CertificationDto> getCertifications() {
        return mapper.toCertificationDtoList(certificationRepository.findAllByOrderBySortOrderAsc());
    }
}
