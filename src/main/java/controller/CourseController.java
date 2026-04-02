package controller;

import model.Course;
import service.CourseService;

import java.util.List;

public class CourseController extends BaseCrudController<Course> {

  private final CourseService courseService;

  public CourseController() {
    this(new CourseService());
  }

  public CourseController(CourseService courseService) {
    super(courseService::getCourseById, courseService::getAllCourses, courseService::updateCourse, courseService::deleteCourse);
    this.courseService = courseService;
  }

  public Course addCourse(Course course) {
    return courseService.addCourse(course);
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
    return courseService.searchCourses(keyword);
  }
}
