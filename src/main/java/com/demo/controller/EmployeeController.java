package com.demo.controller;

import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.dto.EmployeeRequestDTO;
import com.demo.dto.EmployeeResponseDTO;
import com.demo.mapper.EmployeeMapper;
import com.demo.service.EmployeeService;

@RestController
public class EmployeeController {
	

	@Autowired
	private EmployeeService employeeService;

	@PostMapping("/saveEmployee")
	public ResponseEntity<String> saveEmployee(@Valid @RequestBody EmployeeRequestDTO dto) {

	    employeeService.saveEmployee(EmployeeMapper.toEntity(dto));

	    return new ResponseEntity<>("Employee Saved Successfully", HttpStatus.CREATED);
	}
	
	
	@GetMapping("/getAllEmployees")
	public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {

	    List<EmployeeResponseDTO> employees = employeeService.getAllEmployees()
	            .stream()
	            .map(EmployeeMapper::toResponseDTO)
	            .collect(Collectors.toList());

	    return new ResponseEntity<>(employees, HttpStatus.OK);

	}
	
	

	
	

	
	@PutMapping("/updateEmployee")
	public ResponseEntity<String> updateEmployee(@Valid @RequestBody EmployeeRequestDTO dto) {

	    employeeService.updateEmployee(EmployeeMapper.toEntity(dto));

	    return new ResponseEntity<>("Employee Updated Successfully", HttpStatus.OK);

	}
	
	
	
	
	
	
	

	@DeleteMapping("/deleteEmployee/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable int id) {

	    employeeService.deleteEmployee(id);

	    return new ResponseEntity<>("Employee Deleted Successfully", HttpStatus.OK);
	}

}