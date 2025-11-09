package com.example.CollegeManagement.service;

import com.example.CollegeManagement.entity.Student;
import com.example.CollegeManagement.entity.Course;
import com.example.CollegeManagement.repo.StudentRepository;
import com.example.CollegeManagement.repo.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository studentRepo;
    
    @Autowired
    CourseRepository courseRepo;

    @Override
    public Student createStudent(Student student){
        Student saved;
        saved=studentRepo.save(student);
        return saved;
    }

    @Override
    public void deleteStudent(Long studentId) {
        studentRepo.deleteById(studentId);
        return;
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> allstud;
        allstud=studentRepo.findAll();
        return allstud;
    }

    @Override
    public Optional<Student> getStudentById(Long studentId) {
        Optional<Student> student;
        student=studentRepo.findById(studentId);
        return student;
    }

    @Override
    @Transactional
    public Student enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
        
        student.enrollInCourse(course);
        return studentRepo.save(student);
    }

    @Override
    @Transactional
    public Student unenrollStudentFromCourse(Long studentId, Long courseId) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
        
        student.unenrollFromCourse(course);
        return studentRepo.save(student);
    }

    @Override
    public List<Course> getStudentCourses(Long studentId) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));
        return student.getCourses().stream().toList();
    }
}
