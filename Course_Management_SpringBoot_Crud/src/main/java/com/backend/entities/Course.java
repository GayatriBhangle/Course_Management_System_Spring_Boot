package com.backend.entities;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Table(name = "courses")
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="course_Id")
	private Long id;
	
	@Column(name = "course_name", nullable = false)
	private String courseName;
	
	@Column(nullable = false)
	private String description;
	
	@Column(name = "duration_months", nullable = false)
	private Integer durationMonths;
	
	@Column(nullable = false)
	private Double fees;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Level level;
	
	
	@Column(name="start_date", nullable = false)
	private LocalDate startDate;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Status status;
	
//	Institute Many to One
	
	@ManyToOne
	@JoinColumn(name = "institute_id", nullable = false)
	private Institute institute;
	
}
