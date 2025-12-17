package com.kanha.service;

import com.kanha.entity.Student;
import com.kanha.repository.IStudentMGMTRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentMGMTImplService implements IStudentMGMTService{

    @Autowired
    private IStudentMGMTRepository studentRepo;

    @Override
    public Student saveStudent(Student student) {
        System.out.println(student);
        Student std=studentRepo.save(student);
        System.out.println(std);
        return std;
    }

    @Override
    public List<Student> fetchAllStudent() {
        List<Student> students=studentRepo.findAll();
        return students;
    }

    @Override
    public Student fetchStudentById(Long id) {
        Optional<Student> opt=studentRepo.findById(id);
        return opt.orElse(null);
    }


    @Override
    public Student updateSpecificStudent(Student std, Long id) {

        Optional<Student> opt=studentRepo.findById(id);
        Student student1=null;
        if(opt.isPresent()){
            Student student=new Student();
            student.setName(std.getName());
            student.setEmail(std.getEmail());
            student.setAge(std.getAge());
            student.setCourse(std.getCourse());
            student1=studentRepo.save(student);
        }
        return student1;
    }

    @Override
    public String removeStudent(Long id) {
        studentRepo.deleteById(id);
        return "Student Deletead";
    }
}
