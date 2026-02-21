package com.project.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.entity.Doctor;
import com.project.repository.DoctorRepository;

@Repository
public class DoctorDao {
  
	@Autowired
	private DoctorRepository doctorRepo;
	
	public Doctor addDoctor(Doctor doctor) {
		return doctorRepo.save(doctor);
	}
	public List<Doctor> getAllDoctor(){
		return doctorRepo.findAll();
	}
	public Optional<Doctor> getDoctorById(Integer id){
		return doctorRepo.findById(id);
	}
	public List<Doctor> findBySpecialization(String Specialization){
		return doctorRepo.findBySpecialization(Specialization);
	}
	public List<Doctor> findBydept(Integer id){
		return doctorRepo.findByDepartment_DepartmentId(id);
	}
	public List<Doctor> findByPatient(Integer id){
		return doctorRepo.findByPatient(id);
	}
	
	public List<Doctor> findByAppointment(Integer id){
		return doctorRepo.findByAppointment(id);
	}
	
	public List<Doctor> findByDay(String day){
		return doctorRepo.findByAvailableDaysContaining(day);
	}
	
	public void deleteDoctor(Doctor d) {
		 doctorRepo.delete(d);
	}

}
