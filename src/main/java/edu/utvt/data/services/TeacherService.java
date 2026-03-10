package edu.utvt.data.services;

import edu.utvt.dto.teacher.TeacherRequest;
import edu.utvt.dto.teacher.TeacherResponse;

import java.util.List;

public interface TeacherService {
    TeacherResponse create(TeacherRequest request);
    List<TeacherResponse> findAll();
    TeacherResponse findById(Long id);
    TeacherResponse update(Long id, TeacherRequest request);
    void delete(Long id);
}