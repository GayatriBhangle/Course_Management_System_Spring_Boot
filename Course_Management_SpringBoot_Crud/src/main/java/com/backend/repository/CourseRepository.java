package com.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.backend.entities.Course;
import com.backend.entities.Level;
import com.backend.entities.Status;

@Transactional
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

/*
 * 3.  List all available courses from specified city
	Input
	City
	Example
	GET /courses/city/Pune

 * */
	public List<Course> findByInstituteCityAndStatus(String city, Status status);
	
	/*
	 * . Delete all courses of specified level from a specific institute
	Input
	Level
	Institute Name
	Example
	DELETE /courses?level=BEGINNER&institute=CDAC

	 * */

	
	public int deleteByLevelAndInstituteName(Level level, String name); 
	
	Optional<Course> findByCourseNameAndInstituteId(String courseName, Long instituteId);
}
