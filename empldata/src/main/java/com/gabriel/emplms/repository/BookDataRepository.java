package com.gabriel.emplms.repository;
import com.gabriel.emplms.entity.BookData;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface BookDataRepository extends CrudRepository<BookData,Integer> {
    List<BookData> findByCategoryName(String categoryName);
    List<BookData> findByAuthor(String author);
    List<BookData> findByTitle(String title);
}