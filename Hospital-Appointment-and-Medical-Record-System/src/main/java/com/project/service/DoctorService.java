package com.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.Exception.IdNotFoundException;
import com.project.Exception.NoRecordAvailableException;
import com.project.dao.DepartmentDao;
import com.project.dao.DoctorDao;
import com.project.dto.ResponseStructure;
import com.project.entity.Doctor;

@Service
public class DoctorService {
	
	@Autowired
	private DoctorDao doctorDao;
	
	@Autowired
	private DepartmentDao departmentDao;
	
	public ResponseEntity<ResponseStructure<Doctor>> addDoctor(Doctor d){
		
		int deptId=d.getDepartment().getDepartmentId();
		
		ResponseStructure<Doctor> response=new ResponseStructure<Doctor>();
		if(!departmentDao.getByid(deptId).isEmpty()) {
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Doctor Detatils are created ");
		response.setData(doctorDao.addDoctor(d));
		return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.CREATED);
		}
		else {
			throw new IdNotFoundException("Department Id "+deptId+" does not exist");
		}
		
	}
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDocotr(){
		ResponseStructure<List<Doctor>> response=new ResponseStructure<List<Doctor>>();
		
		List<Doctor> ldoc=doctorDao.getAllDoctor();
		
		if(!ldoc.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Detatils are retrieved");
			response.setData(ldoc);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Doctor details are availble");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorById(Integer id){
		ResponseStructure<Doctor> response=new ResponseStructure<Doctor>();
		Optional<Doctor> opt=doctorDao.getDoctorById(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor with id "+id+" has been retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Doctor with id "+id+" does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchBySpecialization(String specialization){
	      
		ResponseStructure<List<Doctor>> response=new ResponseStructure<List<Doctor>>();
		
		List<Doctor> ldoc=doctorDao.findBySpecialization(specialization);
		
		if(!ldoc.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor with name "+specialization+" has beeen fetched successfully");
			response.setData(ldoc);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Doctor with name "+specialization+" does not exist ");
		}
		
	}
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchByDept(Integer id){
	      
		ResponseStructure<List<Doctor>> response=new ResponseStructure<List<Doctor>>();
		
		List<Doctor> ldoc=doctorDao.findBydept(id);
		
		if(!ldoc.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor with Doctor id "+id+" has beeen fetched successfully");
			response.setData(ldoc);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Doctor with Doctor id "+id+" does not exist ");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchBypatient(Integer id){
	      
		ResponseStructure<List<Doctor>> response=new ResponseStructure<List<Doctor>>();
		
		List<Doctor> ldoc=doctorDao.findByPatient(id);
		
		if(!ldoc.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor with Patient id "+id+" has beeen fetched successfully");
			response.setData(ldoc);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Doctor with pateint id "+id+" does not exist ");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchByAppointment(Integer id){
	      
		ResponseStructure<List<Doctor>> response=new ResponseStructure<List<Doctor>>();
		
		List<Doctor> ldoc=doctorDao.findByAppointment(id);
		
		if(!ldoc.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor with Appointemnt id "+id+" has beeen fetched successfully");
			response.setData(ldoc);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Doctor with Appointment id "+id+" does not exist ");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> fetchByAvailbleDays(String day){
	      
		ResponseStructure<List<Doctor>> response=new ResponseStructure<List<Doctor>>();
		
		List<Doctor> ldoc=doctorDao.findByDay(day);
		
		if(!ldoc.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctors fetched successfully for " + day);
			response.setData(ldoc);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Doctor with day "+day+ " has not been availble");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(Doctor doc){
		ResponseStructure<Doctor> response=new ResponseStructure<Doctor>();
		if(doc.getDoctorId()==null) {
			throw new IdNotFoundException("Doctor with id "+doc.getDoctorId()+" must be passed for the update "); 
		}
		Optional<Doctor> opt=doctorDao.getDoctorById(doc.getDoctorId());
		
		if(opt.isPresent()) {
			Doctor updateDept=doctorDao.addDoctor(doc);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor with id "+doc.getDoctorId()+" has been upadted Successfully");
			response.setData(updateDept);
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Doctor with id "+doc.getDoctorId()+" does not exist in the Database");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(Integer id){
		ResponseStructure<String> response=new ResponseStructure<String>();
		
		Optional<Doctor> opt=doctorDao.getDoctorById(id);
		if(opt.isPresent()) {
			doctorDao.deleteDoctor(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Deleted Successfully");
			response.setData("Success");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Doctor with id "+id+ " does not exist");
		}
	}
		

}
