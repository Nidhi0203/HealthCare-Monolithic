package com.health.healthcare_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.health.healthcare_api.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
	public List<Doctor> findBySpecialization(String specialization);
}
