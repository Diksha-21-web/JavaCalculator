package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void testAdd() {
        assertEquals(9, calc.add(4, 5));
        assertEquals(0, calc.add(0, 0));
        assertEquals(-3, calc.add(-1, -2));
    }

    @Test
    void testSubtract() {
        assertEquals(2, calc.subtract(5, 3));
        assertEquals(-2, calc.subtract(3, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(20, calc.multiply(4, 5));
        assertEquals(0, calc.multiply(0, 7));
        assertEquals(-6, calc.multiply(-2, 3)); 
    }
}
