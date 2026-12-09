package com.example.arguments;

/**
 * Demonstrates how the Java launcher passes command-line arguments to an
 * application's main method.
 *
 * @author Java Engineering Lab
 * @version 1.0
 */
public class CommandLineArguments {

    /**
     * Prints the number of supplied arguments and each argument's position.
     *
     * @param args command-line arguments; each value is represented as a String
     */
    public static void main(String[] args) {
        System.out.println("Argument count: " + args.length);

        if (args.length == 0) {
            System.out.println("No arguments were supplied.");
            return;
        }

        for (int index = 0; index < args.length; index++) {
            System.out.printf("args[%d] = %s%n", index, args[index]);
        }
    }
}
