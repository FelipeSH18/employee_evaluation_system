package edu.utvt.mappers;

import edu.utvt.data.entities.Student;
import edu.utvt.dto.student.StudentRequest;
import edu.utvt.dto.student.StudentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    Student toEntity(StudentRequest request);

    StudentResponse toResponse(Student student);

    void updateEntity(StudentRequest request, @MappingTarget Student student);
}