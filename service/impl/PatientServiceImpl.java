package com.health.healthcare_api.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.health.healthcare_api.dto.BookAppointmentRequest;
import com.health.healthcare_api.entity.Patient;
import com.health.healthcare_api.repository.AppointmentRepository;
import com.health.healthcare_api.repository.PatientRepository;
import com.health.healthcare_api.service.PatientService;

import jakarta.transaction.Transactional;
@Service
@Transactional
public class PatientServiceImpl implements PatientService{
	@Autowired 
	public AppointmentRepository appointmentRepository;
	@Autowired
	public PatientRepository patientRepository;
	@Override
	public Patient createNewPatient(BookAppointmentRequest bookingRequest) {
		
		Patient patient=new Patient();
		patient.setContactNumber(bookingRequest.getContactNumber());
		patient.setGender(bookingRequest.getGender());
		patient.setPatientIssues(bookingRequest.getPatientIssues());
		patient.setPatientName(bookingRequest.getPatientName());
		patient=patientRepository.save(patient);
		return patient;
		
	}
	@Override
	public Optional<Patient>findByContactNumber(Long contactNumber){
		Optional<Patient> patient=patientRepository.findByContactNumber(contactNumber);
		if(patient==null) {
			
		}
		return patient;
	}
}
