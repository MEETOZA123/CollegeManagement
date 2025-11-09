package com.example.CollegeManagement.repo;

import com.example.CollegeManagement.entity.Course;
import com.example.CollegeManagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course,Long> {

}