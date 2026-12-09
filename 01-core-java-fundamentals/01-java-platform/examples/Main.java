/**
 * Demonstrates the conventional entry point of a Java application.
 *
 * @author Java Engineering Lab
 * @version 1.0
 */
public class Main {

    /**
     * Starts the application and prints a welcome message.
     *
     * @param args command-line arguments supplied by the launcher
     */
    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("     JAVA ENGINEERING LAB");
        System.out.println("==============================");
        System.out.println("Java application started successfully.");
        System.out.println("Number of arguments: " + args.length);

        for (int index = 0; index < args.length; index++) {
            System.out.println("args[" + index + "] = " + args[index]);
        }
    }
}
