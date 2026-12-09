/**
 * Demonstrates how the Java launcher passes command-line arguments.
 *
 * @author Java Engineering Lab
 * @version 1.0
 */
public class CommandLineArguments {

    /**
     * Prints every command-line argument with its zero-based position.
     *
     * @param args command-line arguments; each argument is represented as a String
     */
    public static void main(String[] args) {
        System.out.println("Argument count: " + args.length);

        for (int index = 0; index < args.length; index++) {
            System.out.printf("args[%d] = %s%n", index, args[index]);
        }
    }
}
