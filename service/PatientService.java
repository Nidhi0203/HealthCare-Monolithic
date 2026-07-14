package com.health.healthcare_api.service;

import java.util.Optional;

import com.health.healthcare_api.dto.BookAppointmentRequest;
import com.health.healthcare_api.entity.Patient;

public interface PatientService {
	public Patient createNewPatient(BookAppointmentRequest bookingRequest);
	public Optional<Patient> findByContactNumber(Long phoneNumber);
}
