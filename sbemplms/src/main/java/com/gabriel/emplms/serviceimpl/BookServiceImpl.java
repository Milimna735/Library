package com.gabriel.emplms.serviceimpl;

import com.gabriel.emplms.model.Book;
import com.gabriel.emplms.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private List<Book> books = new ArrayList<>();
    private int nextId = 1;
    
    // Initialize pre-loaded books on service startup
    public BookServiceImpl() {
        initializePreLoadedBooks();
    }
    
    private void initializePreLoadedBooks() {
        // Best Sellers
        createPreLoadedBook(1001, "The Seven Husbands of Evelyn Hugo", "Taylor Jenkins Reid", 
            "9781501139239", "Atria Books", "Fiction", "Available", 
            "A captivating tale of a reclusive Hollywood icon who finally decides to tell her story.", 
            "English", 400, 16.99);
            
        createPreLoadedBook(1002, "Atomic Habits", "James Clear", 
            "9780735211292", "Avery", "Self-Help", "Available", 
            "An easy and proven way to build good habits and break bad ones.", 
            "English", 320, 18.99);
            
        createPreLoadedBook(1003, "The Midnight Library", "Matt Haig", 
            "9780525559474", "Viking", "Fiction", "Available", 
            "A dazzling novel about all the choices that go into a life well lived.", 
            "English", 304, 17.99);
            
        createPreLoadedBook(1004, "Educated", "Tara Westover", 
            "9780399590504", "Random House", "Biography", "Available", 
            "A memoir about a woman who grows up in a survivalist Mormon family.", 
            "English", 352, 19.99);
            
        createPreLoadedBook(1005, "The Psychology of Money", "Morgan Housel", 
            "9780857197689", "Harriman House", "Business", "Available", 
            "Timeless lessons on wealth, greed, and happiness.", 
            "English", 256, 15.99);
            
        createPreLoadedBook(1006, "Project Hail Mary", "Andy Weir", 
            "9780593135204", "Ballantine Books", "Science Fiction", "Available", 
            "A lone astronaut must save the earth from disaster in this incredible new science-based thriller.", 
            "English", 496, 20.99);
        
        // New Releases
        createPreLoadedBook(2001, "Tomorrow, and Tomorrow, and Tomorrow", "Gabrielle Zevin", 
            "9780593321201", "Knopf", "Fiction", "Available", 
            "A dazzling and intricately imagined novel that examines the multifarious nature of identity.", 
            "English", 416, 18.99);
            
        createPreLoadedBook(2002, "The Thursday Murder Club", "Richard Osman", 
            "9781984880987", "Pamela Dorman Books", "Mystery", "Available", 
            "Four septuagenarians meet weekly to solve cold cases in this charming mystery.", 
            "English", 384, 16.99);
            
        createPreLoadedBook(2003, "Klara and the Sun", "Kazuo Ishiguro", 
            "9780593318171", "Knopf", "Science Fiction", "Available", 
            "A Nobel Prize winner's exploration of what it means to love.", 
            "English", 320, 17.99);
            
        createPreLoadedBook(2004, "The Four Winds", "Kristin Hannah", 
            "9781250178602", "St. Martin's Press", "Historical Fiction", "Available", 
            "An epic novel of love, heroism, and hope set during the Great Depression.", 
            "English", 464, 19.99);
            
        createPreLoadedBook(2005, "The Sanatorium", "Sarah Pearse", 
            "9780593296677", "Pamela Dorman Books", "Thriller", "Available", 
            "A chilling debut thriller set in a remote hotel in the Swiss Alps.", 
            "English", 352, 16.99);
            
        createPreLoadedBook(2006, "The Push", "Ashley Audrain", 
            "9780593083825", "Pamela Dorman Books", "Psychological Thriller", "Available", 
            "A tense, page-turning psychological drama about the making and breaking of a family.", 
            "English", 320, 17.99);
    }
    
    private void createPreLoadedBook(int id, String title, String author, String isbn, 
        String publisher, String category, String status, String description, 
        String language, int pageCount, double price) {
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setPublisher(publisher);
        book.setCategoryName(category);
        book.setStatusName(status);
        book.setDescription(description);
        book.setLanguage(language);
        book.setPageCount(pageCount);
        book.setPrice(price);
        books.add(book);
        if (id >= nextId) {
            nextId = id + 1;
        }
    }

    @Override
    public Book[] getAll() throws Exception {
        return books.toArray(new Book[0]);
    }

    @Override
    public Book get(Integer id) throws Exception {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Book create(Book book) throws Exception {
        book.setId(nextId++);
        books.add(book);
        return book;
    }

    @Override
    public Book update(Book book) throws Exception {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == book.getId()) {
                books.set(i, book);
                return book;
            }
        }
        throw new Exception("Book not found with id: " + book.getId());
    }

    @Override
    public void delete(Integer id) throws Exception {
        books.removeIf(book -> book.getId() == id);
    }

    @Override
    public Book[] searchByTitle(String title) throws Exception {
        return books.stream()
                .filter(book -> book.getTitle() != null && book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toArray(Book[]::new);
    }

    @Override
    public Book[] searchByAuthor(String author) throws Exception {
        return books.stream()
                .filter(book -> book.getAuthor() != null && book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .toArray(Book[]::new);
    }

    @Override
    public Book[] searchByCategory(String category) throws Exception {
        return books.stream()
                .filter(book -> book.getCategoryName() != null && book.getCategoryName().toLowerCase().contains(category.toLowerCase()))
                .toArray(Book[]::new);
    }
}

