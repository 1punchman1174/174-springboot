package com.examly.springapp.model;

 
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
 

@Entity
public class Enrollment {
    @Id
   private Long enrollmentId;
     
 
    private Long courseId;
  
 
   private Long studentId;


   public Long getEnrollmentId() {
    return enrollmentId;
   }


   public void setEnrollmentId(Long enrollmentId) {
    this.enrollmentId = enrollmentId;
   }


   public Long getCourseId() {
    return courseId;
   }


   public void setCourseId(Long courseId) {
    this.courseId = courseId;
   }


   public Long getStudentId() {
    return studentId;
   }


   public void setStudentId(Long studentId) {
    this.studentId = studentId;
   }


   public Enrollment(Long enrollmentId, Long courseId, Long studentId) {
    this.enrollmentId = enrollmentId;
    this.courseId = courseId;
    this.studentId = studentId;
   } 


}
