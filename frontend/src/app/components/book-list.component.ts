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
  filteredBooks: Book[] = [];
  // UI state
  searchTerm: string = '';
  sortKey: keyof Book | '' = '';
  sortDir: 'asc' | 'desc' = 'asc';
  pageSize = 10;
  currentPage = 1;
  totalPages = 1;
  pages: number[] = [];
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
        this.books = books || [];
        this.applyFilters();
      },
      error: (error) => {
        console.error('Error loading books:', error);
      }
    });
  }

  // Apply search, sort and pagination
  applyFilters(): void {
    // Filter
    const term = this.searchTerm.trim().toLowerCase();
    this.filteredBooks = this.books.filter(b => {
      if (!term) return true;
      return (
        (b.title || '').toLowerCase().includes(term) ||
        (b.author || '').toLowerCase().includes(term) ||
        (b.isbn || '').toLowerCase().includes(term) ||
        (b.publisher || '').toLowerCase().includes(term)
      );
    });

    // Sort
    if (this.sortKey) {
      const key = this.sortKey;
      this.filteredBooks.sort((a, b) => {
        const av = (a[key] ?? '') as any;
        const bv = (b[key] ?? '') as any;
        if (av == null) return 1;
        if (bv == null) return -1;
        const s = String(av).localeCompare(String(bv), undefined, { numeric: true, sensitivity: 'base' });
        return this.sortDir === 'asc' ? s : -s;
      });
    }

    // Pagination
  this.totalPages = Math.max(1, Math.ceil(this.filteredBooks.length / this.pageSize));
  if (this.currentPage > this.totalPages) this.currentPage = this.totalPages;
  this.pages = Array.from({ length: this.totalPages }, (_, i) => i + 1);
  }

  get visibleBooks(): Book[] {
    const start = (this.currentPage - 1) * this.pageSize;
    return this.filteredBooks.slice(start, start + this.pageSize);
  }

  onSearchChange(): void {
    this.currentPage = 1;
    this.applyFilters();
  }

  sortBy(key: keyof Book) {
    if (this.sortKey === key) {
      this.sortDir = this.sortDir === 'asc' ? 'desc' : 'asc';
    } else {
      this.sortKey = key;
      this.sortDir = 'asc';
    }
    this.applyFilters();
  }

  prevPage() {
    if (this.currentPage > 1) {
      this.currentPage--;
    }
  }

  nextPage() {
    if (this.currentPage < this.totalPages) {
      this.currentPage++;
    }
  }

  goToPage(n: number) {
    if (n >= 1 && n <= this.totalPages) this.currentPage = n;
  }

  // Export helpers
  downloadXml(): void {
    this.bookService.getBooksXml().subscribe({
      next: (xml) => {
        const blob = new Blob([xml], { type: 'application/xml' });
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = 'books.xml';
        a.click();
        window.URL.revokeObjectURL(url);
      },
      error: (err) => console.error('Error downloading XML', err)
    });
  }

  exportCsv(): void {
    const rows = [
      ['ID','Title','Author','ISBN','Publisher','Category','Status','Price']
    ];
    for (const b of this.filteredBooks) {
      rows.push([
        String(b.id ?? ''),
        b.title ?? '',
        b.author ?? '',
        b.isbn ?? '',
        b.publisher ?? '',
        b.categoryName ?? '',
        b.statusName ?? '',
        String(b.price ?? '')
      ]);
    }
    const csv = rows.map(r => r.map(c => '"' + String(c).replace(/"/g,'""') + '"').join(',')).join('\n');
    const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'books.csv';
    a.click();
    window.URL.revokeObjectURL(url);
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
