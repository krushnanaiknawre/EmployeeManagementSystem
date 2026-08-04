package com.demo.service;

import java.util.List;

import com.demo.model.Employee;

public interface EmployeeService {
	
	void saveEmployee(Employee employee);
	
	List<Employee> getAllEmployees();
	
	void updateEmployee(Employee employee);
	
	void deleteEmployee(int id);

}
