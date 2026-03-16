package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class WalletTest {

    private static Wallet wallet;
    private static Owner testOwner;

    @BeforeAll
    static void initClass() {
        testOwner = new Owner("WH01", "Wahyu", "wahyu@gmail.com");
        wallet = new Wallet(testOwner);
    }

    @BeforeEach
    void initMethod() {
        wallet.setCash(0);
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
        assertNotNull(wallet.getOwner());
        assertEquals("Wahyu", wallet.getOwner().getName());
        assertEquals("WH01", wallet.getOwner().getId());
        assertEquals(0, wallet.getCash());
        assertTrue(wallet.getCards().isEmpty());
    }

    @Test
    @Order(2)
    void testDeposit() {
        wallet.deposit(50000);
        assertEquals(50000, wallet.getCash());

        wallet.deposit(100000);
        assertEquals(150000, wallet.getCash());
        assertEquals(150000, wallet.getTotalCash());

        wallet.showCash();
    }

    @Test
    @Order(3)
    void testWithdrawSuccess() throws InsufficientFundsException {
        wallet.deposit(50000);
        wallet.deposit(10000);

        assertEquals(60000, wallet.getCash());

        boolean result = wallet.withdraw(50000);
        assertTrue(result);
        assertEquals(10000, wallet.getCash());

        wallet.showCash();
    }

    @Test
    @Order(4)
    void testWithdrawFail_InsufficientFunds() {
        wallet.deposit(50000);

        Exception exception = assertThrows(InsufficientFundsException.class, () -> {
            wallet.withdraw(70000);
        });

        String expectedMessage = "Saldo tidak mencukupi";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));

        assertEquals(50000, wallet.getCash());
    }

    @Test
    @Order(5)
    void testWithdrawFail_InvalidAmount() {
        wallet.deposit(50000);

        assertThrows(IllegalArgumentException.class, () -> {
            wallet.withdraw(0);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            wallet.withdraw(-10000);
        });

        assertEquals(50000, wallet.getCash());
    }

    @Test
    @Order(6)
    void testWithdrawFail_DompetKosong() {
        wallet.setCash(0);

        Exception exception = assertThrows(InsufficientFundsException.class, () -> {
            wallet.withdraw(50000);
        });

        assertEquals(0, wallet.getCash());
        assertEquals(0, wallet.getTotalCash());
    }

    @Test
    @Order(7)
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
    @Order(8)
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

    // tugas parameterized test
    // 1
    @ParameterizedTest
    @ValueSource(ints = {10000, 20000, 50000, 100000, 5000})
    @Order(9)
    void testValidNominal(int nominal) {
        wallet.deposit(nominal);
        assertEquals(nominal, wallet.getCash());
        wallet.setCash(0);
    }

    @ParameterizedTest
    @ValueSource(ints = {-10000, -5000, -1, 0})
    @Order(10)
    void testInvalidNominal(int nominal) {
        assertThrows(IllegalArgumentException.class, () -> {
            wallet.deposit(nominal);
        });
        assertEquals(0, wallet.getCash());
    }

    // 2
    @ParameterizedTest
    @CsvFileSource(resources = "/valid_withdraw_data.csv", numLinesToSkip = 1)
    @Order(11)
    void testWithdrawValid(int deposit, int withdraw, int expectedTotal) throws InsufficientFundsException {
        wallet.setCash(0);
        wallet.deposit(deposit);

        if (withdraw > 0) {
            wallet.withdraw(withdraw);
        }

        assertEquals(expectedTotal, wallet.getCash());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/invalid_withdraw_data.csv", numLinesToSkip = 1)
    @Order(12)
    void testWithdrawInvalid(int initialDeposit, int withdraw, String exceptionType) {
        wallet.setCash(0);
        wallet.deposit(initialDeposit);

        Exception exception = assertThrows(Exception.class, () -> {
            wallet.withdraw(withdraw);
        });

        assertEquals(exceptionType, exception.getClass().getSimpleName());

        if (exceptionType.equals("InsufficientFundsException") ||
                exceptionType.equals("IllegalArgumentException")) {
            assertEquals(initialDeposit, wallet.getCash());
        }
    }

    // 3
    static Stream<Arguments> ownerParameters() {
        return Stream.of(
                Arguments.of("WH01", "wahyu Kamaruddin", "wahyudin@gmail.com"),
                Arguments.of("SCP835", "Sucipto wahidin", "sucicip@gmail.com"),
                Arguments.of("AMD03", "Ahmad Hidayad", "ahmad@gmail.com")
        );
    }

    @ParameterizedTest
    @MethodSource("ownerParameters")
    @Order(13)
    void testSetOwnerWithMethodSource(String id, String name, String email) {
        Owner owner = new Owner(id, name, email);
        Wallet testWallet = new Wallet();

        testWallet.setOwner(owner);

        assertNotNull(testWallet.getOwner());
        assertEquals(id, testWallet.getOwner().getId());
        assertEquals(name, testWallet.getOwner().getName());
        assertEquals(email, testWallet.getOwner().getEmail());
    }

    @ParameterizedTest
    @MethodSource("ownerParameters")
    @Order(14)
    void testConstructorWithOwner(String id, String name, String email) {
        Owner owner = new Owner(id, name, email);
        Wallet testWallet = new Wallet(owner);

        assertNotNull(testWallet.getOwner());
        assertEquals(id, testWallet.getOwner().getId());
        assertEquals(name, testWallet.getOwner().getName());
        assertEquals(email, testWallet.getOwner().getEmail());
    }
}