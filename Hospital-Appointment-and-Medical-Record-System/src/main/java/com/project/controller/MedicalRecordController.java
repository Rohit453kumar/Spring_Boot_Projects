package com.project.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.ResponseStructure;
import com.project.entity.MedicalRecord;
import com.project.service.MedicalRecordService;

@RestController
@RequestMapping("/rec")
public class MedicalRecordController {
	
	@Autowired
	public MedicalRecordService medicalRecordService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<MedicalRecord>> createRecord(@RequestBody MedicalRecord mr){
		
		return  medicalRecordService.createRecord(mr);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllRecord() {
		return medicalRecordService.getAllRecord();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> fetchById(@PathVariable Integer id ){
		return medicalRecordService.getRecordById(id);
	}
	@GetMapping("/pat/{patid}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchByPatient(@PathVariable Integer patid) {
		return medicalRecordService.fetchByPatient(patid);
	}
	
	@GetMapping("/doc/{docid}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchByDoctor(@PathVariable Integer docid) {
		return medicalRecordService.fetchByDoctor(docid);
	}
	
	@GetMapping("/appoint/docOrPat/{patid}/{docid}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchByAppointment(@PathVariable Integer patid,@PathVariable Integer docid) {
		return medicalRecordService.fetchByAppointment(patid, docid);
	}
	
	@GetMapping("/visitdate/{date}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchByVisitDate(@PathVariable LocalDate date){
		return medicalRecordService.fetchByVisitDate(date);
	}
	

}
