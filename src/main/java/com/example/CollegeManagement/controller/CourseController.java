package com.example.CollegeManagement.controller;

import com.example.CollegeManagement.entity.Course;
import com.example.CollegeManagement.entity.Student;
import com.example.CollegeManagement.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/course")
public class CourseController {
    @Autowired
    CourseService courseService;

    @PostMapping("/create")
    public Course addCourse(@RequestBody Course course){
        Course newCourse;
        newCourse=courseService.addCourse(course);
        return newCourse;
    }

    @GetMapping("/getcourse/{courseId}")
    public Optional<Course> getCourse(@PathVariable Long courseId){
        Optional<Course> newCourse;
        newCourse=courseService.getCourse(courseId);
        return newCourse;
    }

    @GetMapping("/allcourse")
    public List<Course> allCourse(){
        List<Course> allCourse;
        allCourse=courseService.allCourse();
        return allCourse;
    }

    @GetMapping("/{courseId}/students")
    public List<Student> getCourseStudents(@PathVariable Long courseId){
        return courseService.getCourseStudents(courseId);
    }
}
