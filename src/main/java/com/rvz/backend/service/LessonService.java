package com.rvz.backend.service;

import java.util.List;

import com.rvz.backend.model.Lesson;

public interface LessonService {

	List<Lesson> getLesson();

	String addLesson(Lesson lesson);

	String deleteLesson(int id);

	String updateLesson(int id,Lesson lesson);

}
