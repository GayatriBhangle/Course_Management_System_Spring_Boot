package com.backend.services;

import java.util.List;

import com.backend.entities.Course;
import com.backend.entities.Level;

import dtos.CourseDto;
import dtos.UpdateFeesDto;

/*
 * . Delete all courses of specified level from a specific institute
Input
Level
Institute Name
Example
DELETE /courses?level=BEGINNER&institute=CDAC

 * */
public interface CourseService {
	public Course addCourse(CourseDto dto);
	public List<Course> getAvaialableCourseByCity(String city);
	public String deleteCourse(Level level, String InstituteName);
	public Course updateFees(UpdateFeesDto dto);
}
