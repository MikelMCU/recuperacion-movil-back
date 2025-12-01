package pe.edu.upeu.estudiante_curso.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.estudiante_curso.dto.CreditDTO;
import pe.edu.upeu.estudiante_curso.dto.CreditRequestDTO;
import pe.edu.upeu.estudiante_curso.entity.Course;
import pe.edu.upeu.estudiante_curso.entity.Credit;
import pe.edu.upeu.estudiante_curso.entity.Student;
import pe.edu.upeu.estudiante_curso.exception.DuplicateResourceException;
import pe.edu.upeu.estudiante_curso.exception.ResourceNotFoundException;
import pe.edu.upeu.estudiante_curso.repository.CourseRepository;
import pe.edu.upeu.estudiante_curso.repository.CreditRepository;
import pe.edu.upeu.estudiante_curso.repository.StudentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CreditService {

    private final CreditRepository creditRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Transactional(readOnly = true)
    public List<CreditDTO> getAllCredits() {
        return creditRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CreditDTO getCreditById(Long id) {
        Credit credit = creditRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credit not found with id: " + id));
        return convertToDTO(credit);
    }

    @Transactional(readOnly = true)
    public List<CreditDTO> getCreditsByStudent(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found with id: " + studentId);
        }
        return creditRepository.findByStudentStudentId(studentId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CreditDTO> getCreditsByCourse(Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException("Course not found with id: " + courseId);
        }
        return creditRepository.findByCourseCourseId(courseId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Double getStudentAverage(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found with id: " + studentId);
        }
        Double average = creditRepository.calculateAverageGradeByStudent(studentId);
        return average != null ? average : 0.0;
    }

    @Transactional
    public CreditDTO createCredit(CreditRequestDTO requestDTO) throws DuplicateResourceException {
        Student student = studentRepository.findById(requestDTO.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + requestDTO.getStudentId()));

        Course course = courseRepository.findById(requestDTO.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + requestDTO.getCourseId()));

        if (creditRepository.findByStudentStudentIdAndCourseCourseIdAndAttempt(
                requestDTO.getStudentId(),
                requestDTO.getCourseId(),
                requestDTO.getAttempt()).isPresent()) {
            throw new DuplicateResourceException(
                    "Credit already exists for this student, course and attempt");
        }

        Credit credit = new Credit();
        credit.setStudent(student);
        credit.setCourse(course);
        credit.setGrade(requestDTO.getGrade());
        credit.setAttempt(requestDTO.getAttempt());

        Credit savedCredit = creditRepository.save(credit);
        return convertToDTO(savedCredit);
    }

    @Transactional
    public CreditDTO updateCredit(Long id, CreditRequestDTO requestDTO) {
        Credit credit = creditRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credit not found with id: " + id));

        Student student = studentRepository.findById(requestDTO.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + requestDTO.getStudentId()));

        Course course = courseRepository.findById(requestDTO.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + requestDTO.getCourseId()));

        credit.setStudent(student);
        credit.setCourse(course);
        credit.setGrade(requestDTO.getGrade());
        credit.setAttempt(requestDTO.getAttempt());

        Credit updatedCredit = creditRepository.save(credit);
        return convertToDTO(updatedCredit);
    }

    @Transactional
    public void deleteCredit(Long id) {
        if (!creditRepository.existsById(id)) {
            throw new ResourceNotFoundException("Credit not found with id: " + id);
        }
        creditRepository.deleteById(id);
    }

    private CreditDTO convertToDTO(Credit credit) {
        CreditDTO dto = new CreditDTO();
        dto.setId(credit.getId());
        dto.setStudentId(credit.getStudent().getStudentId());
        dto.setStudentName(credit.getStudent().getName());
        dto.setCourseId(credit.getCourse().getCourseId());
        dto.setCourseName(credit.getCourse().getName());
        dto.setGrade(credit.getGrade());
        dto.setAttempt(credit.getAttempt());
        return dto;
    }
}
