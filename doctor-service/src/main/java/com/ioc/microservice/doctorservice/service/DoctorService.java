package com.ioc.microservice.doctorservice.service;

import com.ioc.microservice.doctorservice.dto.response.DoctorResponse;
import java.util.List;

public interface DoctorService {
    List<DoctorResponse> getAllDoctors();
}