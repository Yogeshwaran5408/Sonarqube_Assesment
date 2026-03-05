package com.rvz.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rvz.backend.model.Course;

@Repository
public interface CourseRepo extends JpaRepository<Course, Integer> {

}
