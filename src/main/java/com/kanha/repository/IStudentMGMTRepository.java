package com.kanha.repository;

import com.kanha.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IStudentMGMTRepository extends JpaRepository<Student,Long> {
}
