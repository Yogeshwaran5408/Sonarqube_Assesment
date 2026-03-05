package com.rvz.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rvz.backend.model.Course;
import com.rvz.backend.repository.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService{

	@Autowired
	CourseRepo cRepo;
	
	@Override
	public List<Course> viewCourse() {
		// TODO Auto-generated method stub
		return cRepo.findAll();
	}

	@Override
	public String addCourse(Course c) {
		Course saved=cRepo.save(c);
		if(saved!=null)
		{
			return "Course Saved";
		}
		else
		{
			return "Error occured while adding";
		}
	}

}
