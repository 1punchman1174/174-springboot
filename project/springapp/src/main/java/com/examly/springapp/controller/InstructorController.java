 package com.examly.springapp.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorService;

@RestController
@RequestMapping("/api")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @PostMapping("/instructors")
    public ResponseEntity<Instructor> addInstructor(@RequestBody Instructor instructor) {
        if (instructor == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(instructorService.addInstructor(instructor), HttpStatus.CREATED);
    }

    @GetMapping("/instructors")
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        List<Instructor> list = instructorService.getAllInstructors();
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/instructors/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Long id) {
        return new ResponseEntity<>(instructorService.getInstructorById(id), HttpStatus.OK);
    }

    @PutMapping("/instructors/{id}")
    public ResponseEntity<Instructor> updateInstructor(
            @PathVariable Long id,
            @RequestBody Instructor instructor) {
        return new ResponseEntity<>(instructorService.updateInstructor(id, instructor), HttpStatus.OK);
    }

    @DeleteMapping("/instructors/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        return new ResponseEntity<>(HttpStatus.OK);
    }
 
    @GetMapping("/instructors/page/{page}/{size}")
    public ResponseEntity<Page<Instructor>> getInstructorsWithPagination(
            @PathVariable int page,
            @PathVariable int size) {

        return new ResponseEntity<>(
                instructorService.getInstructorsWithPagination(page, size),
                HttpStatus.OK);
    }

      
 
@GetMapping("/instructors/specialization/{specialization}")
public ResponseEntity<?> getInstructorBySpecialization(
@PathVariable String specialization) {

List<Instructor> list = instructorService.getInstructorBySpecialization(specialization);

if (list.isEmpty()) {
return new ResponseEntity<>(
"No instructors found with specialization: " + specialization,
HttpStatus.NOT_FOUND);
}

return new ResponseEntity<>(list, HttpStatus.OK);
}
}