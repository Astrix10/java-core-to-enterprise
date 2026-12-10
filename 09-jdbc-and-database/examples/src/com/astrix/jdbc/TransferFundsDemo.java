package com.astrix.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

/**
 * Demonstrates a PostgreSQL money transfer with an explicit JDBC transaction.
 * Database URL and credentials are read from environment variables.
 */
public final class TransferFundsDemo {

    private TransferFundsDemo() {
    }

    /**
     * Transfers a positive amount between two accounts in one transaction.
     *
     * @param connection active JDBC connection owned by the caller
     * @param sourceId account to debit
     * @param destinationId account to credit
     * @param amount positive amount to transfer
     * @throws SQLException when the database operation fails
     */
    public static void transfer(Connection connection, String sourceId,
                                String destinationId, BigDecimal amount) throws SQLException {
        Objects.requireNonNull(connection, "connection");
        requireAccountId(sourceId, "sourceId");
        requireAccountId(destinationId, "destinationId");
        Objects.requireNonNull(amount, "amount");

        if (sourceId.equals(destinationId)) {
            throw new IllegalArgumentException("source and destination must differ");
        }
        if (amount.signum() <= 0 || amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("amount must be positive with at most two decimal places");
        }

        boolean originalAutoCommit = connection.getAutoCommit();
        if (!originalAutoCommit) {
            throw new SQLException("transfer requires an auto-commit connection so it can own the transaction");
        }
        int originalIsolation = connection.getTransactionIsolation();
        boolean transactionResolved = false;

        try {
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            connection.setAutoCommit(false);

            try {
                // Lock both rows in deterministic key order to reduce deadlock risk.
                String firstId = sourceId.compareTo(destinationId) < 0 ? sourceId : destinationId;
                String secondId = sourceId.compareTo(destinationId) < 0 ? destinationId : sourceId;
                BigDecimal firstBalance = lockAndReadBalance(connection, firstId);
                BigDecimal secondBalance = lockAndReadBalance(connection, secondId);
                BigDecimal sourceBalance = sourceId.equals(firstId) ? firstBalance : secondBalance;

                if (sourceBalance.compareTo(amount) < 0) {
                    throw new SQLException("Insufficient funds for account " + sourceId, "P0001");
                }

                updateBalance(connection, sourceId, amount.negate());
                updateBalance(connection, destinationId, amount);
                connection.commit();
                transactionResolved = true;
            } catch (SQLException | RuntimeException failure) {
                try {
                    connection.rollback();
                    transactionResolved = true;
                } catch (SQLException rollbackFailure) {
                    failure.addSuppressed(rollbackFailure);
                }
                throw failure;
            }
        } finally {
            try {
                connection.setTransactionIsolation(originalIsolation);
            } finally {
                // Never turn auto-commit back on if rollback failed: doing so
                // could implicitly commit an unresolved transaction.
                if (transactionResolved) {
                    connection.setAutoCommit(originalAutoCommit);
                }
            }
        }
    }

    private static BigDecimal lockAndReadBalance(Connection connection, String accountId)
            throws SQLException {
        String sql = "SELECT balance FROM accounts WHERE account_id = ? FOR UPDATE";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, accountId);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new SQLException("Account not found: " + accountId, "P0002");
                }
                return result.getBigDecimal("balance");
            }
        }
    }

    private static void updateBalance(Connection connection, String accountId, BigDecimal delta)
            throws SQLException {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, delta);
            statement.setString(2, accountId);
            int updated = statement.executeUpdate();
            if (updated != 1) {
                throw new SQLException("Expected one account update for " + accountId);
            }
        }
    }

    private static void requireAccountId(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
    }

    /**
     * Runs the demonstration if database environment variables are present.
     *
     * @param args source account, destination account and amount (optional)
     * @throws SQLException when the database operation fails
     */
    public static void main(String[] args) throws SQLException {
        String url = requireEnvironment("JDBC_URL");
        String user = requireEnvironment("DB_USER");
        String password = requireEnvironment("DB_PASSWORD");

        String sourceId = args.length > 0 ? args[0] : "ACC-100";
        String destinationId = args.length > 1 ? args[1] : "ACC-200";
        BigDecimal amount = new BigDecimal(args.length > 2 ? args[2] : "100.00");

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            transfer(connection, sourceId, destinationId, amount);
            System.out.println("Transfer committed successfully.");
        }
    }

    private static String requireEnvironment(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing environment variable: " + name);
        }
        return value;
    }
}
