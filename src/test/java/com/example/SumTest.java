package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SumTest {

    @Test
    void testAdd() {
        Sum s = new Sum();
        System.out.println("Test running...");
        assertEquals(5, s.add(2, 3));
    }
}