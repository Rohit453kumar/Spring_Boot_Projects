package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.ResponseStructure;
import com.project.entity.Department;
import com.project.service.DepartmentService;

@RestController
@RequestMapping("/dept")
public class DepartmentController {

	@Autowired
	public DepartmentService departmentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Department>> createDept(@RequestBody Department dept) {
		return departmentService.saveDept(dept);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Department>>> FetchAllDept() {
		return departmentService.getDept();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Department>> FetchDepartmentById(@PathVariable Integer id){
		return departmentService.getDeptById(id);
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(@RequestBody Department dept){
		return departmentService.updateDepartment(dept);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteDepartment(@PathVariable Integer id){
		return departmentService.deleteDept(id);
	}
	@GetMapping("/name/{name}")
	public ResponseEntity<ResponseStructure<Department>> fetchDeptByName(@PathVariable String name){
		return departmentService.fetchByName(name);
	}
}
