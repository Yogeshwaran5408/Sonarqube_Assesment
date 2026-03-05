package com.rvz.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rvz.backend.model.Lesson;
import com.rvz.backend.repository.LessonRepo;

@Service
public class LessonServiceImpl implements LessonService{

	@Autowired
	LessonRepo lRepo;
	@Override
	public List<Lesson> getLesson() {
		return lRepo.findAll() ;
	}
	@Override
	public String addLesson(Lesson l) {
		// TODO Auto-generated method stub
		System.out.println(l.getLessonName());
		Lesson saved= lRepo.save(l);
		if(saved!=null)
		{
			return "Lesson Added";
		}
		else
		{
			return "Error Occured while Adding";
		}
	}
	@Override
	public String deleteLesson(int id) {
		// TODO Auto-generated method stub
		Optional<Lesson> lesson=lRepo.findById(id);
		if(lesson.isPresent())
		{
			lRepo.deleteById(id);
			return "Lesson Deleted";
		}
		else
		{
			return "Lesson Id Not Found";
		}
	}
	@Override
	public String update(int id,Lesson l) {
		Optional<Lesson> lesson=lRepo.findById(id);
		if(lesson.isPresent())
		{
			l.setLessonId(id);
			lRepo.save(l);
			return "Lesson Updated";
		}
		else
		{
			return "Lesson Id Not Found";
		}
	}
}
