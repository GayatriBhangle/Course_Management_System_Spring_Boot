package com.backend.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backend.entities.Institute;
import com.backend.entities.InstituteType;
import com.backend.services.InstituteService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class InstituteController {
	public final InstituteService instituteService;
	
//	@GetMapping("/search")
//	public List<Institute> getAllInsituteByIntituteTypeAndCity(@RequestParam InstituteType type,
//																@RequestParam String city){
//		return instituteService.getAllInstituteByTypeAndCity(type, city);
//	}
	
	@GetMapping("/search")
	public ResponseEntity<List<Institute>> getAllInstituteByTypeAndCity(@RequestParam InstituteType type, @RequestParam String city){
		List<Institute> institutes = instituteService.getAllInstituteByTypeAndCity(type, city);
		
		return ResponseEntity.ok(institutes);
	}
 	
}
