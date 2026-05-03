package com.tarik.yumbul.portfolio.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectDto {
    private Long id;
    private String name;
    private String description;
    private String techStack;
    private String githubUrl;
    private String liveUrl;
    private boolean featured;
    private Short sortOrder;
}
