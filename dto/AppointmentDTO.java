package com.health.healthcare_api.dto;

import java.time.LocalDate;

import com.health.healthcare_api.entity.Doctor;
import com.health.healthcare_api.enums.Status;

import lombok.Data;
@Data
public class AppointmentDTO {
	private Integer appointmentId;
    private LocalDate appointmentDate;
    private String appointmentTime;
    private Status status;
    private String doctorName;
    private String patientName;
    public AppointmentDTO() {
    	
    }
	public AppointmentDTO(Integer appointmentId, LocalDate appointmentDate, String appointmentTime, Status status,
			String doctorName, String patientName) {
		super();
		this.appointmentId = appointmentId;
		this.appointmentDate = appointmentDate;
		this.appointmentTime = appointmentTime;
		this.status = status;
		this.doctorName = doctorName;
		this.patientName = patientName;
	}
	public Integer getAppointmentId() {
		return appointmentId;
	}
	public void setAppointmentId(Integer appointmentId) {
		this.appointmentId = appointmentId;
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
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
    
}
