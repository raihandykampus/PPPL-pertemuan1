package org.example;

import org.junit.jupiter.api.Test;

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
}