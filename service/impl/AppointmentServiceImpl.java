package com.health.healthcare_api.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.health.healthcare_api.dto.AppointmentDTO;
import com.health.healthcare_api.dto.BookAppointmentRequest;
import com.health.healthcare_api.entity.Appointment;
import com.health.healthcare_api.entity.Doctor;
import com.health.healthcare_api.entity.Patient;
import com.health.healthcare_api.enums.Status;
import com.health.healthcare_api.exception.AppointmentAlreadyBookedException;
import com.health.healthcare_api.exception.DoctorNotFoundException;
import com.health.healthcare_api.repository.AppointmentRepository;
import com.health.healthcare_api.repository.DoctorRepository;
import com.health.healthcare_api.repository.PatientRepository;
import com.health.healthcare_api.service.AppointmentService;
import com.health.healthcare_api.service.PatientService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientService patientService;

    @Override
    public AppointmentDTO bookAppointment(BookAppointmentRequest request) {

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found"));
        Patient patient;

        Optional<Patient> existingPatient =
                patientRepository.findByContactNumber(request.getContactNumber());

        if (existingPatient.isPresent()) {
            patient = existingPatient.get();
        } else {
            patient = patientService.createNewPatient(request);
        }
        boolean alreadyBooked = appointmentRepository
                .existsByDoctorAndAppointmentDateAndAppointmentTime(
                        doctor,
                        request.getAppointmentDate(),
                        request.getAppointmentTime());

        if (alreadyBooked) {
            throw new AppointmentAlreadyBookedException(
                    "Appointment slot already booked");
        }
        Appointment appointment = new Appointment();

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setStatus(Status.CONFIRMED);
        appointment = appointmentRepository.save(appointment);
        AppointmentDTO dto = new AppointmentDTO();

        dto.setAppointmentId(appointment.getAppointmentId());
        dto.setAppointmentDate(appointment.getAppointmentDate());
        dto.setAppointmentTime(appointment.getAppointmentTime());
        dto.setStatus(appointment.getStatus());
        dto.setDoctorName(doctor.getDoctorName());
        dto.setPatientName(patient.getPatientName());

        return dto;
    }
}