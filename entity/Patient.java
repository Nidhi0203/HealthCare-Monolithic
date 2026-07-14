package com.health.healthcare_api.entity;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table

public class Patient {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer patientId;
	private String patientName;
	private String gender;
	private String patientIssues;
	private Long contactNumber;
	@OneToMany(mappedBy = "patient")
	private List<Appointment> appointments;
	public Patient() {
		
	}
	public Patient( String patientName, String gender, String patientIssues, Long contactNumber,
			List<Appointment> appointments) {
		super();
		this.patientName = patientName;
		this.gender = gender;
		this.patientIssues = patientIssues;
		this.contactNumber = contactNumber;
		this.appointments = appointments;
	}
	public Integer getPatientId() {
		return patientId;
	}
	public void setPatientId(Integer patientId) {
		this.patientId = patientId;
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
	public List<Appointment> getAppointments() {
		return appointments;
	}
	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}
	
}
