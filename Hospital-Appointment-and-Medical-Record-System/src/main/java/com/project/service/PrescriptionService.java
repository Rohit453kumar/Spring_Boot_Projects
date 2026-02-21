package com.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.Exception.AppointmentException;
import com.project.Exception.IdNotFoundException;
import com.project.Exception.NoRecordAvailableException;
import com.project.dao.MedicalRecordDao;
import com.project.dao.PrescriptionDao;
import com.project.dto.ResponseStructure;
import com.project.entity.MedicalRecord;
import com.project.entity.Prescription;

@Service
public class PrescriptionService {
	
	
	
	@Autowired
	private PrescriptionDao prescriptionDao;
	
	@Autowired
	private MedicalRecordDao medicalDao;
	
	public ResponseEntity<ResponseStructure<Prescription>> createPrescription(Prescription p){
		ResponseStructure<Prescription> response=new ResponseStructure<Prescription>();
		
		Integer recordId=null;
		
		if(p.getMedicalRecord()!=null && p.getMedicalRecord().getRecordId()!=null) {
			recordId=p.getMedicalRecord().getRecordId();
		}
		else {
			throw new AppointmentException("Valid Id is required");
		}
		
		Optional<MedicalRecord> opt=medicalDao.findById(recordId);
		if(opt.isPresent()) {
			p.setMedicalRecord(opt.get());
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Prescriptions created");
			response.setData(prescriptionDao.savePrescription(p));
			
			return new ResponseEntity<ResponseStructure<Prescription>>(response,HttpStatus.CREATED);
		}
		else {
			throw new IdNotFoundException("Medical Record with id "+recordId+" does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Prescription>>> getAllPrescription(){
		ResponseStructure<List<Prescription>> response=new ResponseStructure<List<Prescription>>();
		
		List<Prescription> lprescription=prescriptionDao.fetchAll();
		
		if(!lprescription.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Prescription Detatils are retrieved");
			response.setData(lprescription);
			return new ResponseEntity<ResponseStructure<List<Prescription>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No prescription details are availble");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionById(Integer id){
		ResponseStructure<Prescription> response=new ResponseStructure<Prescription>();
		Optional<Prescription> opt=prescriptionDao.findById(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Prescription with id "+id+" has been retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Prescription>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Prescription with id "+id+" does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Prescription>>> fetchPrescriptionByMedicalRecord(Integer id){
		
		ResponseStructure<List<Prescription>> response=new ResponseStructure<List<Prescription>>();
		
		List<Prescription> lPrescriptions=prescriptionDao.fetchByMedicalRecord(id);
		
		if(!lPrescriptions.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Prescription Detatils with medical record id "+id+" are retrieved");
			response.setData(lPrescriptions);
			return new ResponseEntity<ResponseStructure<List<Prescription>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No prescription for Medical Record of id "+id);
		}
	}
	
  public ResponseEntity<ResponseStructure<List<Prescription>>> fetchPrescriptionByPatient(Integer id){
		
		ResponseStructure<List<Prescription>> response=new ResponseStructure<List<Prescription>>();
		
		List<Prescription> lPrescriptions=prescriptionDao.fetchByPatient(id);
		
		if(!lPrescriptions.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Prescription Detatils with doctor id "+id+" are retrieved");
			response.setData(lPrescriptions);
			return new ResponseEntity<ResponseStructure<List<Prescription>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No prescription for provide by doctor id "+id);
		}
	}

}
