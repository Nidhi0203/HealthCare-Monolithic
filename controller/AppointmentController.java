package com.health.healthcare_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.health.healthcare_api.dto.AppointmentDTO;
import com.health.healthcare_api.dto.BookAppointmentRequest;
import com.health.healthcare_api.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
	@Autowired
	private AppointmentService appointmentService;
	@PostMapping("/")
	public AppointmentDTO bookAppointment(@RequestBody BookAppointmentRequest bookAppointmentRequest) {
	    return appointmentService.bookAppointment(bookAppointmentRequest);
	}
}