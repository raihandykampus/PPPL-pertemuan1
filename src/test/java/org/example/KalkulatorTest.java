package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void tambah() {
        Kalkulator calc = new Kalkulator(2,9);
        int actual = calc.tambah();
        int expect =11;
        assertEquals(expect,actual);
    }

    @Test
    void kurang() {
        Kalkulator calc = new Kalkulator(1,2);
        assertNotNull(calc.kurang());
    }

    @Test
    void bagi() {
        Kalkulator calc = new Kalkulator(4,2);
        int hasil1 = calc.bagi();
        int hasil2 = hasil1;
        assertSame(hasil1,hasil2);
    }

    @Test
    void kali() {
        Kalkulator calc = new Kalkulator(8,2);
        int hasil = calc.kali();
        int expect = 16;
        assertAll(
                () -> assertEquals(8,calc.a),
                () -> assertEquals(2,calc.b),
                () -> assertEquals(expect, hasil)

        );
    }

    @ParameterizedTest(name = "Eksekusi ke- {index}, nilai: {arguments}")
    @ValueSource(ints = {2,4,6})
    void cekEven(int param) {
        Kalkulator calc = new Kalkulator(param,0);
        assertTrue(calc.cekEven(param));
    }


    @ParameterizedTest
    @CsvSource({"2,4,6", "1, 2, 3", "100, 500, 600"})
    void tambahParameterized(int a, int b, int expect) {
        Kalkulator calc = new Kalkulator(a,b);
        int actual = calc.tambah();
        assertEquals(expect, actual);
    }

    private static Stream<Arguments> provideParameters() {
        return Stream.of(
                Arguments.of("2", "4", "6"),
                Arguments.of("1", "2", "3"),
                Arguments.of("100", "500", "600")
        );
    }

    @ParameterizedTest
    @MethodSource("provideParameters")
    void tambahparam(int a, int b, int expect) {
        Kalkulator calc = new Kalkulator(a,b);
        int actual = calc.tambah();
        assertEquals(expect, actual);
    }
}