package com.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.entities.Course;
import com.backend.entities.Institute;
import com.backend.entities.Level;
import com.backend.entities.Status;
import com.backend.repository.CourseRepository;
import com.backend.repository.InstituteRepository;

import dtos.CourseDto;
import dtos.UpdateFeesDto;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional

public class CourseServiceImpl implements CourseService{

	private final CourseRepository courseRepo;
	private final InstituteRepository instituteRepo;
	
//	{
//    "instituteId": 1,
//    "courseName": "Java Full Stack",
//    "description": "Java, Spring Boot, React",
//    "durationMonths": 6,
//    "fees": 50000,
//    "level": "INTERMEDIATE"
//}
	@Override
	public Course addCourse(CourseDto dto) {
		Institute institude = instituteRepo.findById(dto.getInstituteId())
								.orElseThrow(() -> new RuntimeException("Id not Found"));
		
		Course course = new Course();
		
		course.setCourseName(dto.getCourseName());
		course.setDescription(dto.getDescription());
		course.setDurationMonths(dto.getDurationInMonths());
		course.setFees(dto.getFees());
		course.setLevel(dto.getLevel());
		course.setStartDate(dto.getStartDate());
		course.setStatus(Status.OPEN);
		course.setInstitute(institude);
		
		return courseRepo.save(course);
	}

	@Override
	public List<Course> getAvaialableCourseByCity(String city) {
		return courseRepo.findByInstituteCityAndStatus(city, Status.OPEN);
	}

	@Override
	public String deleteCourse(Level level, String InstituteName) {
		int count = courseRepo.deleteByLevelAndInstituteName(level, InstituteName);
		
		if(count == 0) {
			throw new RuntimeException("No courses found!!");
		}
		return "Deleted: " + count + " course(s).";
	}

	@Override
	public Course updateFees(UpdateFeesDto dto) {
		Course course = courseRepo.findByCourseNameAndInstituteId(dto.getCourseName(), dto.getInstituteId())
						.orElseThrow(() -> new RuntimeException("Course not found!!"));
		
		course.setFees(dto.getFees());
		return courseRepo.save(course);
	}
	
	
}
