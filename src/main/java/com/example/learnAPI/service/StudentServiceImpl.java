package com.example.learnAPI.service;

import com.example.learnAPI.dto.AddStudentRequestDto;
import com.example.learnAPI.dto.StudentDto;
import com.example.learnAPI.entity.Student;
import com.example.learnAPI.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{


    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getStudents() {
        List<Student> students = studentRepository.findAll();
        // Convert List<Student> to List<StudentDto>
        List<StudentDto> studentDtos = students.stream()
                .map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail()))
                .toList();
        return studentDtos;
//        return List.of();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student =  studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id: " + id));
//        ModelMapper modelMapper = new ModelMapper();
        StudentDto studentDto = modelMapper.map(student, StudentDto.class);
        return studentDto;
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student savedStudent = studentRepository.save(newStudent);
        return modelMapper.map(savedStudent, StudentDto.class);
    }

    @Override
    public void deletStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudentById(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id: " + id));
        modelMapper.map(addStudentRequestDto, student);
        Student updatedStudent = studentRepository.save(student);
        return modelMapper.map(updatedStudent, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id: " + id));

        updates.forEach((field, value) -> {
            switch (field) {
                case "name" -> student.setName((String) value);
                case "email" -> student.setEmail((String) value);
                default -> throw new IllegalArgumentException("Invalid field: " + field);
            }
        });
        return modelMapper.map(studentRepository.save(student), StudentDto.class);
    }

}
