package com.health.healthcare_api.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.health.healthcare_api.entity.Appointment;
import com.health.healthcare_api.entity.Doctor;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer>{

	boolean existsByDoctorAndAppointmentDateAndAppointmentTime(Doctor doctor, LocalDate appointmentDate,
			String appointmentTime);

}
