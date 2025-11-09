package com.example.CollegeManagement.service;

import com.example.CollegeManagement.entity.Student;
import com.example.CollegeManagement.entity.Course;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    public Student createStudent(Student student);
    public List<Student> getAllStudents();
    public Optional<Student> getStudentById(Long studentId);
    public void deleteStudent(Long studentId);
    public Student enrollStudentInCourse(Long studentId, Long courseId);
    public Student unenrollStudentFromCourse(Long studentId, Long courseId);
    public List<Course> getStudentCourses(Long studentId);
}
