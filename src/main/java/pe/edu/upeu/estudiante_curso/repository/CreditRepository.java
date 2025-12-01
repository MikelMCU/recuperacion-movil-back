package pe.edu.upeu.estudiante_curso.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.upeu.estudiante_curso.entity.Credit;

import java.util.List;
import java.util.Optional;

public interface CreditRepository extends JpaRepository<Credit, Long> {
    List<Credit> findByStudentStudentId(Long studentId);
    List<Credit> findByCourseCourseId(Long courseId);

    @Query("SELECT c FROM Credit c WHERE c.student.studentId = :studentId AND c.course.courseId = :courseId")
    List<Credit> findByStudentAndCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

    Optional<Credit> findByStudentStudentIdAndCourseCourseIdAndAttempt(Long studentId, Long courseId, Integer attempt);

    @Query("SELECT AVG(c.grade) FROM Credit c WHERE c.student.studentId = :studentId")
    Double calculateAverageGradeByStudent(@Param("studentId") Long studentId);
}
