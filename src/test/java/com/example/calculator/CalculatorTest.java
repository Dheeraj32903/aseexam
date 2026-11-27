package com.example.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    @Test
    void testCalculatorOperations() {
        Calculator calculator = new Calculator();

        assertAll(
                () -> assertEquals(5.0, calculator.add(2, 3), 1e-9),
                () -> assertEquals(1.0, calculator.subtract(3, 2), 1e-9),
                () -> assertEquals(6.0, calculator.multiply(2, 3), 1e-9),
                () -> assertEquals(2.0, calculator.divide(6, 3), 1e-9),
                () -> assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0))
        );
    }
}
