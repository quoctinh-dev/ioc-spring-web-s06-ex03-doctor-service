package com.ioc.microservice.doctorservice.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter @Getter
@Builder
public class DoctorResponse {
    private Long id;
    private String name;
    private String specialization;
}