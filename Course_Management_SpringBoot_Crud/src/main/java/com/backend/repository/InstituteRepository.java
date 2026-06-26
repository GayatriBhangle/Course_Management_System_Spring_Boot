package com.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.backend.entities.Institute;
import com.backend.entities.InstituteType;

@Repository
public interface InstituteRepository extends JpaRepository<Institute, Long>{
//	List<Institute> findByInstituteTypeAndCity(InstituteType insituteType, String city);

	List<Institute> findByInstituteTypeAndCity(InstituteType institueType, String city);
}
