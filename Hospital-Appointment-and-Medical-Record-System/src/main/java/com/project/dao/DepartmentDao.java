package com.project.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.entity.Department;
import com.project.repository.DepartmentRepository;

@Repository
public class DepartmentDao {
 
	@Autowired
	public DepartmentRepository departmentrepo;
	
	public Department saveDept(Department dept) {
		return departmentrepo.save(dept);
	}
	public List<Department> getDept(){
		return departmentrepo.findAll();
	}
	public Optional<Department> getByid(Integer id){
		return departmentrepo.findById(id);
	}
	
	public void deleteDept(Department dept) {
		departmentrepo.delete(dept);
	}
	public Department fetchByDeptName(String departmentName){
		return departmentrepo.findByDepartmentName(departmentName);
	}
	
}
