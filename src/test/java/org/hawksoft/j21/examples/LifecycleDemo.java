package org.hawksoft.j21.examples;

// Topic A: Object lifecycle and instantiation

// Object creation and lifecycle
public class LifecycleDemo {
    public static void main(String[] args) {
        // 1. Object creation
        PersonLifecycle person = new PersonLifecycle("John", 30);  // Constructor called

        // 2. Object usage
        person.setAge(31);  // Using the object
        System.out.println(person.getName() + " is " + person.getAge());

        // 3. Object reassignment
        PersonLifecycle anotherRef = person;  // Both variables reference the same object
        anotherRef.setAge(32);
        System.out.println(person.getAge());  // Prints 32

        // 4. Object eligible for garbage collection
        person = null;  // Original reference removed
        anotherRef = null;  // Second reference removed
        // Object is now eligible for garbage collection

        // 5. Force garbage collection (not recommended in production)
        System.gc();
    }
}

class PersonLifecycle {
    private String name;
    private int age;

    // Constructor
    public PersonLifecycle(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("PersonLifecycle object created");
    }

    // Getters and setters
    public String getName() { return name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    // Finalize method (deprecated in newer Java versions)
    @Override
    @SuppressWarnings("removal")
    protected void finalize() {
        System.out.println("PersonLifecycle object garbage collected");
    }
}
