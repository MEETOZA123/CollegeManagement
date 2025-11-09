package com.example.CollegeManagement.controller;

import com.example.CollegeManagement.entity.Student;
import com.example.CollegeManagement.entity.Course;
import com.example.CollegeManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService studentService;

    @PostMapping("/create")
    public Student createStudent(@RequestBody Student student){
        Student saved;
        saved=studentService.createStudent(student);
        return saved;
    }

    @GetMapping("/allstudents")
    public List<Student> getAllStudents(){
        List<Student> allstud;
        allstud=studentService.getAllStudents();
        return allstud;
    }

    @GetMapping("/getStudent/{studentId}")
    public Optional<Student> getStudentById(@PathVariable Long studentId){
        Optional<Student> student;
        student=studentService.getStudentById(studentId);
        return student;
    }

    @PutMapping("/delete/{studentId}")
    public String deleteStudent(@PathVariable Long studentId){
        studentService.deleteStudent(studentId);
        return "successfully deleted";
    }

    @PostMapping("/{studentId}/enroll/{courseId}")
    public Student enrollStudentInCourse(@PathVariable Long studentId, @PathVariable Long courseId){
        return studentService.enrollStudentInCourse(studentId, courseId);
    }

    @PostMapping("/{studentId}/unenroll/{courseId}")
    public Student unenrollStudentFromCourse(@PathVariable Long studentId, @PathVariable Long courseId){
        return studentService.unenrollStudentFromCourse(studentId, courseId);
    }

    @GetMapping("/{studentId}/courses")
    public List<Course> getStudentCourses(@PathVariable Long studentId){
        return studentService.getStudentCourses(studentId);
    }

}
