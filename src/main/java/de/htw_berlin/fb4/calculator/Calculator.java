package de.htw_berlin.fb4.calculator;

/**
 * Experimental! A simple calculator that supports basic arithmetic operations.
 */

public class Calculator {

    public double add(double firstNumber, double secondNumber) {
        double result= firstNumber + secondNumber;

        return result;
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
