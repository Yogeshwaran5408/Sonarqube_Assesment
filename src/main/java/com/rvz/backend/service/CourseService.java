package com.rvz.backend.service;

import java.util.List;

import com.rvz.backend.model.Course;

public interface CourseService {

	List<Course> viewCourse();

	String addCourse(Course course);

}
