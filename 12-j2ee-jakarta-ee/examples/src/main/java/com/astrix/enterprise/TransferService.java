package com.astrix.enterprise;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;

/**
 * Coordinates an account transfer using container-managed persistence and
 * transaction services.
 */
@ApplicationScoped
public class TransferService {

    @PersistenceContext(unitName = "learningPU")
    private EntityManager entityManager;

    /**
     * Transfers funds between two persistent accounts atomically.
     *
     * @param sourceId source account primary key
     * @param destinationId destination account primary key
     * @param amount positive amount to transfer
     */
    @Transactional
    public void transfer(Long sourceId, Long destinationId, BigDecimal amount) {
        if (sourceId == null || destinationId == null || sourceId.equals(destinationId)) {
            throw new IllegalArgumentException("distinct source and destination accounts are required");
        }
        if (amount == null || amount.signum() <= 0 || amount.scale() > 2) {
            throw new IllegalArgumentException("amount must be positive with at most two decimal places");
        }

        Long firstId = sourceId.compareTo(destinationId) < 0 ? sourceId : destinationId;
        Long secondId = sourceId.compareTo(destinationId) < 0 ? destinationId : sourceId;

        Account first = entityManager.find(Account.class, firstId, LockModeType.PESSIMISTIC_WRITE);
        Account second = entityManager.find(Account.class, secondId, LockModeType.PESSIMISTIC_WRITE);

        if (first == null || second == null) {
            throw new IllegalArgumentException("source or destination account does not exist");
        }

        Account source = sourceId.equals(firstId) ? first : second;
        Account destination = sourceId.equals(firstId) ? second : first;

        source.applyBalanceChange(amount.negate());
        destination.applyBalanceChange(amount);
    }
}
