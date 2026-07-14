package com.health.healthcare_api.service;

import com.health.healthcare_api.dto.AppointmentDTO;
import com.health.healthcare_api.dto.BookAppointmentRequest;

public interface AppointmentService {
	public AppointmentDTO bookAppointment(BookAppointmentRequest appointmentRequest);
}
