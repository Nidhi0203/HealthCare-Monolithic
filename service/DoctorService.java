package com.health.healthcare_api.service;

import java.util.List;

import com.health.healthcare_api.dto.DoctorDTO;

public interface DoctorService {
		public List<DoctorDTO> getAvailableDoctors();
		public List<DoctorDTO> getDoctorBySpecialization(String specialization);

}
