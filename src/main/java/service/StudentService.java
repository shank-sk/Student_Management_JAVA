package service;

import dao.StudentDAO;
import model.Student;

import java.util.List;

public class StudentService extends BaseCrudService<Student> {

  private final StudentDAO studentDAO;

  public StudentService() {
    this(new StudentDAO());
  }

  public StudentService(StudentDAO studentDAO) {
    super(studentDAO::getStudentById, studentDAO::getAllStudents, studentDAO::updateStudent, studentDAO::deleteStudent);
    this.studentDAO = studentDAO;
  }

  public Student registerStudent(Student student) {
    return studentDAO.registerStudent(student);
  }

  public Student loginStudent(String email, String password) {
    return studentDAO.loginStudent(email, password);
  }

  public Student getStudentById(int id) {
    return getById(id);
  }

  public Student getStudentByEmail(String email) {
    return studentDAO.getStudentByEmail(email);
  }

  public Student updateStudent(Student student) {
    return update(student);
  }

  public boolean deleteStudent(int id) {
    return delete(id);
  }

  public List<Student> getAllStudents() {
    return getAll();
  }
}
