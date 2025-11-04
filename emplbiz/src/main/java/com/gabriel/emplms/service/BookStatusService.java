package com.gabriel.emplms.service;
import com.gabriel.emplms.model.BookStatus;
public interface BookStatusService {
	BookStatus[] getAll() throws Exception;
	BookStatus get(Integer id) throws Exception;
	BookStatus create(BookStatus bookStatus) throws Exception;
	BookStatus update(BookStatus bookStatus) throws Exception;
	void delete(Integer id) throws Exception;
}
