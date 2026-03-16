package org.example;

import java.util.List;

public class LibraryController {

    private LibraryModel libraryModel;
    private NotificationService notificationService;

    public LibraryController(LibraryModel libraryModel, NotificationService notificationService) {
        this.libraryModel = libraryModel;
        this.notificationService = notificationService;
    }

    public boolean checkBookAvailability(String id) {
        return libraryModel.isBookAvailable(id);
    }

    public String getBookTitle(String id) {
        Book book = getBookById(id);
        if (book != null) {
            return book.getTitle();
        }
        return null;
    }

    private Book getBookById(String id) {
        List<Book> books = libraryModel.getAllBooks();
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    public boolean borrowBook(String id, String username) {
        if (!checkBookAvailability(id)) {
            return false;
        }

        boolean success = libraryModel.borrowBook(id);

        if (success) {
            String bookTitle = getBookTitle(id);
            notificationService.sendNotification(username, bookTitle);
        }

        return success;
    }

    public boolean returnBook(String id, String username) {
        boolean success = libraryModel.returnBook(id);

        if (success) {
            String bookTitle = getBookTitle(id);
            notificationService.sendNotification(username, bookTitle);
        }

        return success;
    }
}

