package org.hawksoft.j21.examples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import static java.util.stream.Collectors.*;

/**
 * Demonstrates advanced stream operations and collectors in Java.
 * This example covers various collectors, grouping, partitioning, and custom collectors.
 */
public class AdvancedStreamDemo {
    public static void main(String[] args) {
        List<AdvancedPerson> people = Arrays.asList(
            new AdvancedPerson("John", 28, "USA", "Developer"),
            new AdvancedPerson("Alice", 32, "UK", "Manager"),
            new AdvancedPerson("Bob", 24, "USA", "Developer"),
            new AdvancedPerson("Charlie", 45, "Canada", "Architect"),
            new AdvancedPerson("David", 36, "UK", "Manager"),
            new AdvancedPerson("Eve", 22, "USA", "Designer")
        );

        // Basic collectors

        // toList, toSet, toCollection
        List<String> namesList = people.stream()
            .map(AdvancedPerson::getName)
            .collect(toList());

        Set<String> namesSet = people.stream()
            .map(AdvancedPerson::getName)
            .collect(toSet());

        LinkedList<String> namesLinkedList = people.stream()
            .map(AdvancedPerson::getName)
            .collect(toCollection(LinkedList::new));

        System.out.println("Names list: " + namesList);
        System.out.println("Names set: " + namesSet);
        System.out.println("Names linked list size: " + namesLinkedList.size());

        // joining
        String allNames = people.stream()
            .map(AdvancedPerson::getName)
            .collect(joining(", "));

        String allNamesFormatted = people.stream()
            .map(AdvancedPerson::getName)
            .collect(joining(", ", "Names: [", "]"));

        System.out.println("All names: " + allNames);
        System.out.println(allNamesFormatted);

        // counting
        long count = people.stream()
            .collect(counting());
        System.out.println("Number of people: " + count);

        // summingInt, averagingInt, etc.
        int totalAge = people.stream()
            .collect(summingInt(AdvancedPerson::getAge));

        double averageAge = people.stream()
            .collect(averagingInt(AdvancedPerson::getAge));

        System.out.println("Total age: " + totalAge);
        System.out.println("Average age: " + averageAge);

        // minBy, maxBy
        Optional<AdvancedPerson> oldest = people.stream()
            .collect(maxBy(Comparator.comparing(AdvancedPerson::getAge)));

        Optional<AdvancedPerson> youngest = people.stream()
            .collect(minBy(Comparator.comparing(AdvancedPerson::getAge)));

        System.out.println("Oldest person: " + oldest.map(AdvancedPerson::getName).orElse("None"));
        System.out.println("Youngest person: " + youngest.map(AdvancedPerson::getName).orElse("None"));

        // summarizingInt
        IntSummaryStatistics ageStats = people.stream()
            .collect(summarizingInt(AdvancedPerson::getAge));

        System.out.println("Age statistics: " + ageStats);
        System.out.println("Min age: " + ageStats.getMin());
        System.out.println("Max age: " + ageStats.getMax());
        System.out.println("Average age: " + ageStats.getAverage());
        System.out.println("Sum of ages: " + ageStats.getSum());
        System.out.println("Count: " + ageStats.getCount());

        // Grouping and partitioning

        // groupingBy - simple
        Map<String, List<AdvancedPerson>> peopleByCountry = people.stream()
            .collect(groupingBy(AdvancedPerson::getCountry));

        System.out.println("\nPeople by country:");
        peopleByCountry.forEach((country, peopleList) -> {
            System.out.println(country + ": " + 
                peopleList.stream().map(AdvancedPerson::getName).collect(joining(", ")));
        });

        // groupingBy with downstream collector
        Map<String, Long> countByCountry = people.stream()
            .collect(groupingBy(AdvancedPerson::getCountry, counting()));

        System.out.println("\nCount by country:");
        countByCountry.forEach((country, countValue) -> 
            System.out.println(country + ": " + countValue));

        // groupingBy with multi-level grouping
        Map<String, Map<String, List<AdvancedPerson>>> peopleByCountryAndJob = people.stream()
            .collect(groupingBy(AdvancedPerson::getCountry, 
                     groupingBy(AdvancedPerson::getJob)));

        System.out.println("\nPeople by country and job:");
        peopleByCountryAndJob.forEach((country, jobMap) -> {
            System.out.println(country + ":");
            jobMap.forEach((job, peopleList) -> {
                System.out.println("  " + job + ": " + 
                    peopleList.stream().map(AdvancedPerson::getName).collect(joining(", ")));
            });
        });

        // partitioningBy - splits into two groups based on predicate
        Map<Boolean, List<AdvancedPerson>> partitionedByAge = people.stream()
            .collect(partitioningBy(p -> p.getAge() > 30));

        System.out.println("\nPeople older than 30:");
        partitionedByAge.get(true).forEach(p -> 
            System.out.println(p.getName() + " (" + p.getAge() + ")"));

        System.out.println("\nPeople 30 or younger:");
        partitionedByAge.get(false).forEach(p -> 
            System.out.println(p.getName() + " (" + p.getAge() + ")"));

        // mapping - transforms elements before collecting
        Map<String, Set<Integer>> agesByCountry = people.stream()
            .collect(groupingBy(AdvancedPerson::getCountry, 
                     mapping(AdvancedPerson::getAge, toSet())));

        System.out.println("\nAges by country:");
        agesByCountry.forEach((country, ages) -> 
            System.out.println(country + ": " + ages));

        // collectingAndThen - performs additional transformation
        String oldestPersonName = people.stream()
            .collect(collectingAndThen(
                maxBy(Comparator.comparing(AdvancedPerson::getAge)),
                optPerson -> optPerson.map(AdvancedPerson::getName).orElse("None")
            ));

        System.out.println("\nOldest person name: " + oldestPersonName);

        // toMap - creates a Map from stream elements
        Map<String, Integer> nameToAgeMap = people.stream()
            .collect(toMap(AdvancedPerson::getName, AdvancedPerson::getAge));

        System.out.println("\nName to age map:");
        nameToAgeMap.forEach((name, age) -> 
            System.out.println(name + ": " + age));
    }
}

/**
 * Person class for the advanced stream demo.
 */
class AdvancedPerson {
    private String name;
    private int age;
    private String country;
    private String job;

    public AdvancedPerson(String name, int age, String country, String job) {
        this.name = name;
        this.age = age;
        this.country = country;
        this.job = job;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCountry() { return country; }
    public String getJob() { return job; }

    @Override
    public String toString() {
        return name + " (" + age + ", " + country + ", " + job + ")";
    }
}