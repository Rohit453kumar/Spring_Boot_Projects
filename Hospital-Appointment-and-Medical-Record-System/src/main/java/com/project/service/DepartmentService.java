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
import com.project.dto.ResponseStructure;
import com.project.entity.Department;

@Service
public class DepartmentService {
	@Autowired
	public DepartmentDao departmentDao;
	
	public ResponseEntity<ResponseStructure<Department>> saveDept(Department dept){
		ResponseStructure<Department> response=new ResponseStructure<Department>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Department Detatils are created ");
		response.setData(departmentDao.saveDept(dept));
		return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.CREATED);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Department>>> getDept(){
		ResponseStructure<List<Department>> response=new ResponseStructure<List<Department>>();
		
		List<Department> ldept=departmentDao.getDept();
		if(!ldept.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department Detatils are retrieved");
			response.setData(ldept);
			return new ResponseEntity<ResponseStructure<List<Department>>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Departemnt details are availble");
		}
	}
	public ResponseEntity<ResponseStructure<Department>> getDeptById(Integer id){
		ResponseStructure<Department> response=new ResponseStructure<Department>();
		Optional<Department> opt=departmentDao.getByid(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department with id "+id+" has been retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Department with id "+id+" does not exist");
		}
	}
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(Department dept){
		ResponseStructure<Department> response=new ResponseStructure<Department>();
		if(dept.getDepartmentId()==null) {
			throw new IdNotFoundException("Department with id "+dept.getDepartmentId()+" must be passed for the update "); 
		}
		Optional<Department> opt=departmentDao.getByid(dept.getDepartmentId());
		
		if(opt.isPresent()) {
			Department updateDept=departmentDao.saveDept(dept);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department with id "+dept.getDepartmentId()+" has been upadted Successfully");
			response.setData(updateDept);
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Department with id "+dept.getDepartmentId()+" does not exist in the Database");
		}
	}
	public ResponseEntity<ResponseStructure<String>> deleteDept(Integer id){
		ResponseStructure<String> response=new ResponseStructure<String>();
		
		Optional<Department> opt=departmentDao.getByid(id);
		if(opt.isPresent()) {
			departmentDao.deleteDept(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department Deleted Successfully");
			response.setData("Success");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Department with id "+id+ " does not exist");
		}
	}
	public ResponseEntity<ResponseStructure<Department>> fetchByName(String departmentName){
      
		ResponseStructure<Department> response=new ResponseStructure<Department>();
		
		Department dept=departmentDao.fetchByDeptName(departmentName);
		if(dept!=null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department with name "+departmentName+" has beeen fetched successfully");
			response.setData(dept);
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Department with name "+departmentName+" does not exist ");
		}
		
	}
	
	

}
