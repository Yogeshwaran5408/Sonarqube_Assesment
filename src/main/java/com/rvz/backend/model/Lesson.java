package com.rvz.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Lesson {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int lessonId;
	private String lessonName;
	private String lessonCategory;
	private String lessonDifficulty;
	
	@ManyToOne
	@JoinColumn(name="courseId") 
	private Course course;
	public int getLessonId() {
		return lessonId;
	}
	public void setLessonId(int lessonId) {
		this.lessonId = lessonId;
	}
	public String getLessonName() { 
		return lessonName; 
	}
	public void setLessonName(String lessonName) {
		this.lessonName = lessonName;
	}
	public String getLessonCategory() {
		return lessonCategory;
	}
	public void setLessonCategory(String lessonCategory) {
		this.lessonCategory = lessonCategory;
	}
	public String getLessonDifficulty() {
		return lessonDifficulty; 
	}
	public void setLessonDifficulty(String lessonDifficulty) {
		this.lessonDifficulty = lessonDifficulty;
	}
	
}
