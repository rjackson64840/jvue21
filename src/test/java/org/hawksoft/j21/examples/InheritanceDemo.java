package org.hawksoft.j21.examples;

// Topic E: Inheritance, polymorphism, and type casting

public class InheritanceDemo {
    public static void main(String[] args) {
        // Demonstrate inheritance and method overriding
        System.out.println("=== Inheritance and Method Overriding ===");
        AnimalInheritance animal = new AnimalInheritance("Generic Animal");
        DogInheritance dog = new DogInheritance("Rex", "German Shepherd");

        animal.makeSound();  // Animal sound
        dog.makeSound();     // Woof!

        animal.eat();        // Generic Animal is eating
        dog.eat();           // Rex the German Shepherd is eating dog food
        dog.fetch();         // Rex is fetching

        System.out.println("\nDemonstrate static method hiding:");
        System.out.println("animal is friendly? " + animal.isFriendly());
        System.out.println("dog is friendly? " + dog.isFriendly());
        animal = dog;
        System.out.println("dog as animal is friendly? " + animal.isFriendly());

        // Demonstrate abstract classes
        System.out.println("\n=== Abstract Classes ===");
        // Shape shape = new Shape();  // Cannot instantiate abstract class
        Circle circle = new Circle(5.0);
        circle.display();    // Area: 78.53981633974483

        // Demonstrate sealed classes (Java 17+)
        System.out.println("\n=== Sealed Classes ===");
        Vehicle car = new Car("ABC123");
        Vehicle truck = new Truck("XYZ789");
        Vehicle motorcycle = new Motorcycle("MNO456");

        System.out.println("Created vehicles with registration numbers:");
        System.out.println("Car: " + car.registrationNumber);
        System.out.println("Truck: " + truck.registrationNumber);
        System.out.println("Motorcycle: " + motorcycle.registrationNumber);

        // Demonstrate polymorphism and type casting
        System.out.println("\n=== Polymorphism and Type Casting ===");
        PolymorphismDemo polyDemo = new PolymorphismDemo();
        polyDemo.demo();

        // Demonstrate instanceof operator and pattern matching
        System.out.println("\n=== instanceof and Pattern Matching ===");
        AnimalInheritance someAnimal = new DogInheritance("Buddy", "Labrador");

        // Traditional instanceof and casting
        if (someAnimal instanceof DogInheritance) {
            DogInheritance someDog = (DogInheritance) someAnimal;
            someDog.fetch();
        }

        // Pattern matching with instanceof (Java 16+)
        if (someAnimal instanceof DogInheritance someDog) {
            someDog.fetch();  // No explicit cast needed
        }
    }
}

// Base class
class AnimalInheritance {
    protected String name;

    public static boolean isFriendly() { return false; }

    public AnimalInheritance(String name) {
        this.name = name;
    }

    public void makeSound() {
        System.out.println("Animal sound");
    }

    // Method to be overridden
    public void eat() {
        System.out.println(name + " is eating");
    }
}

// Derived class
class DogInheritance extends AnimalInheritance {
    private String breed;

    public DogInheritance(String name, String breed) {
        super(name);  // Call to parent constructor
        this.breed = breed;
    }

    public static boolean isFriendly() { return true; }

    // Method overriding
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }

    @Override
    public void eat() {
        System.out.println(name + " the " + breed + " is eating dog food");
    }

    // Dog-specific method
    public void fetch() {
        System.out.println(name + " is fetching");
    }
}

// Abstract class example
abstract class Shape {
    // Abstract method - must be implemented by subclasses
    public abstract double calculateArea();

    // Concrete method
    public void display() {
        System.out.println("Area: " + calculateArea());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Sealed class example (Java 17+)
sealed class Vehicle permits Car, Truck, Motorcycle {
    protected String registrationNumber;

    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

final class Car extends Vehicle {
    public Car(String registrationNumber) {
        super(registrationNumber);
    }
}

final class Truck extends Vehicle {
    public Truck(String registrationNumber) {
        super(registrationNumber);
    }
}

non-sealed class Motorcycle extends Vehicle {
    public Motorcycle(String registrationNumber) {
        super(registrationNumber);
    }
}

// Polymorphism and type casting example
class PolymorphismDemo {
    public void demo() {
        // Polymorphism - reference type vs object type
        AnimalInheritance animal1 = new AnimalInheritance("Generic Animal");
        AnimalInheritance animal2 = new DogInheritance("Rex", "German Shepherd");  // Dog object with Animal reference

        animal1.makeSound();  // Calls Animal.makeSound()
        animal2.makeSound();  // Calls Dog.makeSound() - polymorphism in action

        // Type casting
        // animal2.fetch();  // Error: Animal reference doesn't know about fetch()

        // Explicit downcast
        if (animal2 instanceof DogInheritance) {
            DogInheritance dog = (DogInheritance) animal2;  // Downcast from Animal to Dog
            dog.fetch();  // Now we can call Dog-specific methods
        }

        // Unsafe casting can cause ClassCastException
        try {
            DogInheritance dog = (DogInheritance) animal1;  // Will throw ClassCastException
            dog.fetch();
        } catch (ClassCastException e) {
            System.out.println("Cannot cast AnimalInheritance to DogInheritance: " + e.getMessage());
        }
    }
}
