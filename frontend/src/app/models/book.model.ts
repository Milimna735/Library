export interface Book {
  id?: number;
  title: string;
  author: string;
  isbn: string;
  publisher: string;
  categoryId: number;
  categoryName?: string;
  statusId: number;
  statusName?: string;
  description?: string;
  language?: string;
  pageCount?: number;
  price?: number;
  publicationDate?: string;
  addedDate?: string;
  // optional URL for the book cover image
  imageUrl?: string;
}
