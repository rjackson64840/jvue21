package org.hawksoft.j21.examples;

// Topic G: Enum types with fields, methods, and constructors

public class EnumDemo {
    public static void main(String[] args) {
        // Demonstrate simple enum
        System.out.println("=== Simple Enum ===");
        Day today = Day.WEDNESDAY;
        System.out.println("Today is: " + today);
        
        // Switch with enum
        switch (today) {
            case MONDAY:
            case TUESDAY:
            case WEDNESDAY:
            case THURSDAY:
            case FRIDAY:
                System.out.println("It's a weekday");
                break;
            case SATURDAY:
            case SUNDAY:
                System.out.println("It's the weekend");
                break;
        }
        
        // Enum with fields, constructor, and methods
        System.out.println("\n=== Enum with Fields, Constructor, and Methods ===");
        for (Planet planet : Planet.values()) {
            System.out.printf("%s: Mass=%.2e kg, Radius=%.2e m, Surface Gravity=%.2f m/s²%n",
                    planet.name(), planet.mass(), planet.radius(), planet.surfaceGravity());
        }
        
        // Calculate weight on different planets
        double earthWeight = 75.0;  // kg
        double mass = earthWeight / Planet.EARTH.surfaceGravity();
        System.out.println("\nA person weighing " + earthWeight + " kg on Earth would weigh:");
        for (Planet planet : Planet.values()) {
            System.out.printf("%.2f kg on %s%n", planet.surfaceWeight(mass), planet);
        }
        
        // Enum with abstract methods
        System.out.println("\n=== Enum with Abstract Methods ===");
        for (Operation op : Operation.values()) {
            System.out.printf("%d %s %d = %.2f%n", 10, op, 5, op.apply(10, 5));
        }
        
        // Enum with static methods and fields
        System.out.println("\n=== Enum with Static Methods and Fields ===");
        System.out.println("Number of seasons: " + Season.COUNT);
        Season.printAllSeasons();
    }
}

// Simple enum
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

// Enum with fields, constructor, and methods
enum Planet {
    MERCURY(3.303e+23, 2.4397e6),
    VENUS(4.869e+24, 6.0518e6),
    EARTH(5.976e+24, 6.37814e6),
    MARS(6.421e+23, 3.3972e6),
    JUPITER(1.9e+27, 7.1492e7),
    SATURN(5.688e+26, 6.0268e7),
    URANUS(8.686e+25, 2.5559e7),
    NEPTUNE(1.024e+26, 2.4746e7);

    private final double mass;   // in kilograms
    private final double radius; // in meters
    
    // Universal gravitational constant in m³/(kg·s²)
    private static final double G = 6.67300E-11;
    
    // Constructor
    Planet(double mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }
    
    // Getters
    public double mass() { return mass; }
    public double radius() { return radius; }
    
    // Calculate surface gravity
    public double surfaceGravity() {
        return G * mass / (radius * radius);
    }
    
    // Calculate weight on this planet
    public double surfaceWeight(double otherMass) {
        return otherMass * surfaceGravity();
    }
}

// Enum with abstract methods
enum Operation {
    PLUS("+") {
        public double apply(double x, double y) { return x + y; }
    },
    MINUS("-") {
        public double apply(double x, double y) { return x - y; }
    },
    TIMES("*") {
        public double apply(double x, double y) { return x * y; }
    },
    DIVIDE("/") {
        public double apply(double x, double y) { return x / y; }
    };
    
    private final String symbol;
    
    Operation(String symbol) {
        this.symbol = symbol;
    }
    
    @Override
    public String toString() {
        return symbol;
    }
    
    // Abstract method that each enum constant must implement
    public abstract double apply(double x, double y);
}

// Enum with static methods and fields
enum Season {
    WINTER, SPRING, SUMMER, FALL;
    
    // Static field
    public static final int COUNT = values().length;
    
    // Static method
    public static void printAllSeasons() {
        System.out.println("Seasons:");
        for (Season season : values()) {
            System.out.println("- " + season);
        }
    }
}