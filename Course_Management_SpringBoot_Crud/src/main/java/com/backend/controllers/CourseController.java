package com.backend.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.backend.entities.Course;
import com.backend.entities.Level;
import com.backend.services.CourseService;
import dtos.CourseDto;
import dtos.UpdateFeesDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/course")
@RequiredArgsConstructor
public class CourseController {
	private final CourseService courseService;
	
	@PostMapping
	private ResponseEntity<Course> addCourse(@Valid @RequestBody CourseDto dto) {
		Course course = courseService.addCourse(dto);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(course);
	}
	
	@GetMapping("/city/{city}")
	public List<Course> getAvailableCourseCoursesByCity(@PathVariable String city) {
		return courseService.getAvaialableCourseByCity(city);
	}
	
	@DeleteMapping
	public ResponseEntity<String> deleteCourses(@RequestParam Level level, @RequestParam String institute){
		return ResponseEntity.ok(courseService.deleteCourse(level, institute));
	}
	
	@PutMapping("/fees")
	public ResponseEntity<Course> updateFees(@RequestBody UpdateFeesDto dto){
		return ResponseEntity.ok(courseService.updateFees(dto));
	}
	
	
}
