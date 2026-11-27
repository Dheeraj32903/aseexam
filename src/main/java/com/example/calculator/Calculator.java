package com.example.calculator;

/**
 * Provides basic arithmetic operations for a simple calculator.
 */
public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        double result = a * b;
        return result == 0.0 ? 0.0 : result;
    }

    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        double result = a / b;
        return result == 0.0 ? 0.0 : result;
    }
}
