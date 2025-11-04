import { Component, OnInit } from '@angular/core';
import { BookService } from '../services/book.service';
import { Book } from '../models/book.model';

@Component({
  selector: 'app-book-list',
  templateUrl: './book-list.component.html',
  styleUrls: ['./book-list.component.css']
})
export class BookListComponent implements OnInit {
  books: Book[] = [];
  selectedBook: Book | null = null;
  isEditing = false;
  newBook: Book = {
    title: '',
    author: '',
    isbn: '',
    publisher: '',
    categoryId: 1,
    statusId: 1,
    description: '',
    language: 'English',
    pageCount: 0,
    price: 0
  };

  constructor(private bookService: BookService) { }

  ngOnInit(): void {
    this.loadBooks();
  }

  loadBooks(): void {
    this.bookService.getBooks().subscribe({
      next: (books) => {
        this.books = books;
      },
      error: (error) => {
        console.error('Error loading books:', error);
      }
    });
  }

  selectBook(book: Book): void {
    this.selectedBook = book;
    this.isEditing = true;
  }

  createBook(): void {
    this.bookService.createBook(this.newBook).subscribe({
      next: (book) => {
        this.books.push(book);
        this.resetForm();
      },
      error: (error) => {
        console.error('Error creating book:', error);
      }
    });
  }

  updateBook(): void {
    if (this.selectedBook) {
      this.bookService.updateBook(this.selectedBook).subscribe({
        next: (book) => {
          const index = this.books.findIndex(b => b.id === book.id);
          if (index !== -1) {
            this.books[index] = book;
          }
          this.resetForm();
        },
        error: (error) => {
          console.error('Error updating book:', error);
        }
      });
    }
  }

  deleteBook(id: number): void {
    if (confirm('Are you sure you want to delete this book?')) {
      this.bookService.deleteBook(id).subscribe({
        next: () => {
          this.books = this.books.filter(b => b.id !== id);
        },
        error: (error) => {
          console.error('Error deleting book:', error);
        }
      });
    }
  }

  resetForm(): void {
    this.selectedBook = null;
    this.isEditing = false;
    this.newBook = {
      title: '',
      author: '',
      isbn: '',
      publisher: '',
      categoryId: 1,
      statusId: 1,
      description: '',
      language: 'English',
      pageCount: 0,
      price: 0
    };
  }
}


