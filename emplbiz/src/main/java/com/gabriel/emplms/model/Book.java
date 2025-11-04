package com.gabriel.emplms.model;
import lombok.Data;
import java.util.Date;

@Data
public class Book{
	int id;
	String title;
	String author;
	String isbn;
	String publisher;
	int categoryId;
	String categoryName;
	int statusId;
	String statusName;
	String description;
	String language;
	int pageCount;
	double price;
	Date publicationDate;
	Date addedDate;
	public String toString(){
		return title + " by " + author;
	}
}
