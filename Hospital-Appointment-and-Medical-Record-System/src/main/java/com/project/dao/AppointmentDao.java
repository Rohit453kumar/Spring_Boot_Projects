package com.project.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.entity.Appointment;
import com.project.entity.AppointmentStatus;
import com.project.repository.AppointmentRepository;

@Repository
public class AppointmentDao {
	
	@Autowired
	private AppointmentRepository appointmentRepo;
	
	public Appointment saveAppointment(Appointment a) {
		return appointmentRepo.save(a);
	}
	public List<Appointment> fecthAll(){
		return appointmentRepo.findAll();
	}
	public Optional<Appointment> findById(Integer id){
		return appointmentRepo.findById(id);
	}
	
	public List<Appointment> fetchByDate(LocalDate date){
		
		LocalDateTime startOfDay=date.atStartOfDay();
		LocalDateTime endOfDay=date.atTime(23,59,59);
		
		return appointmentRepo.findByAppointmentDateTimeBetween(startOfDay, endOfDay);
	}
	
	public List<Appointment> fetchByDoctor(Integer id){
		return appointmentRepo.findByDoctor_DoctorId(id);
	}
	
	public List<Appointment> fetchByPatient(Integer id){
		return appointmentRepo.findByPatient_PatientId(id);
	}
	
	public List<Appointment> fetchByStatus(String status){
		return appointmentRepo.findByStatus(AppointmentStatus.valueOf(status.toUpperCase()));
	}
	
	
	public boolean isDoctorBusy(Integer doctorId,LocalDateTime time) {
		return appointmentRepo.existsByDoctor_DoctorIdAndAppointmentDateTime(doctorId, time);
	}
	
	public boolean isPatientBusyonDate(Integer patientId,LocalDate date) {
		
		LocalDateTime startOfDay=date.atStartOfDay();
		LocalDateTime endOfDay=date.atTime(23,59,59);
		
		return appointmentRepo.existsByPatient_PatientIdAndAppointmentDateTimeBetween(patientId, startOfDay, endOfDay);
	}

}
