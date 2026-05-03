package com.tarik.yumbul.portfolio.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducationDto {
    private Long id;
    private String institution;
    private String degree;
    private String field;
    private String location;
    private LocalDate startDate;
    private LocalDate endDate;
    private String gpa;
    private String description;
    private Short sortOrder;
}
