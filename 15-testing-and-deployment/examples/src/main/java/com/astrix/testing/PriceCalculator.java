package com.astrix.testing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Calculates a gross price using decimal arithmetic and explicit rounding.
 */
public final class PriceCalculator {

    /**
     * Applies a non-negative fractional tax rate and rounds currency to two
     * decimal places using HALF_UP.
     *
     * @param netAmount non-negative amount
     * @param taxRate non-negative fraction, for example 0.18 for 18 percent
     * @return gross amount rounded to two decimal places
     */
    public BigDecimal grossAmount(BigDecimal netAmount, BigDecimal taxRate) {
        Objects.requireNonNull(netAmount, "netAmount");
        Objects.requireNonNull(taxRate, "taxRate");

        if (netAmount.signum() < 0) {
            throw new IllegalArgumentException("netAmount must not be negative");
        }
        if (taxRate.signum() < 0 || taxRate.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("taxRate must be between zero and one");
        }

        return netAmount.multiply(BigDecimal.ONE.add(taxRate))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
