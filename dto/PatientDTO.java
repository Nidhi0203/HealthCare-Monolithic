package com.health.healthcare_api.dto;

import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class PatientDTO {
	private Integer patientId;
	private String patientName;
	private String gender;
	private String patientIssues;
	private Long contactNumber;
	public PatientDTO() {
		
	}
	public PatientDTO(Integer patientId, String patientName, String gender, String patientIssues, Long contactNumber) {
		super();
		this.patientId = patientId;
		this.patientName = patientName;
		this.gender = gender;
		this.patientIssues = patientIssues;
		this.contactNumber = contactNumber;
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
	
}
