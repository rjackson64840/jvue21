package org.hawksoft.j21.examples;

// Topic B: Virtual threads

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiFunction;
import java.util.stream.IntStream;

/**
 * Comprehensive demonstration of Virtual Threads in Java 21
 * Covers creation, usage patterns, best practices, and common gotchas
 */
public class VirtualThreadDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Virtual Threads Comprehensive Demo ===");

        // Basic virtual thread creation and usage
        demonstrateBasicVirtualThreads();

        // Virtual thread executors and structured concurrency
        demonstrateExecutors();

        // Performance comparison with platform threads
        comparePerformance();

        // Thread locals with virtual threads
        demonstrateThreadLocals();

        // Pinning issues with synchronized blocks
        demonstratePinning();

        // Best practices and common gotchas
        demonstrateGotchas();
    }

    private static void demonstrateBasicVirtualThreads() throws Exception {
        System.out.println("\n=== Basic Virtual Thread Creation and Usage ===");

        // Method 1: Using Thread.ofVirtual().start()
        Thread vt1 = Thread.ofVirtual().name("vt-direct").start(() -> {
            System.out.println("Running in virtual thread: " + Thread.currentThread());
        });
        vt1.join(); // Wait for completion

        // Method 2: Using Thread.ofVirtual().unstarted() then start()
        Thread vt2 = Thread.ofVirtual().name("vt-unstarted").unstarted(() -> {
            System.out.println("Second virtual thread: " + Thread.currentThread());
        });
        vt2.start();
        vt2.join();

        // Method 3: Using a ThreadFactory
        ThreadFactory vtFactory = Thread.ofVirtual().name("worker-", 0).factory();
        Thread vt3 = vtFactory.newThread(() -> {
            System.out.println("Factory-created virtual thread: " + Thread.currentThread());
        });
        vt3.start();
        vt3.join();

        // Method 4: Using Thread.startVirtualThread() (shorthand)
        Thread vt4 = Thread.startVirtualThread(() -> {
            System.out.println("Started with shorthand method: " + Thread.currentThread());
        });
        vt4.join();

        // Checking thread properties
        Thread vt = Thread.ofVirtual().unstarted(() -> {});
        System.out.println("\nVirtual thread properties:");
        System.out.println("Is virtual: " + vt.isVirtual());
        System.out.println("Is daemon: " + vt.isDaemon()); // Virtual threads are daemon by default
        System.out.println("Priority: " + vt.getPriority()); // Always NORM_PRIORITY

        try {
            vt.setPriority(Thread.MAX_PRIORITY);
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot change priority: " + e.getMessage());
        }

        try {
            ThreadGroup group = new ThreadGroup("test-group");
            // Virtual threads don't support thread groups
            System.out.println("Virtual threads don't support thread groups");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot set thread group: " + e.getMessage());
        }
    }

    private static void demonstrateExecutors() throws Exception {
        System.out.println("\n=== Virtual Thread Executors ===");

        // Virtual thread per task executor
        System.out.println("\nVirtual thread per task executor:");
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            // Submit multiple tasks
            List<Future<String>> futures = new ArrayList<>();

            for (int i = 0; i < 5; i++) {
                final int taskId = i;
                futures.add(executor.submit(() -> {
                    Thread.sleep(100); // Simulate I/O
                    return "Task " + taskId + " completed by " + Thread.currentThread();
                }));
            }

            // Get results
            for (Future<String> future : futures) {
                System.out.println(future.get());
            }
        } // Executor auto-closes here

        // Structured concurrency (Java 21 preview feature)
        System.out.println("\nStructured concurrency with ExecutorService:");
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            // Submit tasks and wait for all to complete
            List<Future<?>> tasks = new ArrayList<>();

            for (int i = 0; i < 3; i++) {
                final int id = i;
                tasks.add(executor.submit(() -> {
                    Thread.sleep(100 * id);
                    System.out.println("Structured task " + id + " completed");
                    return null;
                }));
            }

            // Wait for all tasks to complete
            for (Future<?> task : tasks) {
                task.get();
            }

            System.out.println("All structured tasks completed");
        }
    }

    private static void comparePerformance() throws Exception {
        System.out.println("\n=== Performance Comparison ===");

        final int TASKS = 10_000;
        final int PLATFORM_POOL_SIZE = 200;
        final long TASK_SLEEP_MS = 10;

        // Function to run tasks with given executor
        record ExecutionResult(long timeMs, String executorType) {}

        // BiFunction to run tasks with a specific executor and type
        BiFunction<ExecutorService, String, ExecutionResult> runTasks = (executor, type) -> {
            try {
                Instant start = Instant.now();

                // Submit tasks that simulate I/O-bound work
                List<Future<?>> futures = new ArrayList<>();
                for (int i = 0; i < TASKS; i++) {
                    futures.add(executor.submit(() -> {
                        Thread.sleep(TASK_SLEEP_MS);
                        return null;
                    }));
                }

                // Wait for all tasks to complete
                for (Future<?> future : futures) {
                    future.get();
                }

                long timeMs = Duration.between(start, Instant.now()).toMillis();
                return new ExecutionResult(timeMs, type);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };

        // Run with platform threads
        ExecutionResult platformResult;
        try (var executor = Executors.newFixedThreadPool(PLATFORM_POOL_SIZE)) {
            platformResult = runTasks.apply(executor, "Platform threads");
        }

        // Run with virtual threads
        ExecutionResult virtualResult;
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            virtualResult = runTasks.apply(executor, "Virtual threads");
        }

        // Display results
        System.out.println(platformResult.executorType() + " time: " + platformResult.timeMs() + " ms");
        System.out.println(virtualResult.executorType() + " time: " + virtualResult.timeMs() + " ms");
        System.out.println("Improvement factor: " + (double)platformResult.timeMs() / virtualResult.timeMs() + "x");

        System.out.println("\nKey takeaways:");
        System.out.println("- Virtual threads excel at I/O-bound tasks with many concurrent operations");
        System.out.println("- Platform threads are limited by OS resources (typically a few thousand)");
        System.out.println("- Virtual threads can scale to millions with minimal overhead");
        System.out.println("- For CPU-bound tasks, platform threads may still be more efficient");
    }

    private static void demonstrateThreadLocals() throws Exception {
        System.out.println("\n=== Thread Locals with Virtual Threads ===");

        // Regular ThreadLocal
        ThreadLocal<String> threadLocal = new ThreadLocal<>();

        // InheritableThreadLocal
        InheritableThreadLocal<String> inheritableThreadLocal = new InheritableThreadLocal<>();

        // Set values in main thread
        threadLocal.set("Main thread value");
        inheritableThreadLocal.set("Inheritable main thread value");

        // Check in virtual thread
        Thread vt = Thread.ofVirtual().start(() -> {
            System.out.println("Regular ThreadLocal in virtual thread: " + threadLocal.get());
            System.out.println("InheritableThreadLocal in virtual thread: " + inheritableThreadLocal.get());

            // Set new value in virtual thread
            threadLocal.set("Virtual thread value");

            // Create child virtual thread
            try {
                Thread childVt = Thread.ofVirtual().start(() -> {
                    System.out.println("Regular ThreadLocal in child virtual thread: " + threadLocal.get());
                    System.out.println("InheritableThreadLocal in child virtual thread: " + inheritableThreadLocal.get());
                });
                childVt.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        vt.join();

        System.out.println("\nGotchas with ThreadLocal and virtual threads:");
        System.out.println("- ThreadLocals can cause memory leaks if not properly managed");
        System.out.println("- With millions of virtual threads, ThreadLocal overhead multiplies");
        System.out.println("- Best practice: use ThreadLocal.remove() when done");
        System.out.println("- Consider alternatives like explicit context passing for virtual threads");

        // Demonstrate memory leak potential with many threads
        System.out.println("\nCreating many virtual threads with ThreadLocals (demonstration only):");
        AtomicInteger counter = new AtomicInteger();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100; i++) {
                executor.submit(() -> {
                    // Each thread gets its own ThreadLocal instance
                    ThreadLocal<byte[]> leakyThreadLocal = new ThreadLocal<>();
                    // Allocate a moderately sized array (not too big to crash the demo)
                    leakyThreadLocal.set(new byte[1024 * 10]); // 10KB

                    int count = counter.incrementAndGet();
                    if (count % 25 == 0) {
                        System.out.println("Created " + count + " virtual threads with ThreadLocals");
                    }

                    // Simulate work
                    Thread.sleep(50);

                    // Proper cleanup (comment this out to demonstrate the leak)
                    leakyThreadLocal.remove();

                    return null;
                });
            }
        }

        System.out.println("ThreadLocal demo completed");
    }

    private static void demonstratePinning() throws Exception {
        System.out.println("\n=== Thread Pinning with Synchronized Blocks ===");

        // Object for synchronized blocks
        final Object lock = new Object();

        // Alternative using ReentrantLock
        final Lock reentrantLock = new ReentrantLock();

        // Counter for demonstration
        final AtomicInteger atomicCounter = new AtomicInteger();

        System.out.println("Running tasks with synchronized blocks (causes pinning):");
        Instant syncStart = Instant.now();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100; i++) {
                executor.submit(() -> {
                    // This synchronized block will cause the virtual thread to be pinned
                    // to its carrier thread while the lock is held
                    synchronized (lock) {
                        // Simulate some work inside the synchronized block
                        Thread.sleep(10);
                        atomicCounter.incrementAndGet();
                    }
                    return null;
                });
            }
        }

        long syncTime = Duration.between(syncStart, Instant.now()).toMillis();
        System.out.println("Synchronized blocks time: " + syncTime + " ms");

        // Reset counter
        atomicCounter.set(0);

        System.out.println("\nRunning tasks with ReentrantLock (avoids pinning):");
        Instant lockStart = Instant.now();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100; i++) {
                executor.submit(() -> {
                    // ReentrantLock doesn't cause pinning
                    reentrantLock.lock();
                    try {
                        // Same work as in synchronized block
                        Thread.sleep(10);
                        atomicCounter.incrementAndGet();
                    } finally {
                        reentrantLock.unlock();
                    }
                    return null;
                });
            }
        }

        long lockTime = Duration.between(lockStart, Instant.now()).toMillis();
        System.out.println("ReentrantLock time: " + lockTime + " ms");

        System.out.println("\nPinning gotchas and best practices:");
        System.out.println("- Virtual threads are temporarily bound to carrier threads during pinning");
        System.out.println("- Pinning occurs with: synchronized blocks/methods, native methods, etc.");
        System.out.println("- Pinning defeats the purpose of virtual threads by limiting concurrency");
        System.out.println("- Prefer java.util.concurrent locks over synchronized for virtual threads");
        System.out.println("- Keep synchronized blocks short and avoid blocking I/O inside them");
    }

    private static void demonstrateGotchas() throws Exception {
        System.out.println("\n=== Best Practices and Common Gotchas ===");

        // GOTCHA 1: CPU-intensive tasks
        System.out.println("\nGOTCHA 1: CPU-intensive tasks");
        System.out.println("Virtual threads share the same CPU cores as platform threads.");
        System.out.println("For CPU-bound tasks, virtual threads offer no advantage over platform threads.");
        System.out.println("Best practice: Use virtual threads for I/O-bound tasks, platform threads for CPU-bound tasks.");

        // GOTCHA 2: Thread interruption
        System.out.println("\nGOTCHA 2: Thread interruption");

        Thread vt = Thread.ofVirtual().start(() -> {
            try {
                System.out.println("Virtual thread sleeping...");
                Thread.sleep(10000); // Sleep for 10 seconds
                System.out.println("This should not print if interrupted properly");
            } catch (InterruptedException e) {
                System.out.println("Virtual thread was interrupted!");
                // IMPORTANT: Reset the interrupt status if needed
                // Thread.currentThread().interrupt();
            }
        });

        // Interrupt the thread after a short delay
        Thread.sleep(100);
        System.out.println("Interrupting virtual thread...");
        vt.interrupt();
        vt.join();

        // GOTCHA 3: Deadlocks still possible
        System.out.println("\nGOTCHA 3: Deadlocks still possible");
        System.out.println("Virtual threads don't prevent deadlocks.");
        System.out.println("Best practice: Use structured concurrency and higher-level abstractions.");

        // GOTCHA 4: Thread.stop() and other deprecated methods
        System.out.println("\nGOTCHA 4: Deprecated thread methods");
        System.out.println("Methods like Thread.stop(), Thread.suspend(), Thread.resume() are still deprecated.");
        System.out.println("They're unsafe for both platform and virtual threads.");

        // GOTCHA 5: Monitoring and debugging
        System.out.println("\nGOTCHA 5: Monitoring and debugging");
        System.out.println("Traditional tools may not work well with millions of virtual threads.");
        System.out.println("JDK tools like jcmd, jstack have been updated to handle virtual threads.");
        System.out.println("Use -Djdk.virtualThreadScheduler.showStacks=true for debugging.");

        // GOTCHA 6: Compatibility with existing code
        System.out.println("\nGOTCHA 6: Compatibility issues");
        System.out.println("Code that assumes 1:1 mapping between Java threads and OS threads may break.");
        System.out.println("Libraries using ThreadLocal extensively may cause memory issues.");
        System.out.println("Best practice: Test thoroughly when migrating to virtual threads.");

        System.out.println("\nVirtual threads summary:");
        System.out.println("- Lightweight threads managed by the JVM, not the OS");
        System.out.println("- Perfect for I/O-bound applications with high concurrency");
        System.out.println("- Can scale to millions of concurrent tasks");
        System.out.println("- Avoid: pinning, excessive ThreadLocals, CPU-intensive work");
        System.out.println("- Prefer: structured concurrency, explicit context passing, non-blocking I/O");
    }
}
