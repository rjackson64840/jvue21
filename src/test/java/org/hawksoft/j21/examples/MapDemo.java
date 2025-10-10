package org.hawksoft.j21.examples;

import java.util.*;

/**
 * Demonstrates Map collections in Java.
 * This example covers HashMap, LinkedHashMap, TreeMap, and common Map operations.
 */
public class MapDemo {
    public static void main(String[] args) {
        // HashMap - unordered, allows null keys and values
        Map<String, Integer> hashMap = new HashMap<>();

        // Adding key-value pairs
        hashMap.put("John", 25);
        hashMap.put("Alice", 30);
        hashMap.put("Bob", 35);
        hashMap.put("John", 26);  // Overwrites previous value for "John"
        hashMap.put(null, 0);     // null key is allowed
        hashMap.put("Unknown", null);  // null value is allowed

        // Getting values by key
        int johnsAge = hashMap.get("John");  // 26
        System.out.println("John's age: " + johnsAge);

        // Check if map contains a key or value
        boolean containsAlice = hashMap.containsKey("Alice");
        boolean containsAge40 = hashMap.containsValue(40);
        System.out.println("Contains Alice? " + containsAlice);
        System.out.println("Contains age 40? " + containsAge40);

        // Size of the map
        System.out.println("HashMap size: " + hashMap.size());

        // Remove a key-value pair
        hashMap.remove("Bob");

        // Default value with getOrDefault
        int charlieAge = hashMap.getOrDefault("Charlie", -1);
        System.out.println("Charlie's age: " + charlieAge);  // -1 (default)

        // Iterating through HashMap
        System.out.println("\nHashMap entries:");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Iterating through keys
        System.out.println("\nHashMap keys:");
        for (String key : hashMap.keySet()) {
            System.out.println(key);
        }

        // Iterating through values
        System.out.println("\nHashMap values:");
        for (Integer value : hashMap.values()) {
            System.out.println(value);
        }

        // LinkedHashMap - maintains insertion order
        Map<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("USA", "Washington DC");
        linkedHashMap.put("UK", "London");
        linkedHashMap.put("India", "New Delhi");
        linkedHashMap.put("Japan", "Tokyo");

        // Iterating through LinkedHashMap (maintains insertion order)
        System.out.println("\nLinkedHashMap entries:");
        for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // TreeMap - sorted by keys, does not allow null keys
        Map<String, Double> treeMap = new TreeMap<>();
        treeMap.put("Zebra", 100.5);
        treeMap.put("Elephant", 500.0);
        treeMap.put("Lion", 200.0);
        treeMap.put("Tiger", 300.0);
        // treeMap.put(null, 0.0);  // Would throw NullPointerException

        // Iterating through TreeMap (sorted by keys)
        System.out.println("\nTreeMap entries (sorted by keys):");
        for (Map.Entry<String, Double> entry : treeMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // TreeMap with custom comparator
        Map<MapDemoPerson, String> personTreeMap = new TreeMap<>(Comparator.comparing(MapDemoPerson::getName));
        personTreeMap.put(new MapDemoPerson("John", 30), "Engineer");
        personTreeMap.put(new MapDemoPerson("Alice", 25), "Doctor");
        personTreeMap.put(new MapDemoPerson("Bob", 35), "Teacher");

        // Iterating through TreeMap with custom ordering
        System.out.println("\nTreeMap of people (sorted by name):");
        for (Map.Entry<MapDemoPerson, String> entry : personTreeMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Useful Map methods

        // putIfAbsent - only puts if key doesn't exist
        hashMap.putIfAbsent("David", 40);  // Adds David
        hashMap.putIfAbsent("John", 50);   // John already exists, so ignored

        // compute - compute a new value for a key
        hashMap.compute("John", (key, oldValue) -> oldValue + 5);  // John's age + 5

        // computeIfPresent - only compute if key exists
        hashMap.computeIfPresent("Alice", (key, oldValue) -> oldValue + 10);

        // computeIfAbsent - only compute if key doesn't exist
        hashMap.computeIfAbsent("Eve", key -> 22);

        // merge - merge the value with existing value
        hashMap.merge("John", 1, (oldValue, value) -> oldValue + value);  // John's age + 1

        System.out.println("\nAfter additional operations:");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

// Helper class for demonstrating custom sorting in TreeMap
class MapDemoPerson {
    private String name;
    private int age;

    public MapDemoPerson(String name, int age) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MapDemoPerson person = (MapDemoPerson) o;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}