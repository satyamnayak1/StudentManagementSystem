package com.kanha.service;

import com.kanha.entity.Student;

import java.util.List;

public interface IStudentMGMTService {

    Student saveStudent(Student student);

    List<Student> fetchAllStudent();

    Student fetchStudentById(Long id);

    Student updateSpecificStudent(Student std, Long id);

    String removeStudent(Long id);
}
