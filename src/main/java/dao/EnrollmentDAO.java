package dao;

import model.Course;
import model.Enrollment;
import model.Student;
import util.hibernate;

import java.time.LocalDate;
import java.util.List;

public class EnrollmentDAO extends BaseDAO<Enrollment> {

  public EnrollmentDAO() {
    super(Enrollment.class);
  }

  public Enrollment enrollStudent(int studentId, int courseId) {
    return hibernate.executeInTransaction(session -> {
      Student student = session.get(Student.class, studentId);
      Course course = session.get(Course.class, courseId);

      if (student == null) {
        throw new IllegalArgumentException("Student not found with id: " + studentId);
      }
      if (course == null) {
        throw new IllegalArgumentException("Course not found with id: " + courseId);
      }

      Enrollment existing = session.createQuery(
          "from Enrollment e where e.student.id = :studentId and e.course.id = :courseId",
          Enrollment.class)
          .setParameter("studentId", studentId)
          .setParameter("courseId", courseId)
          .uniqueResult();

      if (existing != null) {
        return existing;
      }

      Enrollment enrollment = new Enrollment(student, course, LocalDate.now());
      session.persist(enrollment);
      return enrollment;
    });
  }

  public List<Enrollment> getEnrollmentsByStudent(int studentId) {
    return hibernate.executeInSession(session -> session.createQuery(
        "from Enrollment e where e.student.id = :studentId", Enrollment.class)
        .setParameter("studentId", studentId)
        .list());
  }

  public List<Enrollment> getEnrollmentsByCourse(int courseId) {
    return hibernate.executeInSession(session -> session.createQuery(
        "from Enrollment e where e.course.id = :courseId", Enrollment.class)
        .setParameter("courseId", courseId)
        .list());
  }

  public boolean isStudentEnrolled(int studentId, int courseId) {
    return hibernate.executeInSession(session -> session.createQuery(
        "select count(e.id) from Enrollment e where e.student.id = :studentId and e.course.id = :courseId",
        Long.class)
        .setParameter("studentId", studentId)
        .setParameter("courseId", courseId)
        .uniqueResult() > 0);
  }

  public boolean deleteEnrollment(int enrollmentId) {
    return deleteById(enrollmentId);
  }
}
