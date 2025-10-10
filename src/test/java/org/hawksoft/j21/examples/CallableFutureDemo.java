package org.hawksoft.j21.examples;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.Random;

/**
 * Demonstrates Callable and Future in Java.
 * This example covers creating tasks that return results, handling futures, and using CompletableFuture.
 */
public class CallableFutureDemo {
    public static void main(String[] args) {
        // Creating an ExecutorService
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Callable that returns a result
        Callable<Integer> task = () -> {
            System.out.println("Executing task in thread: " + Thread.currentThread().getName());
            TimeUnit.MILLISECONDS.sleep(1000);
            return new Random().nextInt(100);
        };

        // Submit a single task and get a Future
        Future<Integer> future = executor.submit(task);

        System.out.println("Task submitted, doing other work...");

        try {
            // Check if task is done
            System.out.println("Is task done? " + future.isDone());

            // Get the result - blocks until the task completes
            Integer result = future.get();
            System.out.println("Task result: " + result);

            // Future.get with timeout
            Future<Integer> anotherFuture = executor.submit(task);
            try {
                Integer anotherResult = anotherFuture.get(500, TimeUnit.MILLISECONDS);
                System.out.println("Got result within timeout: " + anotherResult);
            } catch (TimeoutException e) {
                System.out.println("Task took too long, cancelling...");
                anotherFuture.cancel(true);
                System.out.println("Task cancelled: " + anotherFuture.isCancelled());
            }

            // Submit multiple tasks
            List<Future<String>> futures = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                final int taskId = i;
                futures.add(executor.submit(() -> {
                    TimeUnit.MILLISECONDS.sleep(100 * taskId);
                    return "Result from task " + taskId;
                }));
            }

            // Process results as they become available
            for (Future<String> f : futures) {
                try {
                    String result2 = f.get();
                    System.out.println(result2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            // CompletableFuture for asynchronous programming
            CompletableFuture<String> cf = CompletableFuture.supplyAsync(() -> {
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return "CompletableFuture result";
            }, executor);

            // Add a callback to be executed when the CompletableFuture completes
            cf.thenAccept(s -> System.out.println("Callback received: " + s));

            // Chain multiple operations
            CompletableFuture<String> chain = CompletableFuture
                .supplyAsync(() -> "Step 1", executor)
                .thenApply(s -> s + " -> Step 2")
                .thenApply(s -> s + " -> Step 3");

            System.out.println("Chained result: " + chain.get());

            // Combine two CompletableFutures
            CompletableFuture<String> cf1 = CompletableFuture.supplyAsync(() -> "First", executor);
            CompletableFuture<String> cf2 = CompletableFuture.supplyAsync(() -> "Second", executor);

            CompletableFuture<String> combined = cf1.thenCombine(cf2, (s1, s2) -> s1 + " + " + s2);
            System.out.println("Combined result: " + combined.get());

            // Handle exceptions
            CompletableFuture<String> withException = CompletableFuture.supplyAsync(() -> {
                if (true) throw new RuntimeException("Deliberate exception");
                return "This won't be returned";
            }, executor).exceptionally(ex -> "Recovered from: " + ex.getMessage());

            System.out.println(withException.get());

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            // Shutdown the executor
            executor.shutdown();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
            }
        }
    }
}