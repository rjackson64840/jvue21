package org.hawksoft.j21.examples;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.*;

/**
 * Demonstrates parallel streams in Java.
 * This example compares sequential and parallel stream performance and shows best practices.
 */
public class ParallelStreamDemo {
    public static void main(String[] args) {
        // Creating a large list for demonstration
        List<Integer> numbers = IntStream.rangeClosed(1, 10_000_000)
            .boxed()
            .collect(Collectors.toList());

        // Sequential stream
        long startTime = System.nanoTime();

        long sequentialSum = numbers.stream()
            .filter(n -> n % 2 == 0)
            .mapToLong(Integer::longValue)
            .sum();

        long sequentialTime = System.nanoTime() - startTime;
        System.out.println("Sequential sum: " + sequentialSum);
        System.out.println("Sequential time: " + 
            TimeUnit.NANOSECONDS.toMillis(sequentialTime) + " ms");

        // Parallel stream
        startTime = System.nanoTime();

        long parallelSum = numbers.parallelStream()
            .filter(n -> n % 2 == 0)
            .mapToLong(Integer::longValue)
            .sum();

        long parallelTime = System.nanoTime() - startTime;
        System.out.println("Parallel sum: " + parallelSum);
        System.out.println("Parallel time: " + 
            TimeUnit.NANOSECONDS.toMillis(parallelTime) + " ms");

        // Converting sequential to parallel
        startTime = System.nanoTime();

        long convertedParallelSum = numbers.stream()
            .parallel() // Convert to parallel
            .filter(n -> n % 2 == 0)
            .mapToLong(Integer::longValue)
            .sum();

        long convertedTime = System.nanoTime() - startTime;
        System.out.println("Converted parallel sum: " + convertedParallelSum);
        System.out.println("Converted parallel time: " + 
            TimeUnit.NANOSECONDS.toMillis(convertedTime) + " ms");

        // Parallel stream with ordered operations
        startTime = System.nanoTime();

        List<Integer> orderedResult = numbers.parallelStream()
            .filter(n -> n % 100 == 0)
            .sorted() // Ordering operation - can be expensive in parallel
            .limit(10)
            .collect(Collectors.toList());

        long orderedTime = System.nanoTime() - startTime;
        System.out.println("Ordered result (first 10): " + orderedResult);
        System.out.println("Ordered operation time: " + 
            TimeUnit.NANOSECONDS.toMillis(orderedTime) + " ms");

        // Parallel stream with unordered operations
        startTime = System.nanoTime();

        List<Integer> unorderedResult = numbers.parallelStream()
            .filter(n -> n % 100 == 0)
            .unordered() // Explicitly unordered - can improve performance
            .limit(10)
            .collect(Collectors.toList());

        long unorderedTime = System.nanoTime() - startTime;
        System.out.println("Unordered result (any 10): " + unorderedResult);
        System.out.println("Unordered operation time: " + 
            TimeUnit.NANOSECONDS.toMillis(unorderedTime) + " ms");

        // Parallel reduction - associative operation
        startTime = System.nanoTime();

        int associativeSum = numbers.parallelStream()
            .reduce(0, Integer::sum); // Addition is associative

        long associativeTime = System.nanoTime() - startTime;
        System.out.println("Associative reduction sum: " + associativeSum);
        System.out.println("Associative reduction time: " + 
            TimeUnit.NANOSECONDS.toMillis(associativeTime) + " ms");

        // Parallel collection - thread-safe collector
        startTime = System.nanoTime();

        List<Integer> synchronizedList = numbers.parallelStream()
            .filter(n -> n % 100000 == 0)
            .collect(Collectors.toList()); // Collectors.toList() is thread-safe

        long synchronizedTime = System.nanoTime() - startTime;
        System.out.println("Synchronized collection size: " + synchronizedList.size());
        System.out.println("Synchronized collection time: " + 
            TimeUnit.NANOSECONDS.toMillis(synchronizedTime) + " ms");

        // Pitfalls of parallel streams

        // 1. Stateful operations
        List<Integer> statefulResult = new ArrayList<>();

        // BAD: Stateful lambda - not thread-safe
        // numbers.parallelStream().forEach(n -> {
        //     if (n % 100000 == 0) statefulResult.add(n);
        // });

        // GOOD: Use thread-safe collector instead
        List<Integer> threadSafeResult = numbers.parallelStream()
            .filter(n -> n % 100000 == 0)
            .collect(Collectors.toList());

        System.out.println("Thread-safe result size: " + threadSafeResult.size());

        // 2. Non-associative operations
        // BAD: String concatenation is not associative
        // String concat = numbers.parallelStream()
        //     .filter(n -> n % 100000 == 0)
        //     .reduce("", (s, i) -> s + i, (s1, s2) -> s1 + s2);

        // GOOD: Use StringJoiner or Collectors.joining()
        String goodConcat = numbers.parallelStream()
            .filter(n -> n % 100000 == 0)
            .map(String::valueOf)
            .collect(Collectors.joining(", "));

        System.out.println("Good concatenation result length: " + goodConcat.length());

        // When to use parallel streams:
        // 1. Large data sets
        // 2. Computationally intensive operations
        // 3. Independent operations (no shared state)
        // 4. Associative and stateless operations
        // 5. When you have enough cores to benefit from parallelism
    }
}