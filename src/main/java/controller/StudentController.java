package controller;

import model.Student;
import service.StudentService;

import java.util.List;

public class StudentController extends BaseCrudController<Student> {

	private final StudentService studentService;

	public StudentController() {
		this(new StudentService());
	}

	public StudentController(StudentService studentService) {
		super(studentService::getStudentById, studentService::getAllStudents, studentService::updateStudent,
				studentService::deleteStudent);
		this.studentService = studentService;
	}

	public Student registerStudent(Student student) {
		return studentService.registerStudent(student);
	}

	public Student loginStudent(String email, String password) {
		return studentService.loginStudent(email, password);
	}

	public Student getStudentById(int id) {
		return getById(id);
	}

	public Student getStudentByEmail(String email) {
		return studentService.getStudentByEmail(email);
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
