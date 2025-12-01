package pe.edu.upeu.estudiante_curso.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.estudiante_curso.dto.CreditDTO;
import pe.edu.upeu.estudiante_curso.dto.CreditRequestDTO;
import pe.edu.upeu.estudiante_curso.exception.DuplicateResourceException;
import pe.edu.upeu.estudiante_curso.service.CreditService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/credits")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CreditController {

    private final CreditService creditService;

    @GetMapping
    public ResponseEntity<List<CreditDTO>> getAllCredits() {
        return ResponseEntity.ok(creditService.getAllCredits());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreditDTO> getCreditById(@PathVariable Long id) {
        return ResponseEntity.ok(creditService.getCreditById(id));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<CreditDTO>> getCreditsByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(creditService.getCreditsByStudent(studentId));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<CreditDTO>> getCreditsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(creditService.getCreditsByCourse(courseId));
    }

    @GetMapping("/student/{studentId}/average")
    public ResponseEntity<Map<String, Double>> getStudentAverage(@PathVariable Long studentId) {
        Double average = creditService.getStudentAverage(studentId);
        return ResponseEntity.ok(Map.of("average", average));
    }

    @PostMapping
    public ResponseEntity<CreditDTO> createCredit(@Valid @RequestBody CreditRequestDTO requestDTO) throws DuplicateResourceException {
        return new ResponseEntity<>(creditService.createCredit(requestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CreditDTO> updateCredit(
            @PathVariable Long id,
            @Valid @RequestBody CreditRequestDTO requestDTO) {
        return ResponseEntity.ok(creditService.updateCredit(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCredit(@PathVariable Long id) {
        creditService.deleteCredit(id);
        return ResponseEntity.noContent().build();
    }
}