package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import entity.Course;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByTitleContaining(String title);

}