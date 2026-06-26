package com.backend.entities;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Institute {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="insitute_id", nullable = false)
	@Id
	private Long id;
	
	@Column(unique = true, nullable = false)
	private String name;
	
	@Column(unique = true, nullable = false)
	private String email;
	
	@Column(nullable = false)
	private String city;
	
	@Column(name = "contact_number", nullable = false, unique = true)
	private String contactNumber;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private InstituteType instituteType;
	
	@Column(name="Established_date")
	private LocalDate establishedDate;
	
	
	
	
}
