package com.codegnan.IOStream;

import java.io.Serializable;

public class Emp2 implements Serializable{
	transient int empId;
	String empName;
	transient double empSalary;
	String empLocation;
	transient String department;
	public Emp2(int empId, String empName, double empSalary, String empLocation, String department) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
		this.empLocation = empLocation;
		this.department = department;
	}
	
	@Override
	public String toString() {
		return "Employee [empName=" + empName + ", empLocation=" + empLocation + "]";
	}
	
	public void displayEmpDetails() {
		System.out.println("Employee Id: "+empId);
		System.out.println("Employee Name: "+empName);
		System.out.println("Employee Salary: "+ empSalary);
		System.out.println("Employee Address: "+empLocation);
		System.out.println("Employee Department: " + department);
		
	}
	
}
	
	