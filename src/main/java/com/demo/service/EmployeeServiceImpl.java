package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.EmployeeDao;
import com.demo.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;

    @Override
    public void saveEmployee(Employee employee) {
    	
    	employeeDao.saveEmployee(employee);

    }
    
    
    
    @Override
    public List<Employee> getAllEmployees() {

        return employeeDao.getAllEmployees();

    }
    
    
    
    @Override
    public void updateEmployee(Employee employee) {

        employeeDao.updateEmployee(employee);

    }
    
    
    
    
    @Override
    public void deleteEmployee(int id) {

        employeeDao.deleteEmployee(id);

    }
    
    
    
    

}