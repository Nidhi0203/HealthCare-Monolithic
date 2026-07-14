package com.health.healthcare_api.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.health.healthcare_api.dto.DoctorDTO;
import com.health.healthcare_api.entity.Doctor;
import com.health.healthcare_api.repository.DoctorRepository;
import com.health.healthcare_api.service.DoctorService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService{
	
	@Autowired
	private DoctorRepository doctorRepository;
	@Override
	public List<DoctorDTO> getAvailableDoctors() {
		List<Doctor>doctor=doctorRepository.findAll();
		List<DoctorDTO>doctorDto=new ArrayList<DoctorDTO>();
		for(Doctor d:doctor) {
			DoctorDTO dto=new DoctorDTO();
			dto.setAvailableDate(d.getAvailableDate());
			dto.setAvailableTime(d.getAvailableTime());
			dto.setDoctorId(d.getDoctorId());
			dto.setDoctorName(d.getDoctorName());
			dto.setSpecialization(d.getSpecialization());
			doctorDto.add(dto);
		}
		return doctorDto;

	}
	@Override
	public List<DoctorDTO> getDoctorBySpecialization(String specialization){
		List<Doctor>doctor=doctorRepository.findBySpecialization(specialization);
		List<DoctorDTO>doctorDto=new ArrayList<DoctorDTO>();
		
		for(Doctor d:doctor) {
			DoctorDTO dto=new DoctorDTO();
			dto.setAvailableDate(d.getAvailableDate());
			dto.setAvailableTime(d.getAvailableTime());
			dto.setDoctorId(d.getDoctorId());
			dto.setDoctorName(d.getDoctorName());
			dto.setSpecialization(d.getSpecialization());
			doctorDto.add(dto);
		}
		return doctorDto;

	}
}
