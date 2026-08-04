package com.demo.dto;

	public class EmployeeResponseDTO {

	    private int id;
	    private String name;
	    private String email;
	    private String mobile;
	    private String department;
	    private String designation;
	    private double salary;
	    private String address;
	    private String joiningDate;
		public EmployeeResponseDTO(int id, String name, String email, String mobile, String department,
				String designation, double salary, String address, String joiningDate) {
			super();
			this.id = id;
			this.name = name;
			this.email = email;
			this.mobile = mobile;
			this.department = department;
			this.designation = designation;
			this.salary = salary;
			this.address = address;
			this.joiningDate = joiningDate;
		}
		public EmployeeResponseDTO() {
			super();
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getMobile() {
			return mobile;
		}
		public void setMobile(String mobile) {
			this.mobile = mobile;
		}
		public String getDepartment() {
			return department;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public String getDesignation() {
			return designation;
		}
		public void setDesignation(String designation) {
			this.designation = designation;
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getJoiningDate() {
			return joiningDate;
		}
		public void setJoiningDate(String joiningDate) {
			this.joiningDate = joiningDate;
		}
		@Override
		public String toString() {
			return "EmployeeResponseDTO [id=" + id + ", name=" + name + ", email=" + email + ", mobile=" + mobile
					+ ", department=" + department + ", designation=" + designation + ", salary=" + salary
					+ ", address=" + address + ", joiningDate=" + joiningDate + "]";
		}

	}
