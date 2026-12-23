package com.learn.spring_security.controller;

import com.learn.spring_security.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    List<Student> students=new ArrayList<>(List.of(new Student(1,"Padma","Java"),
             new Student(2,"Krishan","Python"),
            new Student(3,"Ravi","AI")));

    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request) {

        CsrfToken csrfToken =
                (CsrfToken) request.getAttribute("_csrf");

        csrfToken.getToken();

        return csrfToken;
    }

    @GetMapping("/students")
    public List<Student> getStudents(){
        return students;
    }
    @PostMapping("/student")
    public void addStudent(@RequestBody Student student){
        students.add(student);

    }
    @PutMapping("/student/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student updateStudent) {
        for (Student student : students) {
            if (student.getId() == id) {
                student.setName(updateStudent.getName());
                student.setTech(updateStudent.getTech());
                return student;
            }
        }
        return null;
    }



    @DeleteMapping("/student/{id}")
    public void deleteStudent(@PathVariable int id){
        students.removeIf(student -> student.getId()==id);
    }
}
