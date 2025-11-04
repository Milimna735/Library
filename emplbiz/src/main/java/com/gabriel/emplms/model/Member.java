package com.gabriel.emplms.model;
import lombok.Data;
import java.util.Date;

@Data
public class Member{
	int id;
	String firstName;
	String lastName;
	String email;
	String phoneNumber;
	String address;
	Date membershipDate;
	public String toString(){
		return firstName + " " + lastName;
	}
}
