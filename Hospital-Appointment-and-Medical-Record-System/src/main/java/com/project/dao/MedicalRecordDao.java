package com.project.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.entity.MedicalRecord;
import com.project.repository.MedicalRecordRepository;

@Repository
public class MedicalRecordDao {
	
	@Autowired
	private MedicalRecordRepository medicalRepo;
	
	
	public MedicalRecord saveMedicalRecord(MedicalRecord mr) {
		return medicalRepo.save(mr);
	}
	
	public List<MedicalRecord> fetchAll(){
		return medicalRepo.findAll();
	}
	
	
	public Optional<MedicalRecord> findById(Integer id){
		return medicalRepo.findById(id);
	}
	
	public List<MedicalRecord> fetchByPatient(Integer patientId){
		return medicalRepo.findByPatient_PatientId(patientId);
	}
	
	public List<MedicalRecord> fetchByDoctor(Integer doctorId){
		return medicalRepo.findByDoctorR_DoctorId(doctorId);
	}
	
	public List<MedicalRecord> fetchByAppointment(Integer patientId,Integer doctorId){
		return medicalRepo.findByPatient_PatientIdAndDoctorR_DoctorId(patientId, doctorId);
	}
	
	public List<MedicalRecord> fetchByVisitDate(LocalDate date){

		return medicalRepo.findByVisitDate(date);
	}

}
