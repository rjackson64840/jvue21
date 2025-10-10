package org.hawksoft.j21.examples;

// Topic D: Variable scope, encapsulation, and immutability

public class ScopeAndEncapsulationDemo {
    // Class (instance) variable - accessible throughout the class
    private int instanceVar = 10;

    // Static (class) variable - shared across all instances
    private static int staticVar = 20;

    public void methodA() {
        // Local variable - only accessible within this method
        int localVar = 30;

        // Can access instance and static variables
        System.out.println("instanceVar in methodA: " + instanceVar);
        System.out.println("staticVar in methodA: " + staticVar);

        // Block scope
        {
            // Block variable - only accessible within this block
            int blockVar = 40;
            System.out.println("blockVar in block: " + blockVar);
            System.out.println("localVar in block: " + localVar);  // Can access outer local variable
        }

        // blockVar is not accessible here
        // System.out.println(blockVar);  // Compilation error
    }

    public void methodB() {
        // localVar from methodA is not accessible here
        // System.out.println(localVar);  // Compilation error

        // Can access instance and static variables
        System.out.println("instanceVar in methodB: " + instanceVar);
        System.out.println("staticVar in methodB: " + staticVar);
    }
    
    public static void main(String[] args) {
        // Demonstrate variable scope
        System.out.println("=== Variable Scope ===");
        ScopeAndEncapsulationDemo demo = new ScopeAndEncapsulationDemo();
        demo.methodA();
        demo.methodB();
        
        // Demonstrate encapsulation
        System.out.println("\n=== Encapsulation ===");
        EncapsulatedPerson person = new EncapsulatedPerson();
        
        // Using setters with validation
        person.setName("John");
        person.setAge(30);
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        
        // Validation prevents invalid data
        person.setName("");  // Empty name won't be set
        person.setAge(-5);   // Negative age won't be set
        System.out.println("Name after invalid set: " + person.getName());
        System.out.println("Age after invalid set: " + person.getAge());
        
        // Demonstrate immutability
        System.out.println("\n=== Immutability ===");
        ImmutablePerson immutablePerson = new ImmutablePerson("Alice", 25);
        System.out.println("Immutable person: " + immutablePerson.getName() + ", " + immutablePerson.getAge());
        
        // Cannot modify immutable object
        // immutablePerson.name = "Bob";  // Compilation error: private field
        // immutablePerson.setName("Bob");  // Compilation error: no setter
        
        // Create a new instance instead
        ImmutablePerson anotherPerson = new ImmutablePerson("Bob", 35);
        System.out.println("Another immutable person: " + anotherPerson.getName() + ", " + anotherPerson.getAge());
    }
}

// Encapsulation example
class EncapsulatedPerson {
    // Private fields - data hiding
    private String name;
    private int age;

    // Public getters and setters - controlled access
    public String getName() { return name; }

    public void setName(String name) { 
        // Validation can be added here
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        // Validation
        if (age >= 0) {
            this.age = age;
        }
    }
}

// Immutable class example
final class ImmutablePerson {
    // Private final fields - cannot be changed after initialization
    private final String name;
    private final int age;
    
    // Constructor to initialize all fields
    public ImmutablePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Only getters, no setters
    public String getName() { return name; }
    public int getAge() { return age; }
    
    // Methods that appear to modify the object actually return a new instance
    public ImmutablePerson withName(String newName) {
        return new ImmutablePerson(newName, this.age);
    }
    
    public ImmutablePerson withAge(int newAge) {
        return new ImmutablePerson(this.name, newAge);
    }
}