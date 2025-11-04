package com.gabriel.emplms.controller;
import com.gabriel.emplms.model.Book;
import com.gabriel.emplms.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class BookController {
	Logger logger = LoggerFactory.getLogger( BookController.class);
	@Autowired
	private BookService bookService;

	@GetMapping("/api/book")
	public ResponseEntity<?> listBook()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Book[] book = bookService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(book);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping(value = "/api/book/xml", produces = "application/xml")
	public ResponseEntity<String> listBookXml()
{
		HttpHeaders headers = new HttpHeaders();
		headers.add(HttpHeaders.CONTENT_TYPE, "application/xml; charset=UTF-8");
		StringBuilder xml = new StringBuilder();
		try {
			Book[] books = bookService.getAll();
			xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
			xml.append("<?xml-stylesheet type=\"text/xsl\" href=\"/books.xsl\"?>\n");
			xml.append("<Books>\n");
			for (Book b : books) {
				xml.append("  <item>\n");
				xml.append("    <id>" + b.getId() + "</id>\n");
				xml.append("    <title>" + (b.getTitle() == null ? "" : b.getTitle()) + "</title>\n");
				xml.append("    <author>" + (b.getAuthor() == null ? "" : b.getAuthor()) + "</author>\n");
				xml.append("    <isbn>" + (b.getIsbn() == null ? "" : b.getIsbn()) + "</isbn>\n");
				xml.append("    <publisher>" + (b.getPublisher() == null ? "" : b.getPublisher()) + "</publisher>\n");
				xml.append("    <categoryId>" + b.getCategoryId() + "</categoryId>\n");
				xml.append("    <categoryName>" + (b.getCategoryName() == null ? "" : b.getCategoryName()) + "</categoryName>\n");
				xml.append("    <statusId>" + b.getStatusId() + "</statusId>\n");
				xml.append("    <statusName>" + (b.getStatusName() == null ? "" : b.getStatusName()) + "</statusName>\n");
				xml.append("    <description>" + (b.getDescription() == null ? "" : b.getDescription()) + "</description>\n");
				xml.append("    <language>" + (b.getLanguage() == null ? "" : b.getLanguage()) + "</language>\n");
				xml.append("    <pageCount>" + b.getPageCount() + "</pageCount>\n");
				xml.append("    <price>" + b.getPrice() + "</price>\n");
				xml.append("    <publicationDate/>");
				xml.append("\n    <addedDate/>");
				xml.append("\n  </item>\n");
			}
			xml.append("</Books>\n");
			return ResponseEntity.ok().headers(headers).body(xml.toString());
		}
		catch (Exception ex)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).headers(headers).body(ex.getMessage());
		}
	}
	@PutMapping("api/book")
	public ResponseEntity<?> add(@RequestBody Book book){
		logger.info("Input >> " + book.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Book newBook = bookService.create(book);
			logger.info("created book >> " + newBook.toString() );
			response = ResponseEntity.ok(newBook);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve book with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/book")
	public ResponseEntity<?> update(@RequestBody Book book){
		logger.info("Update Input >> book.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Book newBook = bookService.update(book);
			response = ResponseEntity.ok(book);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve book with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/book/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input book id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Book book = bookService.get(id);
			response = ResponseEntity.ok(book);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/book/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			bookService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
