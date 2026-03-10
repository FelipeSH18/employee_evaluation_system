package edu.utvt.mappers;

import edu.utvt.data.entities.Teacher;
import edu.utvt.dto.teacher.TeacherRequest;
import edu.utvt.dto.teacher.TeacherResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    Teacher toEntity(TeacherRequest request);

    TeacherResponse toResponse(Teacher teacher);

    void updateEntity(TeacherRequest request, @MappingTarget Teacher teacher);
}