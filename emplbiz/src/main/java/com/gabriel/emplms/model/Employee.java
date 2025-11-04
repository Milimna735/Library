package com.gabriel.emplms.model;
import lombok.Data;
import java.util.Date;

@Data
public class Employee{
	int id;
	String description;
	String firstName;
	String lastName;
	String gender;
	int departmentId;
	String departmentName;
	int managerId;
	String managerName;
	int statusId;
	String statusName;
	String jobTitle;
	String address;
	String phoneNumber;
	String email;
	double salary;
	Date hireDate;
	Date dateOfBirth;
	public String toString(){
		return firstName + " " + lastName;
	}
}

 