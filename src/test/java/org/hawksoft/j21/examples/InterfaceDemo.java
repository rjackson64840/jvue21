package org.hawksoft.j21.examples;

// Topic F: Interfaces and functional interfaces

public class InterfaceDemo {
    public static void main(String[] args) {
        // Demonstrate basic interface implementation
        System.out.println("=== Basic Interface Implementation ===");
        CarInterface car = new CarInterface();
        car.move(10);
        car.startMoving();

        // Demonstrate static interface methods
        System.out.println("\n=== Static Interface Methods ===");
        System.out.println("Is car movable? " + Movable.isMovable(car));
        System.out.println("Is String movable? " + Movable.isMovable("Not movable"));

        // Demonstrate multiple interface implementation
        System.out.println("\n=== Multiple Interface Implementation ===");
        Drone drone = new Drone();
        drone.move(20);
        drone.fly(100);

        // Demonstrate functional interfaces and lambda expressions
        System.out.println("\n=== Functional Interfaces and Lambda Expressions ===");
        FunctionalInterfaceDemo fiDemo = new FunctionalInterfaceDemo();
        fiDemo.demo();

        // Additional examples of functional interfaces from java.util.function
        System.out.println("\n=== Java Standard Functional Interfaces ===");
        demonstrateStandardFunctionalInterfaces();
    }

    private static void demonstrateStandardFunctionalInterfaces() {
        // Predicate - takes one argument and returns boolean
        java.util.function.Predicate<String> isEmpty = s -> s.isEmpty();
        System.out.println("Is empty string? " + isEmpty.test(""));  // true
        System.out.println("Is empty string? " + isEmpty.test("Hello"));  // false

        // Function - takes one argument and returns a result
        java.util.function.Function<String, Integer> length = s -> s.length();
        System.out.println("Length of 'Hello': " + length.apply("Hello"));  // 5

        // Consumer - takes one argument and returns no result
        java.util.function.Consumer<String> printer = s -> System.out.println("Consuming: " + s);
        printer.accept("Hello Consumer");  // Prints "Consuming: Hello Consumer"

        // Supplier - takes no arguments and returns a result
        java.util.function.Supplier<Double> random = Math::random;
        System.out.println("Random value: " + random.get());  // Random value between 0 and 1

        // BiFunction - takes two arguments and returns a result
        java.util.function.BiFunction<Integer, Integer, String> sumAsString = 
            (a, b) -> "Sum is " + (a + b);
        System.out.println(sumAsString.apply(5, 10));  // "Sum is 15"
    }
}

// Basic interface
interface Movable {
    // Abstract method (implicitly public and abstract)
    void move(int distance);

    // Default method (Java 8+)
    default void startMoving() {
        System.out.println("Starting to move");
        move(1);  // Can call abstract methods
    }

    // Static method (Java 8+)
    static boolean isMovable(Object obj) {
        return obj instanceof Movable;
    }

    // Private method (Java 9+)
    private void privateHelper() {
        System.out.println("Private helper method");
    }

    // Private static method (Java 9+)
    private static void privateStaticHelper() {
        System.out.println("Private static helper method");
    }
}

// Interface implementation
class CarInterface implements Movable {
    @Override
    public void move(int distance) {
        System.out.println("Car moving " + distance + " miles");
    }

    // Can override default methods
    @Override
    public void startMoving() {
        System.out.println("Starting car engine");
        move(5);
    }
}

// Multiple interface implementation
interface Flyable {
    void fly(int height);
}

class Drone implements Movable, Flyable {
    @Override
    public void move(int distance) {
        System.out.println("Drone moving " + distance + " meters");
    }

    @Override
    public void fly(int height) {
        System.out.println("Drone flying at " + height + " meters");
    }
}

// Functional interface (has exactly one abstract method)
@FunctionalInterface
interface MathOperation {
    int calculate(int a, int b);

    // Can have default and static methods
    default void printInfo() {
        System.out.println("MathOperation interface");
    }
}

// Using functional interfaces with lambda expressions
class FunctionalInterfaceDemo {
    public void demo() {
        // Lambda expression implementing MathOperation
        MathOperation addition = (a, b) -> a + b;
        MathOperation subtraction = (a, b) -> a - b;
        MathOperation multiplication = (a, b) -> a * b;

        System.out.println(addition.calculate(10, 5));      // 15
        System.out.println(subtraction.calculate(10, 5));   // 5
        System.out.println(multiplication.calculate(10, 5)); // 50

        // Method reference
        MathOperation maximumFinder = Math::max;
        System.out.println(maximumFinder.calculate(10, 5)); // 10
    }
}
