package com.example.calculator;

import org.junit.jupiter.api.Test;

import com.example.calculator.service.CalculatorService;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private final CalculatorService calculatorService = new CalculatorService();

    @Test
    void testAddition() {
        assertEquals(15, calculatorService.calculate(10, 5, "add"));
    }

    @Test
    void testSubtraction() {
        assertEquals(5, calculatorService.calculate(10, 5, "subtract"));
    }

    @Test
    void testMultiplication() {
        assertEquals(50, calculatorService.calculate(10, 5, "multiply"));
    }

    @Test
    void testDivision() {
        assertEquals(2, calculatorService.calculate(10, 5, "divide"));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> calculatorService.calculate(10, 0, "divide"));
    }

    @Test
    void testInvalidOperation() {
        assertThrows(IllegalArgumentException.class, () -> calculatorService.calculate(10, 5, "modulus"));
    }
}
