package dao;

import model.Course;
import util.hibernate;

import java.util.List;

public class CourseDAO extends BaseDAO<Course> {

  public CourseDAO() {
    super(Course.class);
  }

  public Course addCourse(Course course) {
    return save(course);
  }

  public Course getCourseById(int id) {
    return findById(id);
  }

  public List<Course> getAllCourses() {
    return findAll();
  }

  public Course updateCourse(Course course) {
    return update(course);
  }

  public boolean deleteCourse(int id) {
    return deleteById(id);
  }

  public List<Course> searchCourses(String keyword) {
    String searchTerm = keyword == null ? "" : keyword.trim().toLowerCase();
    return hibernate.executeInSession(session -> session.createQuery(
        "from Course c where lower(c.title) like :search or lower(c.description) like :search",
        Course.class)
        .setParameter("search", "%" + searchTerm + "%")
        .list());
  }
}
