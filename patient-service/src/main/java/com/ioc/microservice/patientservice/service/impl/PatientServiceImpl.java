package com.ioc.microservice.patientservice.service.impl;

import com.ioc.microservice.patientservice.dto.request.PatientCreationRequest;
import com.ioc.microservice.patientservice.entity.Patient;
import com.ioc.microservice.patientservice.repository.PatientRepository;
import com.ioc.microservice.patientservice.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public Patient createPatient(PatientCreationRequest request) {
        Patient patient = Patient.builder()
                .fullName(request.getFullName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .medicalHistory(request.getMedicalHistory())
                .build();

        return patientRepository.save(patient);
    }
}