package com.project.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.MedicalRecord;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer> {
	
	List<MedicalRecord> findByPatient_PatientId(Integer patientId);
	List<MedicalRecord> findByDoctorR_DoctorId(Integer doctorId);
	List<MedicalRecord> findByPatient_PatientIdAndDoctorR_DoctorId(Integer patientId,Integer doctorId);
	List<MedicalRecord> findByVisitDate(LocalDate date );

}
