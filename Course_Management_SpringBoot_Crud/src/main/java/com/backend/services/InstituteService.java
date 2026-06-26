package com.backend.services;

import java.util.List;
import com.backend.entities.Institute;
import com.backend.entities.InstituteType;


public interface InstituteService {
	public List<Institute> getAllInstituteByTypeAndCity(InstituteType institueType, String city);
}
