package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.ResponseStructure;
import com.project.entity.Patient;
import com.project.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	
	@Autowired
	private PatientService patientService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Patient>> RegisterPatient(@RequestBody Patient p){
		return patientService.addPatient(p);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Patient>>> fetchAllPatient(){
		return patientService.getAllPatient();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Patient>> fetchPatientById(@PathVariable Integer id){
		return patientService.getPatientById(id);
	}
	
	@GetMapping("/cell/{phone}")
	public ResponseEntity<ResponseStructure<Patient>> fetchPatientByPhone(@PathVariable long phone){
		return patientService.getPatientByPhone(phone);
	}
	
	@GetMapping("/age/{age}")
	public ResponseEntity<ResponseStructure<List<Patient>>> fetchPatientbyAgeGreaterThan(@PathVariable int age){
		return patientService.fetchPatientGreaterThan(age);
	}
	
	@GetMapping("/appid/{apid}")
	public ResponseEntity<ResponseStructure<Patient>> fetchPatientByAppointment(@PathVariable Integer apid){
		return patientService.findByAppointment(apid);
	}
	
	@GetMapping("/rid/{rid}")
	public ResponseEntity<ResponseStructure<Patient>> fetchPatientByRecord(@PathVariable Integer rid){
		return patientService.findByRecord(rid);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(@RequestBody Patient pat) {
		return patientService.updatePatient(pat);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deletePatient(@PathVariable Integer id) {
		return patientService.deletePatient(id);
	}
	

}
