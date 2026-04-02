package dao;

import model.Student;
import util.hibernate;

import java.util.List;

public class StudentDAO extends BaseDAO<Student> {

  public StudentDAO() {
    super(Student.class);
  }

  public Student registerStudent(Student student) {
    return save(student);
  }

  public Student loginStudent(String email, String password) {
    return hibernate.executeInSession(session -> session.createQuery(
        "from Student s where s.email = :email and s.password = :password", Student.class)
        .setParameter("email", email)
        .setParameter("password", password)
        .uniqueResult());
  }

  public Student getStudentById(int id) {
    return findById(id);
  }

  public Student getStudentByEmail(String email) {
    return hibernate.executeInSession(session -> session.createQuery(
        "from Student s where s.email = :email", Student.class)
        .setParameter("email", email)
        .uniqueResult());
  }

  public Student updateStudent(Student student) {
    return update(student);
  }

  public boolean deleteStudent(int id) {
    return deleteById(id);
  }

  public List<Student> getAllStudents() {
    return findAll();
  }
}
