package org.hawksoft.j21.examples;

import java.util.function.*;

/**
 * Demonstrates lambda expressions and functional interfaces in Java.
 * This example covers basic lambda syntax, method references, and common functional interfaces.
 */
public class LambdaDemo {
    public static void main(String[] args) {
        // Basic lambda expression
        Runnable runnable = () -> System.out.println("Hello from lambda!");
        runnable.run();

        // Lambda with parameters
        Consumer<String> printer = message -> System.out.println(message);
        printer.accept("Hello, Consumer!");

        // Lambda with multiple parameters
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("5 + 3 = " + add.apply(5, 3));

        // Lambda with block body
        Function<Integer, Integer> square = x -> {
            int result = x * x;
            return result;
        };
        System.out.println("Square of 4 = " + square.apply(4));

        // Method reference - static method
        Function<String, Integer> strLength = String::length;
        System.out.println("Length of 'Hello': " + strLength.apply("Hello"));

        // Method reference - instance method of a particular object
        String prefix = "Mr. ";
        Function<String, String> addPrefix = prefix::concat;
        System.out.println(addPrefix.apply("Smith"));

        // Method reference - instance method of an arbitrary object of a particular type
        Function<String, String> toUpperCase = String::toUpperCase;
        System.out.println(toUpperCase.apply("hello"));

        // Method reference - constructor
        Supplier<StringBuilder> sbSupplier = StringBuilder::new;
        StringBuilder sb = sbSupplier.get();
        sb.append("Constructed via method reference");
        System.out.println(sb.toString());

        // Common functional interfaces

        // Predicate - takes one argument, returns boolean
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));

        // Consumer - takes one argument, returns nothing
        Consumer<String> greet = name -> System.out.println("Hello, " + name);
        greet.accept("Alice");

        // Function - takes one argument, returns a result
        Function<Integer, String> intToString = n -> "Number: " + n;
        System.out.println(intToString.apply(42));

        // Supplier - takes no arguments, returns a result
        Supplier<Double> randomValue = Math::random;
        System.out.println("Random value: " + randomValue.get());

        // BiFunction - takes two arguments, returns a result
        BiFunction<String, String, String> concat = (s1, s2) -> s1 + s2;
        System.out.println(concat.apply("Hello, ", "World!"));

        // UnaryOperator - specialization of Function where input and output are the same type
        UnaryOperator<String> makeExciting = s -> s + "!";
        System.out.println(makeExciting.apply("Wow"));

        // BinaryOperator - specialization of BiFunction where all types are the same
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        System.out.println("3 * 4 = " + multiply.apply(3, 4));

        // Custom functional interface
        Calculator calculator = (a, b, operation) -> {
            switch (operation) {
                case "+": return a + b;
                case "-": return a - b;
                case "*": return a * b;
                case "/": return a / b;
                default: throw new IllegalArgumentException("Unknown operation: " + operation);
            }
        };

        System.out.println("10 + 5 = " + calculator.calculate(10, 5, "+"));
        System.out.println("10 - 5 = " + calculator.calculate(10, 5, "-"));
    }
}

// Custom functional interface
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b, String operation);
}