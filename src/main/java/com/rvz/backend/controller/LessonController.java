package com.rvz.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rvz.backend.model.Lesson;
import com.rvz.backend.service.LessonService;

@RestController
@RequestMapping("Batman/Lesson")
@CrossOrigin(origins = "http://localhost:5173")
public class LessonController {
	
	@Autowired
	private LessonService lessonService;
	@GetMapping
	public List<Lesson> getLesson()
	{
		return lessonService.getLesson();
	}
	@PostMapping
	public String addLesson(@RequestBody Lesson lesson)
	{
		return lessonService.addLesson(lesson);
	}
	@DeleteMapping("/{id}")
	public String deleteLesson( @PathVariable int id)
	{
		return lessonService.deleteLesson(id);
	}
	
	@PutMapping("/{id}")
	public String updateLesson( @PathVariable int id,@RequestBody Lesson l)
	{
		
		return lessonService.updateLesson(id,l); 
	}

}
