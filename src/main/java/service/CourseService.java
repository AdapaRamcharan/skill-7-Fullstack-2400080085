package service;

import entity.Course;
import java.util.List;

public interface CourseService {

    Course addCourse(Course course);

    Course updateCourse(int id, Course course);

    void deleteCourse(int id);

    Course getCourse(int id);

    List<Course> getAllCourses();

    List<Course> searchByTitle(String title);
}