package com.tarik.yumbul.portfolio.mapper;

import com.tarik.yumbul.portfolio.dto.*;
import com.tarik.yumbul.portfolio.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PortfolioMapper {

    ProfileDto toDto(Profile profile);

    SkillDto toDto(Skill skill);

    @Mapping(target = "bullets", expression = "java(experience.getBullets().stream().map(com.tarik.yumbul.portfolio.entity.ExperienceBullet::getBullet).toList())")
    ExperienceDto toDto(Experience experience);

    List<ExperienceDto> toExperienceDtoList(List<Experience> experiences);

    EducationDto toDto(Education education);

    List<EducationDto> toEducationDtoList(List<Education> educations);

    ProjectDto toDto(Project project);

    List<ProjectDto> toProjectDtoList(List<Project> projects);

    CertificationDto toDto(Certification certification);

    List<CertificationDto> toCertificationDtoList(List<Certification> certifications);
}
