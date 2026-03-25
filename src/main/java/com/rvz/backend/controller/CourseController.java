package com.rvz.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rvz.backend.model.Course;
import com.rvz.backend.service.CourseService;

@RestController
@RequestMapping("/Batman/Course")
@CrossOrigin(origins = "http://localhost:5173")
public class CourseController {
	
	@Autowired
	CourseService courseService;
	
	@GetMapping
	public List<Course> viewCourse()
	{
		return courseService.viewCourse(); 
	}

	@PostMapping
	public String addCourse( @RequestBody Course c)
	{
		return courseService.addCourse(c);
	}
}
 