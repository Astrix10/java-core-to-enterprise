package com.astrix.oop;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Demonstrates encapsulation, composition, polymorphism, records and sealed types.
 */
public final class OopDesignDemo {

    /**
     * Contract for a payment capability accepted by the checkout service.
     */
    public sealed interface PaymentMethod permits CardPayment, BankTransfer {
        /**
         * Processes a payment for the supplied amount.
         *
         * @param amount positive amount to process
         * @return receipt for the completed operation
         */
        Receipt pay(BigDecimal amount);
    }

    /**
     * Immutable receipt returned by a payment method.
     *
     * @param reference processor reference
     * @param amount processed amount
     */
    public record Receipt(String reference, BigDecimal amount) {
        public Receipt {
            if (reference == null || reference.isBlank()) {
                throw new IllegalArgumentException("reference must not be blank");
            }
            Objects.requireNonNull(amount, "amount");
            if (amount.signum() <= 0) {
                throw new IllegalArgumentException("amount must be positive");
            }
        }
    }

    /** Card-based payment implementation. */
    public static final class CardPayment implements PaymentMethod {
        @Override
        public Receipt pay(BigDecimal amount) {
            validateAmount(amount);
            return new Receipt("CARD-" + System.nanoTime(), amount);
        }
    }

    /** Bank-transfer payment implementation. */
    public static final class BankTransfer implements PaymentMethod {
        @Override
        public Receipt pay(BigDecimal amount) {
            validateAmount(amount);
            return new Receipt("BANK-" + System.nanoTime(), amount);
        }
    }

    /**
     * Protects the invariant that an account balance is never negative.
     */
    public static final class BankAccount {
        private final String accountId;
        private BigDecimal balance;

        /**
         * Creates an account with validated initial state.
         *
         * @param accountId stable account identifier
         * @param openingBalance non-negative opening balance
         */
        public BankAccount(String accountId, BigDecimal openingBalance) {
            if (accountId == null || accountId.isBlank()) {
                throw new IllegalArgumentException("accountId must not be blank");
            }
            Objects.requireNonNull(openingBalance, "openingBalance");
            if (openingBalance.signum() < 0) {
                throw new IllegalArgumentException("opening balance cannot be negative");
            }
            this.accountId = accountId;
            this.balance = openingBalance;
        }

        /**
         * Deposits a strictly positive amount.
         *
         * @param amount amount to deposit
         */
        public void deposit(BigDecimal amount) {
            validateAmount(amount);
            balance = balance.add(amount);
        }

        /**
         * Withdraws when sufficient funds are available.
         *
         * @param amount amount to withdraw
         */
        public void withdraw(BigDecimal amount) {
            validateAmount(amount);
            if (balance.compareTo(amount) < 0) {
                throw new IllegalStateException("insufficient funds");
            }
            balance = balance.subtract(amount);
        }

        public String accountId() {
            return accountId;
        }

        public BigDecimal balance() {
            return balance;
        }
    }

    /**
     * Coordinates payment through an injected contract.
     */
    public static final class CheckoutService {
        private final PaymentMethod paymentMethod;

        /**
         * Creates a service with a payment implementation.
         *
         * @param paymentMethod payment implementation
         */
        public CheckoutService(PaymentMethod paymentMethod) {
            this.paymentMethod = Objects.requireNonNull(paymentMethod, "paymentMethod");
        }

        public Receipt checkout(BigDecimal amount) {
            return paymentMethod.pay(amount);
        }
    }

    private static void validateAmount(BigDecimal amount) {
        Objects.requireNonNull(amount, "amount");
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("AC-1001", new BigDecimal("500.00"));
        account.deposit(new BigDecimal("125.00"));
        account.withdraw(new BigDecimal("75.00"));

        CheckoutService checkout = new CheckoutService(new CardPayment());
        Receipt receipt = checkout.checkout(new BigDecimal("49.99"));

        System.out.println("Account: " + account.accountId());
        System.out.println("Balance: " + account.balance());
        System.out.println("Receipt amount: " + receipt.amount());
    }
}
