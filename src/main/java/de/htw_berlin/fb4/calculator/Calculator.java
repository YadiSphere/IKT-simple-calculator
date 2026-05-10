package de.htw_berlin.fb4.calculator;

/**
 * The Calculator class provides methods to perform basic arithmetic operations.
 * It supports addition, subtraction, multiplication, and division of two numbers.
 *
 * @AI
 */
public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }
    public double subtract(double a, double b) {
        return a - b;
    }
    public double multiply(double a, double b) {
        return a * b;
    }
    public double divide(double a, double b) {
        if (b == 0) throw new IllegalArgumentException("Cannot divide by zero.");
        return a / b;
    }
}
