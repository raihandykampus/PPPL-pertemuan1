package org.example;

import java.util.ArrayList;
import java.util.List;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public class Wallet {
    private Owner owner;
    private int cash;
    private List<String[]> cards;

    public Wallet() {
        this.owner = null;
        this.cash = 0;
        this.cards = new ArrayList<>();
    }

    public Wallet(Owner owner) {
        this.owner = owner;
        this.cash = 0;
        this.cards = new ArrayList<>();
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public int getCash() {
        return cash;
    }

    public void setCash(int cash) {
        this.cash = cash;
    }

    public String getOwnerName() {
        return (owner != null) ? owner.getName() : "No Owner";
    }

    public List<String[]> getCards() {
        return cards;
    }

    public void setCards(List<String[]> cards) {
        this.cards = cards;
    }

    public boolean withdraw(int jumlah) throws InsufficientFundsException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah penarikan harus positif");
        }

        if (cash < jumlah) {
            throw new InsufficientFundsException("Saldo tidak mencukupi. Saldo: " + cash + ", Tarik: " + jumlah);
        }

        cash -= jumlah;
        System.out.println("Uang senilai Rp" + jumlah + " diambil dari dompet. Sisa saldo: Rp" + cash);
        return true;
    }

    public void deposit(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah deposit harus positif");
        }
        cash += jumlah;
        System.out.println("Uang senilai Rp" + jumlah + " dimasukkan ke dompet. Saldo sekarang: Rp" + cash);
    }

    public int getTotalCash() {
        return cash;
    }

    public void showCash() {
        if (cash == 0) {
            System.out.println("Tidak ada cash");
        }
        else {
            System.out.println("Total cash di dompet: Rp" + cash);
        }
    }

    public void addCard(String bank, int accountnumbernumber) {
        String[] newCard = {bank, String.valueOf(accountnumbernumber)};
        cards.add(newCard);
        System.out.println("Kartu " + bank + " ditambahkan");
    }

    public boolean removeCard(int index) {
        showCards();
        if (index >= 0 && index < cards.size()) {
            cards.remove(index);
            System.out.println("Kartu dihapus");
            return true;
        }
        return false;
    }

    public void showCards() {
        if (cards.isEmpty()) {
            System.out.println("Tidak ada kartu");
        }
        else {
            for (int i = 0; i < cards.size(); i++) {
                String[] card = cards.get(i);
                System.out.println(i + ". " + card[0] + " - " + card[1]);
            }
        }
    }
}