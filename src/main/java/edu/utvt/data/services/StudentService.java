package edu.utvt.data.services;

import edu.utvt.dto.student.StudentRequest;
import edu.utvt.dto.student.StudentResponse;

import java.util.List;

public interface StudentService {
    StudentResponse create(StudentRequest request);
    List<StudentResponse> findAll();
    StudentResponse findById(Long id);
    StudentResponse update(Long id, StudentRequest request);
    void delete(Long id);
}