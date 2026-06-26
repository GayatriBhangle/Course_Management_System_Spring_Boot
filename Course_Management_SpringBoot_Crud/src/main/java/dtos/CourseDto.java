package dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

import com.backend.entities.Level;
import com.backend.entities.Status;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseDto {
//	{
//	    "instituteId": 1,
//	    "courseName": "Java Full Stack",
//	    "description": "Java, Spring Boot, React",
//	    "durationMonths": 6,
//	    "fees": 50000,
//	    "level": "INTERMEDIATE"
//	}
	@NotNull
	private Long instituteId;
	@NotBlank
	private String courseName;
	@NotBlank
	private String description;
	@NotNull
	private Integer durationInMonths;
	@NotNull
	private Double fees;
	
	@NotNull(message="Start date is required")
	private LocalDate startDate;
	
	
//	private Status status;
	
	@NotNull(message="Level is required")
	private Level level;
}
