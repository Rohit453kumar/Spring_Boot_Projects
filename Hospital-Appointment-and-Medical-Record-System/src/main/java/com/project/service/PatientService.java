package com.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.Exception.IdNotFoundException;
import com.project.Exception.NoRecordAvailableException;
import com.project.dao.PatientDao;
import com.project.dto.ResponseStructure;
import com.project.entity.Patient;

@Service
public class PatientService {
	
	@Autowired
	private PatientDao patientDao;
	
	public ResponseEntity<ResponseStructure<Patient>> addPatient(Patient p){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		
		if(patientDao.findByphone(p.getPhone()).isPresent()) {
			response.setStatusCode(HttpStatus.BAD_REQUEST.value());
			response.setMessage("Patient already Exist");
			response.setData(null);
		}
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Patient Detatils are created ");
		response.setData(patientDao.savePatient(p));
		return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatient(){
		ResponseStructure<List<Patient>> response=new ResponseStructure<List<Patient>>();
		
		List<Patient> lpat=patientDao.getAllPatient();
		
		if(!lpat.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient Detatils are retrieved");
			response.setData(lpat);
			return new ResponseEntity<ResponseStructure<List<Patient>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Patient details are availble");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<Patient>> getPatientById(Integer id){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		Optional<Patient> opt=patientDao.getPatientById(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient with id "+id+" has been retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Patient with id "+id+" does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> getPatientByPhone(long phone){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		Optional<Patient> opt=patientDao.findByphone(phone);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient with phone number "+phone+" has been retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Patient with phone number "+phone+" does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Patient>>> fetchPatientGreaterThan(int age){
		ResponseStructure<List<Patient>> response=new ResponseStructure<List<Patient>>();
		
		List<Patient> lpat=patientDao.findByAgeGreaterThan(age);
		
		if(!lpat.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient Detatils are retrieved");
			response.setData(lpat);
			return new ResponseEntity<ResponseStructure<List<Patient>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Patient with age greater than "+age+ " does not exist");
		}
	}
	public ResponseEntity<ResponseStructure<Patient>> findByAppointment(Integer id){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		
		Optional<Patient> opt=patientDao.findByAppointment(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient Detatils are retrieved for the Appointment");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
		throw new NoRecordAvailableException("Patient details for the Appointment are not available");	
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> findByRecord(Integer id){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		
		Optional<Patient> opt=patientDao.findByRecord(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient Detatils are retrieved for the Records");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
		throw new NoRecordAvailableException("Patient details for the Records  are not available");	
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(Patient pat){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		if(pat.getPatientId()==null) {
			throw new IdNotFoundException("Patient with id "+pat.getPatientId()+" must be passed for the update "); 
		}
		Optional<Patient> opt=patientDao.getPatientById(pat.getPatientId());
		
		if(opt.isPresent()) {
			Patient updateDept=patientDao.savePatient(pat);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient with id "+pat.getPatientId()+" has been upadted Successfully");
			response.setData(updateDept);
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Patient with id "+pat.getPatientId()+" does not exist in the Database");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> deletePatient(Integer id){
		ResponseStructure<String> response=new ResponseStructure<String>();
		
		Optional<Patient> opt=patientDao.getPatientById(id);
		if(opt.isPresent()) {
			patientDao.deletePatient(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient Deleted Successfully");
			response.setData("Success");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Patient with id "+id+ " does not exist");
		}
	}
	

}
