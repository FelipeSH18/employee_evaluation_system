package edu.utvt.dto.student;

public record StudentResponse(
        Long id,
        String fullName,
        String email,
        String enrollment,
        Boolean active
) {
}