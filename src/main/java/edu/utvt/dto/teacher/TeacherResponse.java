package edu.utvt.dto.teacher;

public record TeacherResponse(
        Long id,
        String fullName,
        String email,
        String employeeNumber,
        String subject,
        Boolean active
) {
}