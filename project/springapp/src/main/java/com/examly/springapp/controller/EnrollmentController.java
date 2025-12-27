  package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.service.EnrollmentService;

@RestController
@RequestMapping("/api")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @RequestMapping(value = "/enrollment/{id}", method = RequestMethod.GET)
    public String getEnrollment(@PathVariable("id") Long id) {
        return enrollmentService.getEnrollmentById(id);
    }
}
