package de.htw_berlin.fb4.calculator;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class CalculatorTest {
    @Test
    public void testAddition() {
        Calculator calculator = new Calculator();
        assertEquals(7.0, calculator.add(3.0, 4.0));
    }
}