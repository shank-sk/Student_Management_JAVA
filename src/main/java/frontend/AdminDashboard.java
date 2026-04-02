package frontend;

import controller.CourseController;
import controller.EnrollmentController;
import controller.StudentController;
import model.Course;
import model.Enrollment;
import model.Student;
import util.hibernate;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.util.List;

public class AdminDashboard extends JFrame {

  private final StudentController studentController = new StudentController();
  private final CourseController courseController = new CourseController();
  private final EnrollmentController enrollmentController = new EnrollmentController();

  private final DefaultTableModel studentTableModel = createTableModel("Id", "Name", "Email");
  private final DefaultTableModel courseTableModel = createTableModel("Id", "Title", "Description", "Duration");
  private final DefaultTableModel enrollmentTableModel = createTableModel("Id", "StudentId", "CourseId", "EnrollDate");

  public static void main(String[] args) {
    try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    } catch (Exception ignored) {
    }

    SwingUtilities.invokeLater(() -> {
      AdminDashboard frame = new AdminDashboard();
      frame.setVisible(true);
    });
  }

  public AdminDashboard() {
    super("Student Management - Admin Dashboard");
    setSize(1100, 700);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    addWindowListener(new WindowAdapter() {
      @Override
      public void windowClosing(WindowEvent e) {
        hibernate.shutdown();
      }
    });

    JTabbedPane tabs = new JTabbedPane();
    tabs.addTab("Students", buildStudentPanel());
    tabs.addTab("Courses", buildCoursePanel());
    tabs.addTab("Enrollments", buildEnrollmentPanel());

    setLayout(new BorderLayout());
    add(tabs, BorderLayout.CENTER);

    refreshStudents();
    refreshCourses();
    refreshEnrollments();
  }

  private JPanel buildStudentPanel() {
    JPanel root = new JPanel(new BorderLayout(10, 10));

    JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
    JTextField idField = new JTextField();
    JTextField nameField = new JTextField();
    JTextField emailField = new JTextField();
    JTextField passwordField = new JTextField();

    form.add(new JLabel("Student Id"));
    form.add(idField);
    form.add(new JLabel("Name"));
    form.add(nameField);
    form.add(new JLabel("Email"));
    form.add(emailField);

    JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JButton addBtn = new JButton("Register");
    JButton updateBtn = new JButton("Update");
    JButton deleteBtn = new JButton("Delete By Id");
    JButton findBtn = new JButton("Find By Id");
    JButton loginBtn = new JButton("Login Check");
    JButton refreshBtn = new JButton("Refresh");

    actions.add(addBtn);
    actions.add(updateBtn);
    actions.add(deleteBtn);
    actions.add(findBtn);
    actions.add(loginBtn);
    actions.add(refreshBtn);

    JPanel top = new JPanel(new BorderLayout(8, 8));
    top.add(form, BorderLayout.CENTER);

    JPanel passwordPanel = new JPanel(new GridLayout(1, 2, 8, 8));
    passwordPanel.add(new JLabel("Password"));
    passwordPanel.add(passwordField);
    top.add(passwordPanel, BorderLayout.SOUTH);

    root.add(top, BorderLayout.NORTH);
    root.add(actions, BorderLayout.SOUTH);
    root.add(new JScrollPane(new JTable(studentTableModel)), BorderLayout.CENTER);

    addBtn.addActionListener(e -> {
      try {
        Student created = studentController.registerStudent(
            new Student(nameField.getText().trim(), emailField.getText().trim(), passwordField.getText().trim()));
        showInfo("Student registered: " + created.getId());
        refreshStudents();
      } catch (Exception ex) {
        showError(ex);
      }
    });

    updateBtn.addActionListener(e -> {
      try {
        int id = parseInt(idField.getText(), "Student Id");
        Student existing = studentController.getStudentById(id);
        if (existing == null) {
          showInfo("Student not found.");
          return;
        }
        existing.setName(nameField.getText().trim());
        existing.setEmail(emailField.getText().trim());
        if (!passwordField.getText().trim().isEmpty()) {
          existing.setPassword(passwordField.getText().trim());
        }
        studentController.updateStudent(existing);
        showInfo("Student updated.");
        refreshStudents();
      } catch (Exception ex) {
        showError(ex);
      }
    });

    deleteBtn.addActionListener(e -> {
      try {
        int id = parseInt(idField.getText(), "Student Id");
        boolean deleted = studentController.deleteStudent(id);
        showInfo(deleted ? "Student deleted." : "Student not found.");
        refreshStudents();
      } catch (Exception ex) {
        showError(ex);
      }
    });

    findBtn.addActionListener(e -> {
      try {
        int id = parseInt(idField.getText(), "Student Id");
        Student student = studentController.getStudentById(id);
        if (student == null) {
          showInfo("Student not found.");
          return;
        }
        nameField.setText(student.getName());
        emailField.setText(student.getEmail());
        passwordField.setText("");
      } catch (Exception ex) {
        showError(ex);
      }
    });

    loginBtn.addActionListener(e -> {
      try {
        Student student = studentController.loginStudent(emailField.getText().trim(), passwordField.getText().trim());
        showInfo(student == null ? "Invalid credentials." : "Login successful for: " + student.getName());
      } catch (Exception ex) {
        showError(ex);
      }
    });

    refreshBtn.addActionListener(e -> refreshStudents());

    return root;
  }

  private JPanel buildCoursePanel() {
    JPanel root = new JPanel(new BorderLayout(10, 10));

    JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
    JTextField idField = new JTextField();
    JTextField titleField = new JTextField();
    JTextField descriptionField = new JTextField();
    JTextField durationField = new JTextField();

    form.add(new JLabel("Course Id"));
    form.add(idField);
    form.add(new JLabel("Title"));
    form.add(titleField);
    form.add(new JLabel("Description"));
    form.add(descriptionField);
    form.add(new JLabel("Duration"));
    form.add(durationField);

    JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JButton addBtn = new JButton("Add");
    JButton updateBtn = new JButton("Update");
    JButton deleteBtn = new JButton("Delete By Id");
    JButton findBtn = new JButton("Find By Id");
    JButton searchBtn = new JButton("Search");
    JButton refreshBtn = new JButton("Refresh");

    actions.add(addBtn);
    actions.add(updateBtn);
    actions.add(deleteBtn);
    actions.add(findBtn);
    actions.add(searchBtn);
    actions.add(refreshBtn);

    root.add(form, BorderLayout.NORTH);
    root.add(new JScrollPane(new JTable(courseTableModel)), BorderLayout.CENTER);
    root.add(actions, BorderLayout.SOUTH);

    addBtn.addActionListener(e -> {
      try {
        int duration = parseInt(durationField.getText(), "Duration");
        Course created = courseController.addCourse(
            new Course(titleField.getText().trim(), descriptionField.getText().trim(), duration));
        showInfo("Course added: " + created.getId());
        refreshCourses();
      } catch (Exception ex) {
        showError(ex);
      }
    });

    updateBtn.addActionListener(e -> {
      try {
        int id = parseInt(idField.getText(), "Course Id");
        Course existing = courseController.getCourseById(id);
        if (existing == null) {
          showInfo("Course not found.");
          return;
        }

        existing.setTitle(titleField.getText().trim());
        existing.setDescription(descriptionField.getText().trim());
        existing.setDuration(parseInt(durationField.getText(), "Duration"));
        courseController.updateCourse(existing);
        showInfo("Course updated.");
        refreshCourses();
      } catch (Exception ex) {
        showError(ex);
      }
    });

    deleteBtn.addActionListener(e -> {
      try {
        int id = parseInt(idField.getText(), "Course Id");
        boolean deleted = courseController.deleteCourse(id);
        showInfo(deleted ? "Course deleted." : "Course not found.");
        refreshCourses();
      } catch (Exception ex) {
        showError(ex);
      }
    });

    findBtn.addActionListener(e -> {
      try {
        int id = parseInt(idField.getText(), "Course Id");
        Course course = courseController.getCourseById(id);
        if (course == null) {
          showInfo("Course not found.");
          return;
        }
        titleField.setText(course.getTitle());
        descriptionField.setText(course.getDescription());
        durationField.setText(String.valueOf(course.getDuration()));
      } catch (Exception ex) {
        showError(ex);
      }
    });

    searchBtn.addActionListener(e -> {
      try {
        List<Course> courses = courseController.searchCourses(titleField.getText().trim());
        setCoursesTable(courses);
      } catch (Exception ex) {
        showError(ex);
      }
    });

    refreshBtn.addActionListener(e -> refreshCourses());

    return root;
  }

  private JPanel buildEnrollmentPanel() {
    JPanel root = new JPanel(new BorderLayout(10, 10));

    JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
    JTextField enrollmentIdField = new JTextField();
    JTextField studentIdField = new JTextField();
    JTextField courseIdField = new JTextField();

    form.add(new JLabel("Enrollment Id"));
    form.add(enrollmentIdField);
    form.add(new JLabel("Student Id"));
    form.add(studentIdField);
    form.add(new JLabel("Course Id"));
    form.add(courseIdField);

    JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JButton enrollBtn = new JButton("Enroll");
    JButton byStudentBtn = new JButton("View By Student");
    JButton byCourseBtn = new JButton("View By Course");
    JButton checkBtn = new JButton("Is Enrolled?");
    JButton deleteBtn = new JButton("Delete Enrollment");
    JButton refreshBtn = new JButton("Refresh");

    actions.add(enrollBtn);
    actions.add(byStudentBtn);
    actions.add(byCourseBtn);
    actions.add(checkBtn);
    actions.add(deleteBtn);
    actions.add(refreshBtn);

    root.add(form, BorderLayout.NORTH);
    root.add(new JScrollPane(new JTable(enrollmentTableModel)), BorderLayout.CENTER);
    root.add(actions, BorderLayout.SOUTH);

    enrollBtn.addActionListener(e -> {
      try {
        int studentId = parseInt(studentIdField.getText(), "Student Id");
        int courseId = parseInt(courseIdField.getText(), "Course Id");
        Enrollment enrollment = enrollmentController.enrollStudent(studentId, courseId);
        showInfo("Enrollment saved: " + enrollment.getId());
        refreshEnrollments();
      } catch (Exception ex) {
        showError(ex);
      }
    });

    byStudentBtn.addActionListener(e -> {
      try {
        int studentId = parseInt(studentIdField.getText(), "Student Id");
        setEnrollmentsTable(enrollmentController.getEnrollmentsByStudent(studentId));
      } catch (Exception ex) {
        showError(ex);
      }
    });

    byCourseBtn.addActionListener(e -> {
      try {
        int courseId = parseInt(courseIdField.getText(), "Course Id");
        setEnrollmentsTable(enrollmentController.getEnrollmentsByCourse(courseId));
      } catch (Exception ex) {
        showError(ex);
      }
    });

    checkBtn.addActionListener(e -> {
      try {
        int studentId = parseInt(studentIdField.getText(), "Student Id");
        int courseId = parseInt(courseIdField.getText(), "Course Id");
        boolean enrolled = enrollmentController.isStudentEnrolled(studentId, courseId);
        showInfo(enrolled ? "Student is enrolled." : "Student is not enrolled.");
      } catch (Exception ex) {
        showError(ex);
      }
    });

    deleteBtn.addActionListener(e -> {
      try {
        int enrollmentId = parseInt(enrollmentIdField.getText(), "Enrollment Id");
        boolean deleted = enrollmentController.deleteEnrollment(enrollmentId);
        showInfo(deleted ? "Enrollment deleted." : "Enrollment not found.");
        refreshEnrollments();
      } catch (Exception ex) {
        showError(ex);
      }
    });

    refreshBtn.addActionListener(e -> refreshEnrollments());

    return root;
  }

  private void refreshStudents() {
    setStudentsTable(studentController.getAllStudents());
  }

  private void refreshCourses() {
    setCoursesTable(courseController.getAllCourses());
  }

  private void refreshEnrollments() {
    enrollmentTableModel.setRowCount(0);
  }

  private void setStudentsTable(List<Student> students) {
    studentTableModel.setRowCount(0);
    for (Student student : students) {
      studentTableModel.addRow(new Object[] { student.getId(), student.getName(), student.getEmail() });
    }
  }

  private void setCoursesTable(List<Course> courses) {
    courseTableModel.setRowCount(0);
    for (Course course : courses) {
      courseTableModel.addRow(new Object[] {
          course.getId(),
          course.getTitle(),
          course.getDescription(),
          course.getDuration()
      });
    }
  }

  private void setEnrollmentsTable(List<Enrollment> enrollments) {
    enrollmentTableModel.setRowCount(0);
    for (Enrollment enrollment : enrollments) {
      int studentId = enrollment.getStudent() == null ? 0 : enrollment.getStudent().getId();
      int courseId = enrollment.getCourse() == null ? 0 : enrollment.getCourse().getId();
      LocalDate date = enrollment.getEnrollDate();
      enrollmentTableModel.addRow(new Object[] { enrollment.getId(), studentId, courseId, date });
    }
  }

  private static DefaultTableModel createTableModel(String... columns) {
    return new DefaultTableModel(columns, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };
  }

  private static int parseInt(String value, String fieldName) {
    try {
      return Integer.parseInt(value.trim());
    } catch (Exception ex) {
      throw new IllegalArgumentException("Invalid number for " + fieldName);
    }
  }

  private void showInfo(String message) {
    JOptionPane.showMessageDialog(this, message, "Info", JOptionPane.INFORMATION_MESSAGE);
  }

  private void showError(Exception ex) {
    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
  }
}
