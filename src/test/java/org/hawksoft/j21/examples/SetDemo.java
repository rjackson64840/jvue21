package org.hawksoft.j21.examples;

import java.util.*;

/**
 * Demonstrates Set collections in Java.
 * This example covers HashSet, LinkedHashSet, TreeSet, and common Set operations.
 */
public class SetDemo {
    public static void main(String[] args) {
        // HashSet - unordered, allows null
        Set<String> hashSet = new HashSet<>();

        // Adding elements
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Cherry");
        hashSet.add("Apple");  // Duplicate - will be ignored
        hashSet.add(null);     // null is allowed

        // Size of the set
        System.out.println("HashSet size: " + hashSet.size());  // 4, not 5 (no duplicates)

        // Check if set contains an element
        boolean containsApple = hashSet.contains("Apple");
        System.out.println("Contains Apple? " + containsApple);

        // Remove an element
        hashSet.remove("Banana");

        // Iterating through HashSet (order is not guaranteed)
        System.out.println("HashSet elements:");
        for (String fruit : hashSet) {
            System.out.println(fruit);
        }

        // LinkedHashSet - maintains insertion order, allows null
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Dog");
        linkedHashSet.add("Cat");
        linkedHashSet.add("Bird");
        linkedHashSet.add("Dog");  // Duplicate - will be ignored

        // Iterating through LinkedHashSet (maintains insertion order)
        System.out.println("\nLinkedHashSet elements:");
        for (String animal : linkedHashSet) {
            System.out.println(animal);
        }

        // TreeSet - sorted, does not allow null
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Zebra");
        treeSet.add("Elephant");
        treeSet.add("Lion");
        treeSet.add("Tiger");
        // treeSet.add(null);  // Would throw NullPointerException

        // Iterating through TreeSet (natural ordering)
        System.out.println("\nTreeSet elements (sorted):");
        for (String animal : treeSet) {
            System.out.println(animal);
        }

        // TreeSet with custom comparator
        Set<SetDemoPerson> personTreeSet = new TreeSet<>(Comparator.comparingInt(SetDemoPerson::getAge));
        personTreeSet.add(new SetDemoPerson("John", 30));
        personTreeSet.add(new SetDemoPerson("Alice", 25));
        personTreeSet.add(new SetDemoPerson("Bob", 35));

        // Iterating through TreeSet with custom ordering
        System.out.println("\nTreeSet of people (sorted by age):");
        for (SetDemoPerson person : personTreeSet) {
            System.out.println(person);
        }

        // Set operations
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5, 6, 7));

        // Union
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("\nUnion: " + union);

        // Intersection
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);

        // Difference (set1 - set2)
        Set<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Difference (set1 - set2): " + difference);

        // Symmetric difference (elements in either set but not in both)
        Set<Integer> symmetricDifference = new HashSet<>(set1);
        symmetricDifference.addAll(set2);
        Set<Integer> temp = new HashSet<>(set1);
        temp.retainAll(set2);
        symmetricDifference.removeAll(temp);
        System.out.println("Symmetric Difference: " + symmetricDifference);
    }
}

// Helper class for demonstrating custom sorting
// Note: This is a duplicate of the Person class in ListDemo.java
class SetDemoPerson {
    private String name;
    private int age;

    public SetDemoPerson(String name, int age) {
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
