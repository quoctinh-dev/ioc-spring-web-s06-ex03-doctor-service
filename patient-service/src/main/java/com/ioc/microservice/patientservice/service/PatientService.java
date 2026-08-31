package com.ioc.microservice.patientservice.service;

import com.ioc.microservice.patientservice.dto.request.PatientCreationRequest;
import com.ioc.microservice.patientservice.entity.Patient;

public interface PatientService {
    Patient createPatient(PatientCreationRequest request);
}