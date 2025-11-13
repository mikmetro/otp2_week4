package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void testAddValues_PositiveNumbers() {
        assertEquals(7, Calculator.addValues(3, 4));
    }

    @Test
    void testAddValues_Negative() {
        assertEquals(-1, Calculator.addValues(3, -4));
    }

    @Test
    void testSubtractValues() {
        assertEquals(-1, Calculator.subtractValues(3, 4));
    }

    @Test
    void testSubtractValues_NegativeResult() {
        assertEquals(-7, Calculator.subtractValues(-3, 4));
    }

    @Test
    void testMultiplyValues() {
        assertEquals(12, Calculator.multiplyValues(3, 4));
    }

    @Test
    void testMultiplyValues_Zero() {
        assertEquals(0, Calculator.multiplyValues(3, 0));
    }

    @Test
    void testDivideValues() {
        assertEquals(2, Calculator.divideValues(8, 4));
    }

    @Test
    void testDivideValues_Negative() {
        assertEquals(-2, Calculator.divideValues(8, -4));
    }

    @Test
    void testDivideValues_ByZero() {
        assertThrows(ArithmeticException.class, () -> Calculator.divideValues(8, 0));
    }
}