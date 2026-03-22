package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entity.Course;
import repository.CourseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository repo;

    @Override
    public Course addCourse(Course course) {
        return repo.save(course);
    }

    @Override
    public Course updateCourse(int id, Course course) {
        Optional<Course> existing = repo.findById(id);

        if (existing.isPresent()) {
            Course c = existing.get();
            c.setTitle(course.getTitle());
            c.setDuration(course.getDuration());
            c.setFee(course.getFee());
            return repo.save(c);
        }

        return null;
    }

    @Override
    public void deleteCourse(int id) {
        repo.deleteById(id);
    }

    @Override
    public Course getCourse(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    @Override
    public List<Course> searchByTitle(String title) {
        return repo.findByTitleContaining(title);
    }
}
