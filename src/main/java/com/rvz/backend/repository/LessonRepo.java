package com.rvz.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rvz.backend.model.Lesson;

@Repository
public interface LessonRepo extends JpaRepository<Lesson, Integer> {

}
