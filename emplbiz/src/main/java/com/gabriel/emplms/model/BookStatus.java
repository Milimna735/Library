package com.gabriel.emplms.model;
import lombok.Data;
import java.util.Date;

@Data
public class BookStatus{
	int id;
	String name;
	public String toString(){
		return name;
	}
}
