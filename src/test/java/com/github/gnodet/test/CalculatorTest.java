package com.github.gnodet.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsPositiveNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(1, calc.subtract(3, 2));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(6, calc.multiply(2, 3));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2, calc.divide(6, 3));
    }

    @Test
    void throwsOnDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(1, 0));
    }

    @Test
    void computesModulo() {
        assertEquals(1, calc.modulo(7, 3));
    }

    @Test
    void throwsOnModuloByZero() {
        assertThrows(ArithmeticException.class, () -> calc.modulo(1, 0));
    }
}
