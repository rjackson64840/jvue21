package org.hawksoft.j21.examples;

import java.util.concurrent.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Demonstrates different types of ExecutorService in Java.
 * This example covers various executor types, task submission methods, and proper shutdown techniques.
 */
public class ExecutorServiceDemo {
    public static void main(String[] args) {
        // Different types of ExecutorService

        // 1. Fixed thread pool - limited number of threads
        ExecutorService fixedPool = Executors.newFixedThreadPool(4);
        System.out.println("Fixed thread pool created with 4 threads");

        // 2. Cached thread pool - creates new threads as needed, reuses idle threads
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        System.out.println("Cached thread pool created");

        // 3. Single thread executor - only one thread, tasks execute sequentially
        ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();
        System.out.println("Single thread executor created");

        // 4. Scheduled executor - for delayed or periodic tasks
        ScheduledExecutorService scheduledPool = Executors.newScheduledThreadPool(2);
        System.out.println("Scheduled thread pool created with 2 threads");

        // 5. Work stealing pool - maintains enough threads to support the given parallelism level
        ExecutorService workStealingPool = Executors.newWorkStealingPool();
        System.out.println("Work stealing pool created with parallelism level: " + 
                          Runtime.getRuntime().availableProcessors());

        // 6. Virtual thread per task executor (Java 21+)
        ExecutorService virtualThreadExecutor = Executors.newVirtualThreadPerTaskExecutor();
        System.out.println("Virtual thread per task executor created");

        try {
            // Using a fixed thread pool
            System.out.println("\nUsing fixed thread pool:");

            // Submit multiple tasks
            List<Future<String>> results = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                final int taskId = i;
                results.add(fixedPool.submit(() -> {
                    System.out.println("Task " + taskId + " executing in thread: " + 
                                      Thread.currentThread().getName());
                    Thread.sleep(100);
                    return "Result from task " + taskId;
                }));
            }

            // Get results
            for (Future<String> result : results) {
                System.out.println(result.get());
            }

            // Execute a task (no result)
            fixedPool.execute(() -> {
                System.out.println("Task executed with execute() method in thread: " + 
                                  Thread.currentThread().getName());
            });

            // Submit a Runnable (returns a Future<Void>)
            Future<?> futureFromRunnable = fixedPool.submit(() -> {
                System.out.println("Runnable task submitted with submit() method");
            });
            futureFromRunnable.get(); // Wait for completion

            // invokeAll - execute a collection of tasks and wait for all to complete
            List<Callable<String>> tasks = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                final int taskId = i;
                tasks.add(() -> "Result from invokeAll task " + taskId);
            }

            List<Future<String>> invokeAllResults = fixedPool.invokeAll(tasks);
            System.out.println("\ninvokeAll results:");
            for (Future<String> future : invokeAllResults) {
                System.out.println(future.get());
            }

            // invokeAny - execute a collection of tasks and return the result of one that completes successfully
            List<Callable<String>> competingTasks = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                final int taskId = i;
                final int sleepTime = 100 * (5 - i); // Tasks complete in reverse order
                competingTasks.add(() -> {
                    Thread.sleep(sleepTime);
                    return "Result from invokeAny task " + taskId + " (slept for " + sleepTime + "ms)";
                });
            }

            String invokeAnyResult = fixedPool.invokeAny(competingTasks);
            System.out.println("\ninvokeAny result: " + invokeAnyResult);

            // Using a scheduled executor
            System.out.println("\nUsing scheduled executor:");

            // Schedule a task to run after a delay
            ScheduledFuture<?> scheduledTask = scheduledPool.schedule(
                () -> System.out.println("Scheduled task executed after delay"),
                1, TimeUnit.SECONDS
            );

            // Wait for the scheduled task to complete
            scheduledTask.get();

            // Schedule a task to run periodically
            ScheduledFuture<?> periodicTask = scheduledPool.scheduleAtFixedRate(
                () -> System.out.println("Periodic task executed at " + System.currentTimeMillis()),
                0, 500, TimeUnit.MILLISECONDS
            );

            // Let the periodic task run a few times
            Thread.sleep(2000);

            // Cancel the periodic task
            periodicTask.cancel(false);
            System.out.println("Periodic task cancelled");

            // Schedule with fixed delay (period starts after task completes)
            ScheduledFuture<?> fixedDelayTask = scheduledPool.scheduleWithFixedDelay(
                () -> {
                    System.out.println("Fixed delay task executed");
                    try {
                        Thread.sleep(100); // Simulate work
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                },
                0, 500, TimeUnit.MILLISECONDS
            );

            // Let the fixed delay task run a few times
            Thread.sleep(2000);

            // Cancel the fixed delay task
            fixedDelayTask.cancel(false);
            System.out.println("Fixed delay task cancelled");

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            // Shutdown all executors
            System.out.println("\nShutting down executors");

            shutdownExecutor(fixedPool, "Fixed thread pool");
            shutdownExecutor(cachedPool, "Cached thread pool");
            shutdownExecutor(singleThreadExecutor, "Single thread executor");
            shutdownExecutor(scheduledPool, "Scheduled thread pool");
            shutdownExecutor(workStealingPool, "Work stealing pool");
            shutdownExecutor(virtualThreadExecutor, "Virtual thread executor");
        }
    }

    private static void shutdownExecutor(ExecutorService executor, String name) {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                List<Runnable> unfinishedTasks = executor.shutdownNow();
                System.out.println(name + " shutdown now. " + 
                                  unfinishedTasks.size() + " tasks were not executed");
            } else {
                System.out.println(name + " shutdown complete");
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}