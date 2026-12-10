package com.astrix.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Behaviour-focused tests for PriceCalculator.
 */
class PriceCalculatorTest {

    private PriceCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new PriceCalculator();
    }

    @Test
    void calculatesGrossAmountWithExpectedRounding() {
        BigDecimal actual = calculator.grossAmount(
                new BigDecimal("100.00"), new BigDecimal("0.18"));

        assertEquals(new BigDecimal("118.00"), actual);
    }

    @ParameterizedTest
    @CsvSource({
            "0.01, 0.18, 0.01",
            "10.00, 0.05, 10.50",
            "19.99, 0.10, 21.99",
            "12.50, 0.00, 12.50"
    })
    void calculatesParameterizedGrossValues(String net, String rate, String expected) {
        BigDecimal actual = calculator.grossAmount(
                new BigDecimal(net), new BigDecimal(rate));

        assertEquals(new BigDecimal(expected), actual);
    }

    @Test
    void rejectsNegativeNetAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.grossAmount(
                        new BigDecimal("-1.00"), new BigDecimal("0.18")));
    }

    @Test
    void rejectsTaxRateAboveOne() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.grossAmount(
                        new BigDecimal("10.00"), new BigDecimal("1.01")));
    }

    @Test
    void rejectsNullInput() {
        assertThrows(NullPointerException.class,
                () -> calculator.grossAmount(null, BigDecimal.ZERO));
    }
}
