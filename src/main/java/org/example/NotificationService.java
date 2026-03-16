package org.example;

public class NotificationService {

    public void sendNotification(String username, String bookTitle) {
        System.out.println("Mengirim notifikasi ke " + username + ": Buku '" + bookTitle + "' berhasil dipinjam");
    }
}

