package com.health.healthcare_api.dto;

import java.time.LocalDate;

import lombok.Data;
@Data
public class BookAppointmentRequest {
	private Integer doctorId;
	private LocalDate appointmentDate;
	private String appointmentTime;
	private String patientName;
	private String gender;
	private String patientIssues;
	private Long contactNumber;
	
	public BookAppointmentRequest() {
		
	}

	public BookAppointmentRequest(Integer doctorId, LocalDate appointmentDate, String appointmentTime,
			String patientName, String gender, String patientIssues, Long contactNumber) {
		super();
		this.doctorId = doctorId;
		this.appointmentDate = appointmentDate;
		this.appointmentTime = appointmentTime;
		this.patientName = patientName;
		this.gender = gender;
		this.patientIssues = patientIssues;
		this.contactNumber = contactNumber;
	}

	public Integer getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(Integer doctorId) {
		this.doctorId = doctorId;
	}

	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public String getAppointmentTime() {
		return appointmentTime;
	}

	public void setAppointmentTime(String appointmentTime) {
		this.appointmentTime = appointmentTime;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPatientIssues() {
		return patientIssues;
	}

	public void setPatientIssues(String patientIssues) {
		this.patientIssues = patientIssues;
	}

	public Long getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(Long contactNumber) {
		this.contactNumber = contactNumber;
	}
	
}
