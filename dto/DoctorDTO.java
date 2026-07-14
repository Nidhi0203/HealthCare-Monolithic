package com.health.healthcare_api.dto;

import java.time.LocalDate;

import lombok.Data;
@Data
public class DoctorDTO {
	private Integer doctorId;
	private String doctorName;
	private String specialization;
	private String availableTime;
	private LocalDate availableDate;
	public DoctorDTO() {}
	public DoctorDTO(Integer doctorId, String doctorName, String specialization, String availableTime,
			LocalDate availableDate) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.availableTime = availableTime;
		this.availableDate = availableDate;
	}
	public Integer getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(Integer doctorId) {
		this.doctorId = doctorId;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getSpecialization() {
		return specialization;
	}
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	public String getAvailableTime() {
		return availableTime;
	}
	public void setAvailableTime(String availableTime) {
		this.availableTime = availableTime;
	}
	public LocalDate getAvailableDate() {
		return availableDate;
	}
	public void setAvailableDate(LocalDate availableDate) {
		this.availableDate = availableDate;
	}
	
}
