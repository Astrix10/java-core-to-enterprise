package com.example.failure;

/**
 * Demonstrates a runtime arithmetic failure in source code that compiles.
 *
 * @author Java Engineering Lab
 * @version 1.0
 */
public class RuntimeFailureDemo {

    /**
     * Starts the program and deliberately divides an integer by zero.
     *
     * @param args command-line arguments supplied by the Java launcher
     */
    public static void main(String[] args) {
        System.out.println("Application started.");
        System.out.println("About to perform integer division.");

        int divisor = 0;
        int result = 10 / divisor;

        System.out.println("Result: " + result);
    }
}
