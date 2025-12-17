package com.kanha.controller;

import com.kanha.entity.Student;
import com.kanha.service.IStudentMGMTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentMGMTController {
    @Autowired
    private IStudentMGMTService studentService;

    @GetMapping("/welcome")
    public String print(){
       return "Fuck you everyone";
    }

    @PostMapping("/register")
    public ResponseEntity<Student> registerStudent(@RequestBody Student student){
        System.out.println(student);

        Student std=studentService.saveStudent(student);
        System.out.println(std);
        return new ResponseEntity<>(std,HttpStatus.OK);
    }
    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> students=studentService.fetchAllStudent();
        return new ResponseEntity<>(students,HttpStatus.OK);
    }

    @GetMapping("student/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id){
        Student student=studentService.fetchStudentById(id);
        return new ResponseEntity<>(student,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student,@PathVariable Long id){
        Student std=studentService.updateSpecificStudent(student,id);

        return new ResponseEntity<>(std,HttpStatus.OK);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.removeStudent(id);
        return new ResponseEntity<>("Deleted Sucessfully",HttpStatus.OK);
    }
}
