package org.example;


import org.junit.jupiter.api.*;


import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class WalletTest {


    private static Wallet wallet;


    @BeforeAll
    static void initClass() {
        wallet = new Wallet("Wahyu");
    }


    @BeforeEach
    void initMethod() {
        wallet.setCash(new ArrayList<>());
        wallet.setCards(new ArrayList<>());
    }


    @AfterEach
    void cleanMethod() {
    }


    @AfterAll
    static void cleanClass() {
        wallet = null;
    }


    @Test
    @Order(1)
    void testConstructor() {
        assertNotNull(wallet);
        assertEquals("Wahyu", wallet.getName());
        assertTrue(wallet.getCash().isEmpty());
        assertTrue(wallet.getCards().isEmpty());
    }


    @Test
    @Order(2)
    void testDeposit() {
        wallet.deposit(50000);
        wallet.deposit(100000);


        List<Integer> cash = wallet.getCash();


        assertEquals(2, cash.size());
        assertEquals(50000, cash.get(0));
        assertEquals(100000, cash.get(1));
        assertEquals(150000, wallet.getTotalCash());
        wallet.showCash();
    }


    @Test
    @Order(3)
    void testWithdrawSuccess() {
        wallet.deposit(50000);
        wallet.deposit(10000);


        boolean result = wallet.withdraw(50000);


        assertTrue(result);


        List<Integer> cash = wallet.getCash();
        assertEquals(1, cash.size());
        assertEquals(10000, cash.get(0));
        wallet.showCash();
    }


    @Test
    @Order(4)
    void testWithdrawFail_PecahanTidakAda() {
        wallet.deposit(50000);
        wallet.deposit(10000);


        boolean result = wallet.withdraw(20000);


        assertFalse(result);


        List<Integer> cash = wallet.getCash();
        assertEquals(2, cash.size());
    }


    @Test
    @Order(5)
    void testWithdrawFail_DompetKosong() {
        boolean result = wallet.withdraw(50000);


        assertFalse(result);
        assertTrue(wallet.getCash().isEmpty());
        assertEquals(0, wallet.getTotalCash());
    }


    @Test
    @Order(6)
    void testAddCard() {
        wallet.addCard("BCA", 123456);
        wallet.addCard("Mandiri", 789012);


        List<String[]> cards = wallet.getCards();


        assertEquals(2, cards.size());


        String[] card1 = cards.get(0);
        assertEquals("BCA", card1[0]);
        assertEquals("123456", card1[1]);


        String[] card2 = cards.get(1);
        assertEquals("Mandiri", card2[0]);
        assertEquals("789012", card2[1]);
        wallet.showCards();
    }


    @Test
    @Order(7)
    void testRemoveCardSuccess() {
        wallet.addCard("BCA", 111);
        wallet.addCard("BNI", 222);
        wallet.addCard("BRI", 333);


        boolean result = wallet.removeCard(1);


        assertTrue(result);


        List<String[]> cards = wallet.getCards();
        assertEquals(2, cards.size());


        assertArrayEquals(new String[]{"BCA", "111"}, cards.get(0));
        assertArrayEquals(new String[]{"BRI", "333"}, cards.get(1));
        wallet.showCards();
    }
}
