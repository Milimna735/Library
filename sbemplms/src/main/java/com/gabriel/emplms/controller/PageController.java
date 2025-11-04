package com.gabriel.emplms.controller;

import com.gabriel.emplms.model.Book;
import com.gabriel.emplms.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {

	@Autowired
	private BookService bookService;

	@GetMapping("/")
	public String home(Model model) throws Exception {
		Book[] all = bookService.getAll();
		int total = all.length;
		int available = 0;
		for (Book b : all) {
			if (b.getStatusName() != null && b.getStatusName().equalsIgnoreCase("Available")) {
				available++;
			}
		}
		model.addAttribute("totalBooks", total);
		model.addAttribute("availableBooks", available);
		
		// Get featured books from the actual book list
		model.addAttribute("bestSellers", getBestSellers(all));
		model.addAttribute("newReleases", getNewReleases(all));
		
		return "dashboard/index";
	}
	
	// Get Best Sellers from the actual book list (IDs 1001-1006)
	private Book[] getBestSellers(Book[] allBooks) {
		java.util.List<Book> bestSellers = new java.util.ArrayList<>();
		for (Book book : allBooks) {
			if (book.getId() >= 1001 && book.getId() <= 1006) {
				bestSellers.add(book);
			}
		}
		return bestSellers.toArray(new Book[0]);
	}
	
	// Get New Releases from the actual book list (IDs 2001-2006)
	private Book[] getNewReleases(Book[] allBooks) {
		java.util.List<Book> newReleases = new java.util.ArrayList<>();
		for (Book book : allBooks) {
			if (book.getId() >= 2001 && book.getId() <= 2006) {
				newReleases.add(book);
			}
		}
		return newReleases.toArray(new Book[0]);
	}

	@GetMapping("/books")
	public String list() {
		return "books/list";
	}

	@GetMapping("/books/new")
	public String newForm(Model model) {
		model.addAttribute("book", new Book());
		return "books/form";
	}

	@PostMapping("/books")
	public String create(@ModelAttribute Book book) throws Exception {
		bookService.create(book);
		return "redirect:/books";
	}

	@PostMapping("/books/{id}/toggle-availability")
	public String toggleAvailability(@PathVariable Integer id) throws Exception {
		Book book = bookService.get(id);
		if (book != null) {
			String current = book.getStatusName() == null ? "" : book.getStatusName();
			boolean willBeAvailable = !"Available".equalsIgnoreCase(current);
			book.setStatusName(willBeAvailable ? "Available" : "Not Available");
			bookService.update(book);
		}
		return "redirect:/books";
	}
}


