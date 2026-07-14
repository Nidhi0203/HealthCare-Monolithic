package com.health.healthcare_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.health.healthcare_api.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer>{
	@Query("select c from Patient c where c.contactNumber=:contactNumber")
	Optional<Patient> findByContactNumber(Long contactNumber);
}
