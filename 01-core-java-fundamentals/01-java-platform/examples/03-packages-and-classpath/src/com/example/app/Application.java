package com.example.app;

import com.example.service.GreetingService;

/**
 * Demonstrates interaction between classes in different Java packages.
 *
 * @author Java Engineering Lab
 * @version 1.0
 */
public class Application {

    /**
     * Starts the application and invokes the greeting service.
     *
     * @param args command-line arguments supplied by the Java launcher
     */
    public static void main(String[] args) {
        System.out.println("Application starting...");

        GreetingService greetingService = new GreetingService();
        System.out.println(greetingService.createGreeting());

        System.out.println("Application finished.");
    }
}
