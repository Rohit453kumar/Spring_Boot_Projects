package com.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Integer> {
	
	List<Prescription> findByMedicalRecord_RecordId(Integer medicalRecordId);
	
	List<Prescription> findByMedicalRecord_Patient_PatientId(Integer patientId);

}
