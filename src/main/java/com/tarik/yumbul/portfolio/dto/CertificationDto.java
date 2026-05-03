package com.tarik.yumbul.portfolio.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificationDto {
    private Long id;
    private String name;
    private String issuer;
    private LocalDate issuedDate;
    private LocalDate expiryDate;
    private String credentialUrl;
    private Short sortOrder;
}
