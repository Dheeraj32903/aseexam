package com.example.calculator;

import java.util.Scanner;

/**
 * CLI entry point for running the simple calculator.
 */
public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        if (args.length == 3) {
            try {
                double a = Double.parseDouble(args[0]);
                String operator = args[1];
                double b = Double.parseDouble(args[2]);
                System.out.println("Result: " + evaluate(calculator, a, operator, b));
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
                System.exit(1);
            }
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter expression (e.g. 4 + 2): ");
            if (!scanner.hasNextDouble()) {
                System.err.println("Error: expected first number");
                System.exit(1);
            }
            double a = scanner.nextDouble();
            if (!scanner.hasNext()) {
                System.err.println("Error: expected operator (+, -, *, /)");
                System.exit(1);
            }
            String operator = scanner.next();
            if (!scanner.hasNextDouble()) {
                System.err.println("Error: expected second number");
                System.exit(1);
            }
            double b = scanner.nextDouble();

            System.out.println("Result: " + evaluate(calculator, a, operator, b));
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }

    private static double evaluate(Calculator calculator, double a, String operator, double b) {
        return switch (operator) {
            case "+" -> calculator.add(a, b);
            case "-" -> calculator.subtract(a, b);
            case "*" -> calculator.multiply(a, b);
            case "/" -> calculator.divide(a, b);
            default -> throw new IllegalArgumentException("Unsupported operator: " + operator);
        };
    }
}
