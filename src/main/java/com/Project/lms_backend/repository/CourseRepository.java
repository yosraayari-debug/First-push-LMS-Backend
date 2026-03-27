package com.Project.lms_backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Project.lms_backend.models.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> { }
