package com.example.bytecode;

/**
 * Provides a small method that can be inspected using the Javap tool.
 *
 * @author Java Engineering Lab
 * @version 1.0
 */
public class BytecodeDemo {

    /**
     * Adds two integers and returns their sum.
     *
     * @param left first integer
     * @param right second integer
     * @return the sum of the supplied integers
     */
    public int add(int left, int right) {
        return left + right;
    }

    /**
     * Runs the bytecode inspection example.
     *
     * @param args command-line arguments supplied by the Java launcher
     */
    public static void main(String[] args) {
        BytecodeDemo demo = new BytecodeDemo();
        int result = demo.add(19, 23);
        System.out.println("Result: " + result);
    }
}
