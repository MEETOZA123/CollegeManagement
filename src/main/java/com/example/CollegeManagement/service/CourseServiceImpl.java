package com.example.CollegeManagement.service;

import com.example.CollegeManagement.entity.Course;
import com.example.CollegeManagement.entity.Student;
import com.example.CollegeManagement.repo.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    CourseRepository courseRepo;

    @Override
    public Course addCourse(Course course) {
        Course newCourse;
        newCourse=courseRepo.save(course);
        return newCourse;
    }

    @Override
    public Optional<Course> getCourse(Long courseId) {
        Optional<Course> course;
        course=courseRepo.findById(courseId);
        return course;
    }

    @Override
    public List<Course> allCourse() {
        List<Course>all;
        all=courseRepo.findAll();
        return all;
    }

    @Override
    public List<Student> getCourseStudents(Long courseId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
        return course.getStudents().stream().toList();
    }
}
