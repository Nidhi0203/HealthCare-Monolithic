package com.health.healthcare_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.health.healthcare_api.dto.DoctorDTO;
import com.health.healthcare_api.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
	@Autowired
	private DoctorService doctorService;
	@GetMapping("/")
	public List<DoctorDTO> getDoctor(){
		return doctorService.getAvailableDoctors();
	}
	
	@GetMapping("/{specialization}")
	public List<DoctorDTO> getDoctorsBySpecialization(@PathVariable String specialization){
		return doctorService.getDoctorBySpecialization(specialization);
	}
}
