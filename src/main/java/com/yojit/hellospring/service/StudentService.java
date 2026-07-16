package com.yojit.hellospring.service;

import com.yojit.hellospring.dto.StudentDTO;
import com.yojit.hellospring.exception.StudentNotFoundException;
import com.yojit.hellospring.model.Student;
import com.yojit.hellospring.repository.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModelMapper modelMapper;

    // Add Student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get All Students
    public Page<StudentDTO> getAllStudents(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        Page<Student> students = studentRepository.findAll(pageable);

        return students.map(student ->
                modelMapper.map(student, StudentDTO.class)
        );
    }

    // Get Student By Id
    public StudentDTO getStudentById(Integer id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student Not Found with Id : " + id));

        return modelMapper.map(student, StudentDTO.class);
    }

    // Update Student
    public Student updateStudent(Integer id, Student newStudent) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student Not Found with Id : " + id));

        student.setName(newStudent.getName());
        student.setAge(newStudent.getAge());
        student.setCity(newStudent.getCity());

        return studentRepository.save(student);
    }

    // Delete Student
    public void deleteStudent(Integer id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student Not Found with Id : " + id));

        studentRepository.delete(student);
    }

    // Search By Name
    public List<StudentDTO> searchStudentByName(String name) {

        return studentRepository.findByName(name)
                .stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .collect(Collectors.toList());
    }

    // Search By City
    public List<StudentDTO> searchStudentByCity(String city) {

        return studentRepository.findByCity(city)
                .stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .collect(Collectors.toList());
    }

    // Search By Age
    public List<StudentDTO> searchStudentByAge(int age) {

        return studentRepository.findByAge(age)
                .stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .collect(Collectors.toList());
    }

}