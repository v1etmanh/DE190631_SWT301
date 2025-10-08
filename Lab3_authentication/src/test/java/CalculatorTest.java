import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import traltb.example.Calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    static Calculator calculator;

    @BeforeAll
    static void init() {
        calculator = new Calculator();
    }

    @AfterAll
    static void cleanupAll() {
        calculator = null;
    }

    @Test
    @DisplayName("Kiểm tra phép cộng với hai số dương")
    void testAddition() {
        assertEquals(5, calculator.add(2, 3), "Addition should be 5");
    }

    @Test
    void testDivision() {
        assertEquals(2, calculator.divide(6, 3), "Division should be 5");
    }

    @Test
    void testDivideByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        });
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @ParameterizedTest(name = "Test {index}=>{0}*{1}={2}")
    @CsvFileSource(resources = "/data.csv", numLinesToSkip = 1)
    void testMultipleFromFile(int a, int b, int expected) {
        int result = calculator.multiply(a, b);
        assertEquals(expected, result, () -> a + "*" + b + " should be " + expected);
    }
}
