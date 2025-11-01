package model;

import java.util.Date;

public class Employee extends User {
	private int employeeID;
	private String role;
	
	public Employee() {}
	
	public Employee(String username, String password, String name, Date dob, String address, int employeeID, String role) {
		super(username, password, name, dob, address);
		this.employeeID = employeeID;
		this.role = role;
	}
	
	public int getEmployeeID() {
		return employeeID;
	}
	
	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}
	
	public String getRole() {
		return role;
	}
	
	public void setRole(String role) {
		this.role = role;
	}
}