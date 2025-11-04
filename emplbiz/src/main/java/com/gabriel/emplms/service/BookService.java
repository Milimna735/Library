package com.gabriel.emplms.service;
import com.gabriel.emplms.model.Book;
public interface BookService {
	Book[] getAll() throws Exception;
	Book get(Integer id) throws Exception;
	Book create(Book book) throws Exception;
	Book update(Book book) throws Exception;
	void delete(Integer id) throws Exception;
	Book[] searchByTitle(String title) throws Exception;
	Book[] searchByAuthor(String author) throws Exception;
	Book[] searchByCategory(String category) throws Exception;
}
