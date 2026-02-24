package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    @Test
    void testIsDoingMBKM() {
        Student wahyu = new Student("Wahyu");
        wahyu.setSemester(6);
        wahyu.setActive(true);
        assertTrue(wahyu.isDoingMBKM());
    }

    @Test
    void testIsDoingMBKMunder6() {

        Student udin = new Student("udin");
        udin.setSemester(5);
        udin.setActive(true);
        assertFalse(udin.isDoingMBKM());

    }
}