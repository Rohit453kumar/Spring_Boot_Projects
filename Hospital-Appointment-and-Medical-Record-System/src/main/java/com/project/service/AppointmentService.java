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
import com.project.dto.ResponseStructure;
import com.project.entity.Appointment;
import com.project.entity.AppointmentStatus;

@Service
public class AppointmentService {
	
	@Autowired
	private AppointmentDao appointmentDao;
	
	
	public ResponseEntity<ResponseStructure<Appointment>> bookAppointment(Appointment a){
		ResponseStructure<Appointment> response=new ResponseStructure<Appointment>();
		
		if(appointmentDao.isDoctorBusy(a.getDoctor().getDoctorId(),a.getAppointmentDateTime())) {
			throw new AppointmentException("Appointment is already busy with some appointment");
		}
		if(appointmentDao.isPatientBusyonDate(a.getPatient().getPatientId(), a.getAppointmentDateTime().toLocalDate())) {
			throw new AppointmentException("Patient already has an appointment today");
		}
		if (a.getStatus() == null) {
            a.setStatus(AppointmentStatus.BOOKED);
        }
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Appointment Booked");
		response.setData(appointmentDao.saveAppointment(a));
		return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.CREATED);
		
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAllAppointment(){
		ResponseStructure<List<Appointment>> response=new ResponseStructure<List<Appointment>>();
		
		List<Appointment> lappointment=appointmentDao.fecthAll();
		
		if(!lappointment.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Detatils are retrieved");
			response.setData(lappointment);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Appointment details are availble");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> getAppointmentById(Integer id){
		ResponseStructure<Appointment> response=new ResponseStructure<Appointment>();
		Optional<Appointment> opt=appointmentDao.findById(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment with id "+id+" has been retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Appointment with id "+id+" does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchByDate(LocalDate date){
		ResponseStructure<List<Appointment>> response=new ResponseStructure<List<Appointment>>();
		List<Appointment> lappoint=appointmentDao.fetchByDate(date);
		
		if(!lappoint.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Detatils are retrieved for the date- "+date );
			response.setData(lappoint);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Appointment details are availble");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchByDoctor(Integer id){
		ResponseStructure<List<Appointment>> response=new ResponseStructure<List<Appointment>>();
		List<Appointment> lappoint=appointmentDao.fetchByDoctor(id);
		
		if(!lappoint.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Detatils are retrieved for the doctor with id- "+id );
			response.setData(lappoint);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Appointment details are availble");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchByPatient(Integer id){
		ResponseStructure<List<Appointment>> response=new ResponseStructure<List<Appointment>>();
		List<Appointment> lappoint=appointmentDao.fetchByPatient(id);
		
		if(!lappoint.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Detatils are retrieved for the patient with id- "+id );
			response.setData(lappoint);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Appointment details are availble");
		}
	}
	
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchByStatus(String status){
		ResponseStructure<List<Appointment>> response=new ResponseStructure<List<Appointment>>();
		List<Appointment> lappoint=appointmentDao.fetchByStatus(status);
		
		if(!lappoint.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Detatils of status"+status+"  has been retrieved");
			response.setData(lappoint);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Appointment details are availble");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>>  cancelAppointment(Integer id){
		ResponseStructure<String> response=new ResponseStructure<String>();
		
		Optional<Appointment> opt=appointmentDao.findById(id);
		if(opt.isPresent()) {
			Appointment a=opt.get();
			
			if(a.getStatus()==AppointmentStatus.BOOKED) {
				a.setStatus(AppointmentStatus.CANCELLED);
				appointmentDao.saveAppointment(a);
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Appintment with id "+id+" has been cancelled successfully");
				response.setData("Appintment Cancelled");
				return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
			}
			else {
				throw new AppointmentException("Only Booked Appointment Can be cancelled");
			}
		}
		else {
			throw new IdNotFoundException("Appointment with id "+id+" does not exist");
		}
	
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> updateStatus(Integer id, String status) {
		
		ResponseStructure<Appointment> response=new ResponseStructure<Appointment>();
		
		Optional<Appointment> opt=appointmentDao.findById(id);
		
		if(opt.isPresent()) {
			Appointment a=opt.get();
			if(status.equalsIgnoreCase("BOOKED")|| status.equalsIgnoreCase("COMPLETED")|| status.equalsIgnoreCase("CANCELLED")) {
				AppointmentStatus newStatus=AppointmentStatus.valueOf(status.toUpperCase());
				a.setStatus(newStatus);
				
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Appointment with id "+id+" status updated to "+newStatus);
				response.setData(appointmentDao.saveAppointment(a));
				
				return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
			}
			else {
				throw new AppointmentException("Invalid status: "+status);
			}
			
		}
		else {
			throw new IdNotFoundException("Appointment with id "+id+" does not exist");
		}
        
    }
	
	
	

}
