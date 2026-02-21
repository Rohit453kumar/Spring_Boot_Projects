package com.project.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.Exception.AppointmentException;
import com.project.Exception.IdNotFoundException;
import com.project.Exception.NoRecordAvailableException;
import com.project.dao.AppointmentDao;
import com.project.dao.MedicalRecordDao;
import com.project.dto.ResponseStructure;
import com.project.entity.Appointment;
import com.project.entity.AppointmentStatus;
import com.project.entity.MedicalRecord;

@Service
public class MedicalRecordService {
	
	@Autowired
	public MedicalRecordDao medicalDao;
	
	@Autowired
	public AppointmentDao appointDao;
	
	public ResponseEntity<ResponseStructure<MedicalRecord>> createRecord(MedicalRecord record){
		ResponseStructure<MedicalRecord> response=new ResponseStructure<MedicalRecord>();
		
		Integer docid=record.getDoctorR().getDoctorId();
		Integer patid=record.getPatient().getPatientId();
		LocalDate date=record.getVisitDate();
		
		List<Appointment> patientAppoiintment=appointDao.fetchByPatient(patid);
		boolean appointmentCompleted=false;
		
		if(!patientAppoiintment.isEmpty()) {
			for(Appointment a:patientAppoiintment) {
				if(a.getDoctor().getDoctorId()==docid &&
						a.getAppointmentDateTime().toLocalDate().equals(date) && a.getStatus()==AppointmentStatus.COMPLETED) {
					appointmentCompleted=true;
					break;
				}
			}
		}
		if(!appointmentCompleted) {
			throw new AppointmentException("Medical Record can only be created after appointment Completion");
		}
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Medical record Completed");
		response.setData(medicalDao.saveMedicalRecord(record));
		
		return new ResponseEntity<ResponseStructure<MedicalRecord>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllRecord(){
		ResponseStructure<List<MedicalRecord>> response=new ResponseStructure<List<MedicalRecord>>();
		
		List<MedicalRecord> lmed_rec=medicalDao.fetchAll();
		
		if(!lmed_rec.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical Records Detatils are retrieved");
			response.setData(lmed_rec);
			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Medical records details are availble");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<MedicalRecord>> getRecordById(Integer id){
		ResponseStructure<MedicalRecord> response=new ResponseStructure<MedicalRecord>();
		Optional<MedicalRecord> opt=medicalDao.findById(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical Record with id "+id+" has been retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<MedicalRecord>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Medical Record with id "+id+" does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchByPatient(Integer id){
		ResponseStructure<List<MedicalRecord>> response=new ResponseStructure<List<MedicalRecord>>();
		List<MedicalRecord> lMedicalRecord=medicalDao.fetchByPatient(id);
		
		if(!lMedicalRecord.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Detatils are retrieved for the patient with id- "+id );
			response.setData(lMedicalRecord);
			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Medical records details are availble");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchByDoctor(Integer id){
		ResponseStructure<List<MedicalRecord>> response=new ResponseStructure<List<MedicalRecord>>();
		List<MedicalRecord> lMedicalRecord=medicalDao.fetchByDoctor(id);
		
		if(!lMedicalRecord.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical  Detatils are retrieved for the doctor with id- "+id );
			response.setData(lMedicalRecord);
			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Medical Records are availble");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchByAppointment(Integer patientId,Integer doctorId){
	      
		ResponseStructure<List<MedicalRecord>> response=new ResponseStructure<List<MedicalRecord>>();
		
		List<MedicalRecord> lMedicalRecord=medicalDao.fetchByAppointment(patientId, doctorId);
		if(!lMedicalRecord.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical records retrieved for patient id: "+patientId+" and doctorId:  "+doctorId);
			response.setData(lMedicalRecord);
			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Medical records retrieved for patient id"+patientId+" and doctorId "+doctorId+" does not exist");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchByVisitDate(LocalDate date){
		
		ResponseStructure<List<MedicalRecord>> response=new ResponseStructure<List<MedicalRecord>>();
		
		List<MedicalRecord> lMedicalRecord=medicalDao.fetchByVisitDate(date);
		
		if(!lMedicalRecord.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical Records retrieved for visit date "+date);
			response.setData(lMedicalRecord);
			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Medical Records for visit date "+date);
		}
	}


}
