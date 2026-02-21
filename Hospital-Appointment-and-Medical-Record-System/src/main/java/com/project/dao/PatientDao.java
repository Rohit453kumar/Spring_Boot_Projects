package com.project.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.entity.Patient;
import com.project.repository.PatientRepository;

@Repository
public class PatientDao {
	
	@Autowired
	private PatientRepository patientRepo;
	
	public Patient savePatient(Patient p) {
		return patientRepo.save(p);
	}
	public List<Patient> getAllPatient(){
		return patientRepo.findAll();
	}
	public Optional<Patient> getPatientById(Integer id){
		return patientRepo.findById(id);
	}
	public Optional<Patient> findByphone(long phone){
		return patientRepo.findByPhone(phone);
	}
	public List<Patient> findByAgeGreaterThan(int age){
		return patientRepo.findByAgeGreaterThan(age);
	}
	public Optional<Patient> findByAppointment(Integer id){
		return patientRepo.findByAppointment(id);
	}
	public Optional<Patient> findByRecord(Integer id){
		return patientRepo.findByRecord(id);
	}
	public void deletePatient(Patient p) {
		patientRepo.delete(p);
	}

}
