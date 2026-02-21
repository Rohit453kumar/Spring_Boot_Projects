package com.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.project.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
	
	Optional<Patient> findByPhone(long phone);
	
	List<Patient> findByAgeGreaterThan(int age);
	
	@Query("Select a.patient from Appointment a where a.appointementId=:id")
	Optional<Patient> findByAppointment (Integer id);
	
	@Query("Select m.patient from MedicalRecord m where m.recordId=:id")
	Optional<Patient> findByRecord(Integer id);
	

}
