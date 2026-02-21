package com.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.project.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
	
	public List<Doctor>  findBySpecialization(String specialization);
	
	public List<Doctor> findByDepartment_DepartmentId(Integer id);
	
	@Query("Select a.doctor From Appointment a Where a.patient.patientId = :pId")
    public List<Doctor> findByPatient(Integer pId);
	
	@Query("Select a.doctor From Appointment a where a.appointementId = :id")
	public List<Doctor> findByAppointment(Integer id);
	
	public List<Doctor> findByAvailableDaysContaining(String day);

}
