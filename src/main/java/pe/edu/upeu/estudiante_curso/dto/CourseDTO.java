package pe.edu.upeu.estudiante_curso.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTO {
    private Long courseId;

    @NotBlank(message = "Course name is required")
    private String name;

    @NotBlank(message = "Teacher name is required")
    private String teacher;
}
