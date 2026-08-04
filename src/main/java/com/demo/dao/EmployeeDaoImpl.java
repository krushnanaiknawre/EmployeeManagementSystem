package com.demo.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.demo.exception.EmployeeNotFoundException;
import com.demo.model.Employee;

	@Repository
	public class EmployeeDaoImpl implements EmployeeDao {
		
		@PersistenceContext
		private EntityManager entityManager;

		
		
		@Transactional
		@Override
		public void saveEmployee(Employee employee) {
			
			entityManager.persist(employee);
			
		}

		@Override
		public List<Employee> getAllEmployees() {

		    return entityManager.createQuery("from Employee", Employee.class)
		                        .getResultList();
		}
		
		
		
		
		
//		@Override
//		public Employee getEmployeeById(int id) {
//			// TODO Auto-generated method stub
//			return null;
//		}
		
		
		
		

		@Transactional
		@Override
		public void updateEmployee(Employee employee) {

		    entityManager.merge(employee);

		}
		
		
		
		
		
		
		

		@Transactional
		@Override
		public void deleteEmployee(int id) {

		    Employee employee = entityManager.find(Employee.class, id);

		    if (employee == null) {
		        throw new EmployeeNotFoundException("Employee with id " + id + " not found");
		    }

		    entityManager.remove(employee);

		}
		
		
		
		

		@Override
		public Employee getEmployeeById(int id) {
			// TODO Auto-generated method stub
			return null;
		}

	}
