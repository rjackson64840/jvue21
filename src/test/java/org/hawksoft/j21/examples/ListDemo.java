package org.hawksoft.j21.examples;

import java.util.*;

/**
 * Demonstrates List collections in Java.
 * This example covers ArrayList, LinkedList, and common List operations.
 */
public class ListDemo {
    public static void main(String[] args) {
        // ArrayList - dynamic array implementation
        List<String> arrayList = new ArrayList<>();

        // Adding elements
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Cherry");

        // Adding at specific index
        arrayList.add(1, "Blueberry");

        // Accessing elements
        System.out.println("Element at index 0: " + arrayList.get(0));

        // Updating elements
        arrayList.set(0, "Apricot");

        // Removing elements
        arrayList.remove("Cherry");  // Remove by object
        arrayList.remove(0);         // Remove by index

        // Checking if list contains an element
        boolean containsBanana = arrayList.contains("Banana");
        System.out.println("Contains Banana? " + containsBanana);

        // Size of the list
        System.out.println("Size: " + arrayList.size());

        // Iterating through ArrayList
        System.out.println("ArrayList elements:");
        for (String fruit : arrayList) {
            System.out.println(fruit);
        }

        // LinkedList - doubly-linked list implementation
        List<String> linkedList = new LinkedList<>();
        linkedList.add("Dog");
        linkedList.add("Cat");
        linkedList.add("Bird");

        // LinkedList specific operations
        LinkedList<String> animals = (LinkedList<String>) linkedList;
        animals.addFirst("Lion");  // Add at the beginning
        animals.addLast("Tiger");  // Add at the end

        String first = animals.getFirst();  // Get first element
        String last = animals.getLast();    // Get last element

        animals.removeFirst();  // Remove first element
        animals.removeLast();   // Remove last element

        // Iterating through LinkedList
        System.out.println("\nLinkedList elements:");
        for (String animal : animals) {
            System.out.println(animal);
        }

        // Using Iterator
        System.out.println("\nUsing Iterator:");
        Iterator<String> iterator = animals.iterator();
        while (iterator.hasNext()) {
            String animal = iterator.next();
            System.out.println(animal);

            // Remove elements while iterating
            if (animal.equals("Cat")) {
                iterator.remove();
            }
        }

        // Using ListIterator (can move both forward and backward)
        System.out.println("\nUsing ListIterator:");
        ListIterator<String> listIterator = animals.listIterator();
        while (listIterator.hasNext()) {
            int index = listIterator.nextIndex();
            String animal = listIterator.next();
            System.out.println(index + ": " + animal);
        }

        // Sorting a list
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(2);
        numbers.add(8);
        numbers.add(1);

        Collections.sort(numbers);  // Natural ordering
        System.out.println("\nSorted numbers: " + numbers);

        // Custom sorting with Comparator
        List<Person> people = new ArrayList<>();
        people.add(new Person("John", 30));
        people.add(new Person("Alice", 25));
        people.add(new Person("Bob", 35));

        // Sort by age
        Collections.sort(people, Comparator.comparingInt(Person::getAge));
        System.out.println("\nPeople sorted by age:");
        for (Person person : people) {
            System.out.println(person);
        }

        // Sort by name
        Collections.sort(people, Comparator.comparing(Person::getName));
        System.out.println("\nPeople sorted by name:");
        for (Person person : people) {
            System.out.println(person);
        }
    }
}

// Helper class for demonstrating custom sorting
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}