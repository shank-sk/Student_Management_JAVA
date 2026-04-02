package service;

import dao.CourseDAO;
import model.Course;

import java.util.List;

public class CourseService extends BaseCrudService<Course> {

  private final CourseDAO courseDAO;

  public CourseService() {
    this(new CourseDAO());
  }

  public CourseService(CourseDAO courseDAO) {
    super(courseDAO::getCourseById, courseDAO::getAllCourses, courseDAO::updateCourse, courseDAO::deleteCourse);
    this.courseDAO = courseDAO;
  }

  public Course addCourse(Course course) {
    return courseDAO.addCourse(course);
  }

  public Course getCourseById(int id) {
    return getById(id);
  }

  public List<Course> getAllCourses() {
    return getAll();
  }

  public Course updateCourse(Course course) {
    return update(course);
  }

  public boolean deleteCourse(int id) {
    return delete(id);
  }

  public List<Course> searchCourses(String keyword) {
    return courseDAO.searchCourses(keyword);
  }
}
