package org.hawksoft.j21.examples;

// Topic B: Classes, records, and fields

// Regular class with instance and static members
public class ClassDemo {
    // Instance fields
    private String instanceField;

    // Static field
    private static int counter = 0;

    // Instance initializer block - runs when each instance is created
    {
        System.out.println("Instance initializer block executed");
        instanceField = "Default value";
    }

    // Static initializer block - runs once when class is loaded
    static {
        System.out.println("Static initializer block executed");
        counter = 10;
    }

    // Constructor
    public ClassDemo() {
        counter++;
    }

    // Instance method
    public void instanceMethod() {
        System.out.println("Instance field: " + instanceField);
        System.out.println("Counter: " + counter);
    }

    // Static method
    public static int getCounter() {
        return counter;
    }
    
    public static void main(String[] args) {
        // Create instances and demonstrate class behavior
        System.out.println("Creating first instance:");
        ClassDemo demo1 = new ClassDemo();
        demo1.instanceMethod();
        
        System.out.println("\nCreating second instance:");
        ClassDemo demo2 = new ClassDemo();
        demo2.instanceMethod();
        
        System.out.println("\nAccessing static method:");
        System.out.println("Counter value: " + ClassDemo.getCounter());
        
        // Demonstrate record usage
        System.out.println("\nDemonstrating records:");
        PersonRecord person = new PersonRecord("Alice", 25);
        System.out.println("Name: " + person.name());
        System.out.println("Age: " + person.age());
        System.out.println("Is adult: " + person.isAdult());
        
        // Try to create invalid record
        try {
            PersonRecord invalidPerson = new PersonRecord("Bob", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}

// Record class (Java 16+) - immutable data carrier
record PersonRecord(String name, int age) {
    // Compact constructor - validates input
    public PersonRecord {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }

    // Additional methods can be added
    public boolean isAdult() {
        return age >= 18;
    }
}