package pe.edu.upeu.estudiante_curso.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.estudiante_curso.entity.Student;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
}
