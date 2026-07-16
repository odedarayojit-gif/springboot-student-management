package com.yojit.hellospring.controller;

import com.yojit.hellospring.dto.StudentDTO;
import com.yojit.hellospring.model.Student;
import com.yojit.hellospring.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Add Student
    @PostMapping("/add")
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {

        Student savedStudent = studentService.saveStudent(student);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    // Get All Students (Pagination + Sorting)
    @GetMapping("/all")
    public ResponseEntity<Page<StudentDTO>> getAllStudents(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {

        return ResponseEntity.ok(
                studentService.getAllStudents(page, size, sortBy)
        );
    }

    // Get Student By Id
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Integer id) {

        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Update Student
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Integer id,
            @RequestBody Student student) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, student)
        );
    }

    // Delete Student
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id) {

        studentService.deleteStudent(id);

        return ResponseEntity.ok("Student Deleted Successfully");
    }

    // Search By Name
    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<StudentDTO>> searchByName(
            @PathVariable String name) {

        return ResponseEntity.ok(
                studentService.searchStudentByName(name)
        );
    }

    // Search By City
    @GetMapping("/search/city/{city}")
    public ResponseEntity<List<StudentDTO>> searchByCity(
            @PathVariable String city) {

        return ResponseEntity.ok(
                studentService.searchStudentByCity(city)
        );
    }

    // Search By Age
    @GetMapping("/search/age/{age}")
    public ResponseEntity<List<StudentDTO>> searchByAge(
            @PathVariable int age) {

        return ResponseEntity.ok(
                studentService.searchStudentByAge(age)
        );
    }

}