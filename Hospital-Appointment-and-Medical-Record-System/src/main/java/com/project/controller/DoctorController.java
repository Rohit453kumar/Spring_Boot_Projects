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
import com.project.entity.Doctor;
import com.project.service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	
	@Autowired
	private DoctorService docService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Doctor>> addDoctor(@RequestBody Doctor d){
		return docService.addDoctor(d);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctor() {
		return docService.getAllDocotr();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Doctor>> fetchDoctorById(@PathVariable Integer id){
		return docService.getDoctorById(id);
	}
	@GetMapping("/special/{special}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchByspecialization(@PathVariable String special){
		return docService.fetchBySpecialization(special);
	}
	@GetMapping("/deptid/{id}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchByDept(@PathVariable Integer id){
		return docService.fetchByDept(id);
	}
	
	@GetMapping("/patientid/{id}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchByPatient(@PathVariable Integer id){
		return docService.fetchBypatient(id);
	}
	
	@GetMapping("/apptid/{id}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchByAppt(@PathVariable Integer id){
		return docService.fetchByAppointment(id);
	}
	@GetMapping("/available/{day}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchByday(@PathVariable String day){
		return docService.fetchByAvailbleDays(day);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(@RequestBody Doctor doc) {
		return docService.updateDoctor(doc);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(@PathVariable Integer id) {
		return docService.deleteDoctor(id);
	}
	

}
