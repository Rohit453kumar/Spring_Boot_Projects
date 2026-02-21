package com.project.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.entity.Prescription;
import com.project.repository.PrescriptionRepository;

@Repository
public class PrescriptionDao {
	
	@Autowired
	public PrescriptionRepository prescriptionRepo;
	
	public Prescription savePrescription(Prescription pr) {
		return prescriptionRepo.save(pr);
	}
	public List<Prescription> fetchAll(){
		return prescriptionRepo.findAll();
	}
	
	public Optional<Prescription> findById(Integer id){
		return prescriptionRepo.findById(id);
	}
	
	public List<Prescription> fetchByMedicalRecord(Integer medicalRecordId){
		return prescriptionRepo.findByMedicalRecord_RecordId(medicalRecordId);
	}
	
	public List<Prescription> fetchByPatient(Integer patientId){
		return prescriptionRepo.findByMedicalRecord_Patient_PatientId(patientId);
	}

}
