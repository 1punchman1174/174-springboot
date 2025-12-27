  package com.examly.springapp.service;

import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    public String getEnrollmentById(Long id) {
        return "enrollment";
    }
}
