package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LibraryControllerTest {

    @Mock
    private LibraryModel libraryModel;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private LibraryController libraryController;

    private Book book1;
    private List<Book> mockBooks;

    @BeforeEach
    void setUp() {
        book1 = new Book("B001", "Pemrograman Java", "Budi");
        mockBooks = Arrays.asList(book1, new Book("B002", "Pemrograman Python", "Ani"));
    }

    // NO 1. Test Cek Ketersediaan Buku
    @Test
    void testCheckBookAvailability_WhenAvailable_ShouldReturnTrue() {
        when(libraryModel.isBookAvailable("B001")).thenReturn(true);

        assertTrue(libraryController.checkBookAvailability("B001"));
        verify(libraryModel).isBookAvailable("B001");
    }

    @Test
    void testCheckBookAvailability_WhenNotAvailable_ShouldReturnFalse() {
        when(libraryModel.isBookAvailable("B001")).thenReturn(false);

        assertFalse(libraryController.checkBookAvailability("B001"));
        verify(libraryModel).isBookAvailable("B001");
    }

    // NO 2. Test Meminjam Buku
    // Apabila tidak sedang dipinjam maka fungsi peminjaman buku akan dipanggil.
    @Test
    void testBorrowBook_WhenBookAvailable_ShouldBorrowAndSendNotification() {
        String bookId = "B001";
        String username = "wahyu";

        when(libraryModel.isBookAvailable(bookId)).thenReturn(true);
        when(libraryModel.borrowBook(bookId)).thenReturn(true);
        when(libraryModel.getAllBooks()).thenReturn(mockBooks);

        boolean result = libraryController.borrowBook(bookId, username);

        assertTrue(result);

        verify(libraryModel).isBookAvailable(bookId);
        verify(libraryModel).borrowBook(bookId);
        verify(libraryModel).getAllBooks();
        verify(notificationService).sendNotification(username, book1.getTitle());

        verify(libraryModel, times(1)).isBookAvailable(bookId);
        verify(libraryModel, times(1)).borrowBook(bookId);
        verify(libraryModel, times(1)).getAllBooks();
        verify(notificationService, times(1)).sendNotification(username, book1.getTitle());
    }

    // Apabila buku sedang dipinjam, lakukan verifikasi bahwa fungsi peminjaman buku tidak dipanggil.
    @Test
    void testBorrowBook_WhenBookNotAvailable_ShouldNotBorrowAndNotSendNotification() {
        String bookId = "B001";
        String username = "wahyu";

        when(libraryModel.isBookAvailable(bookId)).thenReturn(false);

        boolean result = libraryController.borrowBook(bookId, username);

        assertFalse(result);

        verify(libraryModel).isBookAvailable(bookId);
        verify(libraryModel, never()).borrowBook(anyString());
        verify(libraryModel, never()).getAllBooks();
        verify(notificationService, never()).sendNotification(anyString(), anyString());
    }


    // NO 3. Test Urutan Proses dengan InOrder
    @Test
    void testBorrowBook_VerifyCompleteProcessOrder() {
        String bookId = "B001";
        String username = "wahyu";

        when(libraryModel.isBookAvailable(bookId)).thenReturn(true);
        when(libraryModel.borrowBook(bookId)).thenReturn(true);
        when(libraryModel.getAllBooks()).thenReturn(mockBooks);

        libraryController.borrowBook(bookId, username);

        InOrder inOrder = inOrder(libraryModel, notificationService);

        inOrder.verify(libraryModel).isBookAvailable(bookId);
        inOrder.verify(libraryModel).borrowBook(bookId);
        inOrder.verify(libraryModel).getAllBooks();
        inOrder.verify(notificationService).sendNotification(username, book1.getTitle());
    }
}