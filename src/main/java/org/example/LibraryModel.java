package org.example;

import java.util.ArrayList;
import java.util.List;

public class LibraryModel {

    private List<Book> books;

    public LibraryModel() {
        this.books = new ArrayList<>();
        books.add(new Book("B001", "Pemrograman Java", "Budi"));
        books.add(new Book("B002", "Pemrograman Python", "Ani"));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    public boolean isBookAvailable(String id) {
        Book book = getBookById(id);
        if (book != null) {
            return !book.isBorrowed();
        }
        return false;
    }

    public boolean borrowBook(String id) {
        Book book = getBookById(id);
        if (book != null && !book.isBorrowed()) {
            book.setBorrowed(true);
            return true;
        }
        return false;
    }

    public boolean returnBook(String id) {
        Book book = getBookById(id);
        if (book != null && book.isBorrowed()) {
            book.setBorrowed(false);
            return true;
        }
        return false;
    }
}


