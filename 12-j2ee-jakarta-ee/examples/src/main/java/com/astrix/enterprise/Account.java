package com.astrix.enterprise;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * Persistent account entity with an optimistic-lock version.
 */
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "account_number", nullable = false, unique = true, length = 32)
    private String accountNumber;

    @NotNull
    @DecimalMin("0.00")
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @Version
    private long version;

    protected Account() {
        // Required by Jakarta Persistence.
    }

    /**
     * Creates an account with validated business values.
     *
     * @param accountNumber unique external account number
     * @param openingBalance non-negative opening balance
     */
    public Account(String accountNumber, BigDecimal openingBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("accountNumber must not be blank");
        }
        if (openingBalance == null || openingBalance.signum() < 0) {
            throw new IllegalArgumentException("openingBalance must be non-negative");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public Long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public long getVersion() {
        return version;
    }

    /**
     * Applies a balance change after validating the resulting invariant.
     *
     * @param delta positive or negative amount
     */
    public void applyBalanceChange(BigDecimal delta) {
        if (delta == null) {
            throw new IllegalArgumentException("delta is required");
        }
        BigDecimal updated = balance.add(delta);
        if (updated.signum() < 0) {
            throw new IllegalStateException("account cannot have a negative balance");
        }
        balance = updated;
    }
}
