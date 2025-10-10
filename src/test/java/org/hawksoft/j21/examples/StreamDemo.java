package org.hawksoft.j21.examples;

import java.util.*;
import java.util.stream.*;

/**
 * Demonstrates stream creation and operations in Java.
 * This example covers creating streams from various sources and using intermediate and terminal operations.
 */
public class StreamDemo {
    public static void main(String[] args) {
        // Creating streams

        // From collection
        List<String> names = Arrays.asList("John", "Alice", "Bob", "Charlie", "David");
        Stream<String> streamFromCollection = names.stream();

        // From array
        String[] namesArray = {"John", "Alice", "Bob", "Charlie", "David"};
        Stream<String> streamFromArray = Arrays.stream(namesArray);

        // From static factory methods
        Stream<String> streamOfElements = Stream.of("John", "Alice", "Bob");
        Stream<Integer> infiniteStream = Stream.iterate(0, n -> n + 2); // Even numbers
        Stream<Double> randomStream = Stream.generate(Math::random);

        // From other sources
        IntStream intStream = IntStream.range(1, 5); // 1, 2, 3, 4
        LongStream longStream = LongStream.rangeClosed(1, 5); // 1, 2, 3, 4, 5
        DoubleStream doubleStream = DoubleStream.of(1.1, 2.2, 3.3);

        // Empty stream
        Stream<String> emptyStream = Stream.empty();

        // Intermediate operations (lazy)

        // filter - keeps elements that match the predicate
        List<String> filteredNames = names.stream()
            .filter(name -> name.length() > 4)
            .collect(Collectors.toList());
        System.out.println("Names longer than 4 chars: " + filteredNames);

        // map - transforms each element
        List<Integer> nameLengths = names.stream()
            .map(String::length)
            .collect(Collectors.toList());
        System.out.println("Name lengths: " + nameLengths);

        // flatMap - transforms and flattens
        List<List<Integer>> nestedList = Arrays.asList(
            Arrays.asList(1, 2, 3),
            Arrays.asList(4, 5, 6),
            Arrays.asList(7, 8, 9)
        );

        List<Integer> flattenedList = nestedList.stream()
            .flatMap(Collection::stream)
            .collect(Collectors.toList());
        System.out.println("Flattened list: " + flattenedList);

        // distinct - removes duplicates
        List<Integer> numbersWithDuplicates = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);
        List<Integer> distinctNumbers = numbersWithDuplicates.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Distinct numbers: " + distinctNumbers);

        // sorted - sorts elements
        List<String> sortedNames = names.stream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Sorted names: " + sortedNames);

        // Custom sorting
        List<String> sortedByLength = names.stream()
            .sorted(Comparator.comparing(String::length))
            .collect(Collectors.toList());
        System.out.println("Names sorted by length: " + sortedByLength);

        // peek - performs action on each element (useful for debugging)
        List<String> peekResult = names.stream()
            .filter(name -> name.length() > 4)
            .peek(name -> System.out.println("Filtered: " + name))
            .map(String::toUpperCase)
            .peek(name -> System.out.println("Mapped: " + name))
            .collect(Collectors.toList());

        // limit - truncates stream to specified size
        List<String> limitedNames = names.stream()
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("Limited to 3: " + limitedNames);

        // skip - discards first n elements
        List<String> skippedNames = names.stream()
            .skip(2)
            .collect(Collectors.toList());
        System.out.println("Skipped first 2: " + skippedNames);

        // Terminal operations (eager)

        // forEach - performs action on each element
        System.out.println("\nForEach example:");
        names.stream().forEach(System.out::println);

        // collect - gathers elements into a collection
        Set<String> namesSet = names.stream()
            .collect(Collectors.toSet());
        System.out.println("Names as set: " + namesSet);

        // reduce - reduces stream to a single value
        Optional<String> concatenated = names.stream()
            .reduce((a, b) -> a + ", " + b);
        System.out.println("Concatenated names: " + concatenated.orElse(""));

        // count - counts elements
        long count = names.stream()
            .filter(name -> name.startsWith("A"))
            .count();
        System.out.println("Names starting with A: " + count);

        // anyMatch, allMatch, noneMatch - check conditions
        boolean anyLongerThan4 = names.stream().anyMatch(name -> name.length() > 4);
        boolean allStartWithLetter = names.stream().allMatch(name -> Character.isLetter(name.charAt(0)));
        boolean noneEmpty = names.stream().noneMatch(String::isEmpty);

        System.out.println("Any names longer than 4 chars? " + anyLongerThan4);
        System.out.println("All names start with letter? " + allStartWithLetter);
        System.out.println("None of the names are empty? " + noneEmpty);

        // findFirst, findAny - find elements
        Optional<String> first = names.stream().findFirst();
        Optional<String> any = names.stream().findAny();

        System.out.println("First name: " + first.orElse("None"));
        System.out.println("Any name: " + any.orElse("None"));

        // min, max - find minimum or maximum
        Optional<String> shortest = names.stream()
            .min(Comparator.comparing(String::length));
        Optional<String> longest = names.stream()
            .max(Comparator.comparing(String::length));

        System.out.println("Shortest name: " + shortest.orElse("None"));
        System.out.println("Longest name: " + longest.orElse("None"));

        // toArray - convert to array
        String[] namesArray2 = names.stream().toArray(String[]::new);
        System.out.println("Array length: " + namesArray2.length);
    }
}