package com.project.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.ResponseStructure;
import com.project.entity.Appointment;
import com.project.service.AppointmentService;

@RestController
@RequestMapping("/appoint")
public class AppointmentController {
	@Autowired
	public AppointmentService appointmentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Appointment>> bookAppointment(@RequestBody Appointment a){
		return appointmentService.bookAppointment(a);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAllAppointment(){
		return appointmentService.getAllAppointment();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Appointment>> fetchById(@PathVariable Integer id ){
		return appointmentService.getAppointmentById(id);
	}
	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchByDate(@PathVariable LocalDate date){
		return appointmentService.fetchByDate(date);
	}
	
	@GetMapping("/docid/{docid}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchByDoctor(@PathVariable Integer docid){
		return appointmentService.fetchByDoctor(docid);
	}
	@GetMapping("/patid/{patid}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchByPatient(@PathVariable Integer patid){
		return appointmentService.fetchByPatient(patid);
	}
	@GetMapping("/stat/{stat}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchByStatus(@PathVariable String stat){
		return appointmentService.fetchByStatus(stat.toUpperCase());
	}
	
	@PutMapping("/cancel/{id}")
	public ResponseEntity<ResponseStructure<String>>  cancelAppointment(@PathVariable Integer id){
		return appointmentService.cancelAppointment(id);
	}
	
	@PutMapping("/status/{id}/{stat}")
	public ResponseEntity<ResponseStructure<Appointment>> updateStatus(@PathVariable Integer id,@PathVariable String stat){
		
		return appointmentService.updateStatus(id, stat);
	}

	

}
