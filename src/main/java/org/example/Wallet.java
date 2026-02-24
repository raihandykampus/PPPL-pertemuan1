package org.example;

import java.util.ArrayList;
import java.util.List;

public class Wallet {
    private String name;
    private List<Integer> cash;
    private List<String[]> cards;

    public Wallet(String name) {
        this.name = name;
        this.cash = new ArrayList<>();
        this.cards = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getCash() {
        return cash;
    }

    public void setCash(List<Integer> cash) {
        this.cash = cash;
    }

    public List<String[]> getCards() {
        return cards;
    }

    public void setCards(List<String[]> cards) {
        this.cards = cards;
    }

    // method duit-duit

    public boolean withdraw(int jumlah){
        showCash();
        for (int i=0; i < cash.size(); i++){
            if (cash.get(i) == jumlah){
                cash.remove(i);
                System.out.println("selembar uang senilai "+ jumlah +" diambil dari dompet");

                return true;
            }
        }
        System.out.println("tidak ada selembar uang "+ jumlah +", ambil nilai lain");
        return false;
    }

    public void deposit(int jumlah){
        cash.add(jumlah);
        System.out.println("selembar uang senilai "+ jumlah +" dimasukkan ke dompet");
    }

    public int getTotalCash(){
        int total=0;
        for (int uang : cash){
            total += uang;
        }
        return total;
    }

    public void showCash(){
        if (cash.isEmpty()){
            System.out.println("Tidak ada cash");
        }
        else {
            System.out.println("Isi dompet: "+ cash);
            System.out.println("Total: Rp"+ getTotalCash());
        }
    }


    // method kartu-kartu
    public void addCard(String bank, int accountnumbernumber){
        String[] newCard = {bank, String.valueOf(accountnumbernumber)};
        cards.add(newCard);
        System.out.println("Kartu " + bank + " ditambahkan");
    }

    public boolean removeCard(int index){
        showCards();
        if (index >= 0 && index < cards.size()) {
            cards.remove(index);
            System.out.println("Kartu dihapus");
            return true;
        }
        return false;

    }

    public void showCards() {
        if (cards.isEmpty()){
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
