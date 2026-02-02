package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.dto.StudentResponse;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    private StudentRequest studentRequest;
    private Student student;

    @BeforeEach
    void setUp() {
        studentRequest = new StudentRequest();
        studentRequest.setName("John Doe");
        studentRequest.setAge(20);
        studentRequest.setSubject1(80);
        studentRequest.setSubject2(75);
        studentRequest.setSubject3(85);
        studentRequest.setSubject4(90);
        studentRequest.setSubject5(70);

        student = new Student();
        student.setId(1L);
        student.setName("John Doe");
        student.setAge(20);
        student.setSubject1(80);
        student.setSubject2(75);
        student.setSubject3(85);
        student.setSubject4(90);
        student.setSubject5(70);
    }

    @Test
    void createStudent_Success() {
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        StudentResponse response = studentService.createStudent(studentRequest);

        assertNotNull(response);
        assertEquals("John Doe", response.getName());
        assertEquals(20, response.getAge());
        assertEquals(80.0, response.getPercentage());
        assertEquals("First Division", response.getDivision());

        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void getAllStudents_Success() {
        when(studentRepository.findAll()).thenReturn(Arrays.asList(student));

        List<StudentResponse> students = studentService.getAllStudents();

        assertNotNull(students);
        assertEquals(1, students.size());
        assertEquals("John Doe", students.get(0).getName());

        verify(studentRepository, times(1)).findAll();
    }

    @Test
    void getStudentById_Success() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        StudentResponse response = studentService.getStudentById(1L);

        assertNotNull(response);
        assertEquals("John Doe", response.getName());

        verify(studentRepository, times(1)).findById(1L);
    }

    @Test
    void getStudentById_NotFound() {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            studentService.getStudentById(1L);
        });

        verify(studentRepository, times(1)).findById(1L);
    }

    @Test
    void updateStudent_Success() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        StudentResponse response = studentService.updateStudent(1L, studentRequest);

        assertNotNull(response);
        assertEquals("John Doe", response.getName());

        verify(studentRepository, times(1)).findById(1L);
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void deleteStudent_Success() {
        when(studentRepository.existsById(1L)).thenReturn(true);
        doNothing().when(studentRepository).deleteById(1L);

        studentService.deleteStudent(1L);

        verify(studentRepository, times(1)).existsById(1L);
        verify(studentRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteStudent_NotFound() {
        when(studentRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            studentService.deleteStudent(1L);
        });

        verify(studentRepository, times(1)).existsById(1L);
        verify(studentRepository, never()).deleteById(1L);
    }
}