package com.example.release;

/**
 * Demonstrates a simple class compiled against a selected Java release.
 *
 * @author Java Engineering Lab
 * @version 1.0
 */
public class ReleaseTargetDemo {

    /**
     * Prints the release-target message and the active runtime version.
     *
     * @param args command-line arguments supplied by the Java launcher
     */
    public static void main(String[] args) {
        System.out.println("Compiled for the Java 21 release target.");
        System.out.println("Runtime feature version: "
                + Runtime.version().feature());
    }
}
