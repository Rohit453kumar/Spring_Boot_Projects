package com.project.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.Appointment;
import com.project.entity.AppointmentStatus;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer>{
  
	boolean existsByDoctor_DoctorIdAndAppointmentDateTime(Integer doctorId,LocalDateTime dateTime);
	
	
	boolean existsByPatient_PatientIdAndAppointmentDateTimeBetween(Integer patientId,LocalDateTime start,LocalDateTime end);
	
	List<Appointment> findByAppointmentDateTimeBetween(LocalDateTime start,LocalDateTime end);
	
	List<Appointment> findByDoctor_DoctorId(Integer id);
	
	List<Appointment> findByPatient_PatientId(Integer id);
	
	List<Appointment> findByStatus(AppointmentStatus status);
}
