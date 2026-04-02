package controller;

import model.Enrollment;
import service.EnrollmentService;

import java.util.List;

public class EnrollmentController {

  private final EnrollmentService enrollmentService;

  public EnrollmentController() {
    this(new EnrollmentService());
  }

  public EnrollmentController(EnrollmentService enrollmentService) {
    this.enrollmentService = enrollmentService;
  }

  public Enrollment enrollStudent(int studentId, int courseId) {
    return enrollmentService.enrollStudent(studentId, courseId);
  }

  public List<Enrollment> getEnrollmentsByStudent(int studentId) {
    return enrollmentService.getEnrollmentsByStudent(studentId);
  }

  public List<Enrollment> getEnrollmentsByCourse(int courseId) {
    return enrollmentService.getEnrollmentsByCourse(courseId);
  }

  public boolean isStudentEnrolled(int studentId, int courseId) {
    return enrollmentService.isStudentEnrolled(studentId, courseId);
  }

  public boolean deleteEnrollment(int enrollmentId) {
    return enrollmentService.deleteEnrollment(enrollmentId);
  }
}
