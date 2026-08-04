package com.demo.mapper;

import com.demo.dto.EmployeeRequestDTO;
import com.demo.dto.EmployeeResponseDTO;
import com.demo.model.Employee;

public class EmployeeMapper {

    public static Employee toEntity(EmployeeRequestDTO dto) {
    	

        Employee employee = new Employee();
        
        employee.setId(dto.getId());
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setMobile(dto.getMobile());
        employee.setDepartment(dto.getDepartment());
        employee.setDesignation(dto.getDesignation());
        employee.setSalary(dto.getSalary());
        employee.setAddress(dto.getAddress());
        employee.setJoiningDate(dto.getJoiningDate());

        return employee;
    }
    
    
    public static EmployeeResponseDTO toResponseDTO(Employee employee) {

        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        
        
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setMobile(employee.getMobile());
        dto.setDepartment(employee.getDepartment());
        dto.setDesignation(employee.getDesignation());
        dto.setSalary(employee.getSalary());
        dto.setAddress(employee.getAddress());
        dto.setJoiningDate(employee.getJoiningDate());

        return dto;
    }
    

}