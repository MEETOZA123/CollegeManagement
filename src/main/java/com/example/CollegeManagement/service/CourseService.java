package com.example.CollegeManagement.service;

import com.example.CollegeManagement.entity.Course;
import com.example.CollegeManagement.entity.Student;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    public Course addCourse(Course course);
    public Optional<Course> getCourse(Long courseId);
    public List<Course> allCourse();
    public List<Student> getCourseStudents(Long courseId);
}
