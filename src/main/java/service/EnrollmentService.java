package service;

import dao.EnrollmentDAO;
import model.Enrollment;

import java.util.List;

public class EnrollmentService {

  private final EnrollmentDAO enrollmentDAO;

  public EnrollmentService() {
    this(new EnrollmentDAO());
  }

  public EnrollmentService(EnrollmentDAO enrollmentDAO) {
    this.enrollmentDAO = enrollmentDAO;
  }

  public Enrollment enrollStudent(int studentId, int courseId) {
    return enrollmentDAO.enrollStudent(studentId, courseId);
  }

  public List<Enrollment> getEnrollmentsByStudent(int studentId) {
    return enrollmentDAO.getEnrollmentsByStudent(studentId);
  }

  public List<Enrollment> getEnrollmentsByCourse(int courseId) {
    return enrollmentDAO.getEnrollmentsByCourse(courseId);
  }

  public boolean isStudentEnrolled(int studentId, int courseId) {
    return enrollmentDAO.isStudentEnrolled(studentId, courseId);
  }

  public boolean deleteEnrollment(int enrollmentId) {
    return enrollmentDAO.deleteEnrollment(enrollmentId);
  }
}
