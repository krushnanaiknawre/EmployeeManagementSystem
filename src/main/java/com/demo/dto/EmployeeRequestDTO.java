package com.demo.dto;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;
public class EmployeeRequestDTO {
	
	private int id;

	@NotBlank(message = "Name is required")
	private String name;

	@Email(message = "Enter valid email")
	@NotBlank(message = "Email is required")
	private String email;

	@Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits")
	private String mobile;

	@NotBlank(message = "Department is required")
	private String department;

	@NotBlank(message = "Designation is required")
	private String designation;

	@Positive(message = "Salary must be greater than 0")
	private double salary;

	@NotBlank(message = "Address is required")
	private String address;

	@NotBlank(message = "Joining Date is required")
	private String joiningDate;

    public EmployeeRequestDTO() {
        super();
    }

    public EmployeeRequestDTO(int id, String name, String email, String mobile,
            String department, String designation, double salary,
            String address, String joiningDate) {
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
        return "EmployeeRequestDTO [id=" + id + ", name=" + name + ", email=" + email
                + ", mobile=" + mobile + ", department=" + department
                + ", designation=" + designation + ", salary=" + salary
                + ", address=" + address + ", joiningDate=" + joiningDate + "]";
    }
}