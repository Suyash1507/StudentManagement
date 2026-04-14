package com.example.learnAPI.controller;


import com.example.learnAPI.dto.AddStudentRequestDto;
import com.example.learnAPI.dto.StudentDto;
import com.example.learnAPI.entity.Student;
import com.example.learnAPI.repository.StudentRepository;
import com.example.learnAPI.service.StudentServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;


@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {


    private final StudentServiceImpl studentService;


    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents() {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudents());
    }

    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable Long id ) {
        // In a real application, you would fetch the student from a database using the provided ID.
        // Here, we are returning a hardcoded student for demonstration purposes.
        return studentService.getStudentById(id);
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.ok(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@RequestParam Long id) {
        // In a real application, you would delete the student from a database using the provided ID.
        // Here, we are just returning a success response for demonstration purposes.
        studentService.deletStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.ok(studentService.updateStudentById(id,addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> partiallyUpdateStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates ) {
        return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
    }
}
