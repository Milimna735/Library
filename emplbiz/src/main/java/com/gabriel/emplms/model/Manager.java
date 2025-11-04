package com.gabriel.emplms.model;
import lombok.Data;

@Data
public class Manager{
	int id;
	String name;
	String description;
	public String toString(){
		return name;
	}
}

 