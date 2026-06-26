package com.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.backend.entities.Institute;
import com.backend.entities.InstituteType;
import com.backend.repository.InstituteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InstituteServiceImpl implements InstituteService{
	private final InstituteRepository instituteRepo;	
	
	@Override
	public List<Institute> getAllInstituteByTypeAndCity(InstituteType institueType, String city) {
		List<Institute> list= instituteRepo.findByInstituteTypeAndCity(institueType, city);
		
		if(list.isEmpty()) {
			throw new RuntimeException("No institutes found!!");
		}
		return list;
	}

}
