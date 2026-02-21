package com.project.controller;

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
import com.project.entity.Prescription;
import com.project.service.PrescriptionService;

@RestController
@RequestMapping("/pres")
public class PrescriptionController {
	
	@Autowired
	private PrescriptionService prescriptionService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Prescription>> createPrescription(@RequestBody Prescription p){
		return prescriptionService.createPrescription(p);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Prescription>>> fetchAllPrescription(){
		return prescriptionService.getAllPrescription();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionById(@PathVariable Integer id){
		return prescriptionService.getPrescriptionById(id);
	}
	
	@GetMapping("/medid/{medId}")
	public ResponseEntity<ResponseStructure<List<Prescription>>> fetchPrescriptionByMedicalRecord(@PathVariable Integer medId){
		return prescriptionService.fetchPrescriptionByMedicalRecord(medId);
	}
	
	@GetMapping("/patid/{patId}")
	public ResponseEntity<ResponseStructure<List<Prescription>>> fetchPrescriptionByPatient(@PathVariable Integer patId){
		return prescriptionService.fetchPrescriptionByPatient(patId);
	}

}
