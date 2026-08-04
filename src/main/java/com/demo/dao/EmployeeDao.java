package com.demo.dao;

import java.util.List;
import com.demo.model.Employee;

public interface EmployeeDao {

	void saveEmployee(Employee employee);

	List<Employee> getAllEmployees();

	Employee getEmployeeById(int id);

	void updateEmployee(Employee employee);

	void deleteEmployee(int id);

}
