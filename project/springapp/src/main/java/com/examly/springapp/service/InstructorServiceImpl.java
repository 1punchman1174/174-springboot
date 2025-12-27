 package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepo instructorRepo;

    @Override
    public Instructor addInstructor(Instructor instructor) {
        return instructorRepo.save(instructor);
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return instructorRepo.findAll();
    }

    @Override
    public Instructor getInstructorById(Long id) {
        return instructorRepo.findById(id).orElse(null);
    }

    @Override
    public Instructor updateInstructor(Long id, Instructor instructor) {
        Instructor existing = instructorRepo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setInstructorName(instructor.getInstructorName());
        existing.setEmail(instructor.getEmail());
        existing.setSpecialization(instructor.getSpecialization());
        existing.setPhoneNumber(instructor.getPhoneNumber());

        return instructorRepo.save(existing);
    }

    @Override
    public Page<Instructor> getInstructorsWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("instructorId").ascending());
        return instructorRepo.findAll(pageable);
    }

    @Override
    public List<Instructor> getInstructorBySpecialization(String specialization) {
        return instructorRepo.findBySpecialization(specialization);
    }
}
