package com.astrix.functional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Demonstrates functional interfaces, stream transformations, collectors,
 * Optional and the Java Time API using Java 21.
 */
public final class FunctionalDemo {

    private FunctionalDemo() {
    }

    /** Immutable order used by the stream examples. */
    public record Order(String id, String customer, String status, BigDecimal total) {
        public Order {
            if (id == null || id.isBlank()
                    || customer == null || customer.isBlank()
                    || status == null || status.isBlank()
                    || total == null || total.signum() < 0) {
                throw new IllegalArgumentException("invalid order");
            }
        }
    }

    /**
     * Runs the demonstration.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("O-1", "Ada", "PAID", new BigDecimal("120.00")),
                new Order("O-2", "Grace", "PENDING", new BigDecimal("80.00")),
                new Order("O-3", "Ada", "PAID", new BigDecimal("60.00")),
                new Order("O-4", "Linus", "CANCELLED", new BigDecimal("45.00")));

        Predicate<Order> paid = order -> order.status().equals("PAID");
        Predicate<Order> large = order -> order.total().compareTo(new BigDecimal("50.00")) >= 0;

        List<String> paidLargeOrderIds = orders.stream()
                .filter(paid.and(large))
                .map(Order::id)
                .sorted()
                .toList();
        System.out.println("Paid large order IDs: " + paidLargeOrderIds);

        Map<String, List<Order>> byStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::status));
        System.out.println("Orders by status: " + byStatus.keySet());

        Map<String, Double> averageByStatus = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::status,
                        Collectors.averagingDouble(order -> order.total().doubleValue())));
        System.out.println("Average totals by status: " + averageByStatus);

        BigDecimal paidTotal = orders.stream()
                .filter(paid)
                .map(Order::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Paid total: " + paidTotal);

        Optional<Order> firstPending = orders.stream()
                .filter(order -> order.status().equals("PENDING"))
                .findFirst();
        String pendingCustomer = firstPending
                .map(Order::customer)
                .orElseGet(() -> "No pending order");
        System.out.println("Pending customer: " + pendingCustomer);

        System.out.println("Business date: " + LocalDate.now());
        System.out.println("Captured instant: " + Instant.now());
    }
}
