package com.ioc.microservice.doctorservice.controller;

import com.ioc.microservice.doctorservice.dto.response.ApiResponse;
import com.ioc.microservice.doctorservice.dto.response.DoctorResponse;
import com.ioc.microservice.doctorservice.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DoctorResponse>>> getAllDoctors() {
        List<DoctorResponse> doctors = doctorService.getAllDoctors();
        ApiResponse<List<DoctorResponse>> response = ApiResponse.<List<DoctorResponse>>builder()
                .code(1000)
                .message("Lấy danh sách bác sĩ thành công")
                .result(doctors)
                .build();
        return ResponseEntity.ok(response);
    }
}