package com.ioc.microservice.patientservice.controller;

import com.ioc.microservice.patientservice.dto.request.PatientCreationRequest;
import com.ioc.microservice.patientservice.dto.response.ApiResponse;
import com.ioc.microservice.patientservice.entity.Patient;
import com.ioc.microservice.patientservice.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponse<Patient>> createPatient(@RequestBody PatientCreationRequest request) {
        Patient savedPatient = patientService.createPatient(request);

        ApiResponse<Patient> apiResponse = ApiResponse.<Patient>builder()
                .code(1000)
                .message("Thêm mới bệnh nhân thành công")
                .result(savedPatient)
                .build();

        return ResponseEntity.ok(apiResponse);
    }
}