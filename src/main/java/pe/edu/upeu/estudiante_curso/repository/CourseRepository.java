package pe.edu.upeu.estudiante_curso.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.estudiante_curso.entity.Course;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTeacher(String teacher);
    List<Course> findByNameContainingIgnoreCase(String name);
}
