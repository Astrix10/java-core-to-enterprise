package com.astrix.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Demonstrates executor lifecycle, atomic updates, CompletableFuture and
 * Java 21 virtual threads without relying on a particular scheduling order.
 */
public final class ConcurrencyDemo {

    private ConcurrencyDemo() {
    }

    /**
     * Runs the concurrency examples.
     *
     * @param args unused command-line arguments
     * @throws InterruptedException if the main thread is interrupted
     */
    public static void main(String[] args) throws InterruptedException, java.util.concurrent.ExecutionException {
        demonstrateAtomicUpdates();
        demonstrateCompletableFuture();
        demonstrateVirtualThreads();
    }

    private static void demonstrateAtomicUpdates() throws InterruptedException, java.util.concurrent.ExecutionException {
        AtomicInteger completed = new AtomicInteger();
        CountDownLatch gate = new CountDownLatch(1);
        List<Future<?>> tasks = new ArrayList<>();

        try (ExecutorService executor = Executors.newFixedThreadPool(4)) {
            for (int taskNumber = 0; taskNumber < 20; taskNumber++) {
                tasks.add(executor.submit(() -> {
                    try {
                        gate.await();
                        completed.incrementAndGet();
                    } catch (InterruptedException interrupted) {
                        Thread.currentThread().interrupt();
                    }
                }));
            }

            gate.countDown();
            for (Future<?> task : tasks) {
                task.get();
            }
        }

        System.out.println("Completed atomic updates: " + completed.get());
    }

    private static void demonstrateCompletableFuture() {
        CompletableFuture<String> greeting = CompletableFuture
                .supplyAsync(() -> "java")
                .thenApply(String::toUpperCase)
                .thenApply(value -> "Hello, " + value);

        System.out.println("Composed result: " + greeting.join());
    }

    private static void demonstrateVirtualThreads() throws InterruptedException, java.util.concurrent.ExecutionException {
        List<Future<String>> results = new ArrayList<>();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int taskNumber = 1; taskNumber <= 3; taskNumber++) {
                int id = taskNumber;
                results.add(executor.submit(() ->
                        "task-" + id + " on virtual=" + Thread.currentThread().isVirtual()));
            }

            for (Future<String> result : results) {
                System.out.println(result.get());
            }
        }
    }
}
