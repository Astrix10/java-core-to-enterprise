package com.example.initialization;

/**
 * Demonstrates class initialization and object construction order across
 * a superclass and a subclass.
 *
 * @author Java Engineering Lab
 * @version 1.0
 */
public class InitializationOrderDemo {

    static {
        System.out.println("0. Main static block");
    }

    /**
     * Starts the demonstration and creates two Child instances.
     *
     * @param args command-line arguments supplied by the Java launcher
     */
    public static void main(String[] args) {
        System.out.println("1. main method started");

        new Child();
        System.out.println("8. First Child object created");

        new Child();
        System.out.println("9. Second Child object created");
    }
}

/**
 * Parent class used to demonstrate superclass initialization and construction.
 */
class Parent {

    static {
        System.out.println("2. Parent static block");
    }

    {
        System.out.println("4. Parent instance initializer");
    }

    /**
     * Constructs a Parent instance.
     */
    Parent() {
        System.out.println("5. Parent constructor");
    }
}

/**
 * Child class used to demonstrate subclass initialization and construction.
 */
class Child extends Parent {

    static {
        System.out.println("3. Child static block");
    }

    {
        System.out.println("6. Child instance initializer");
    }

    /**
     * Constructs a Child instance after the Parent constructor completes.
     */
    Child() {
        System.out.println("7. Child constructor");
    }
}
