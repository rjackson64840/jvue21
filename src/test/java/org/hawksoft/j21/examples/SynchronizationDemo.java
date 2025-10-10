package org.hawksoft.j21.examples;

import java.util.concurrent.locks.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Demonstrates thread synchronization and locks in Java.
 * This example covers various synchronization mechanisms including synchronized methods/blocks,
 * explicit locks, read-write locks, stamped locks, and atomic variables.
 */
public class SynchronizationDemo {
    // Shared resources
    private int synchronizedCounter = 0;
    private int unsynchronizedCounter = 0;
    private final Object lockObject = new Object();

    // Using ReentrantLock
    private final Lock lock = new ReentrantLock();
    private int lockCounter = 0;

    // Using ReadWriteLock
    private final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private final Lock readLock = readWriteLock.readLock();
    private final Lock writeLock = readWriteLock.writeLock();
    private int readWriteCounter = 0;

    // Using StampedLock
    private final StampedLock stampedLock = new StampedLock();
    private int stampedCounter = 0;

    // Using Atomic variables
    private AtomicInteger atomicCounter = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        SynchronizationDemo demo = new SynchronizationDemo();

        // Demonstrate race condition with unsynchronized access
        demo.demonstrateRaceCondition();

        // Demonstrate synchronized methods
        demo.demonstrateSynchronizedMethods();

        // Demonstrate synchronized blocks
        demo.demonstrateSynchronizedBlocks();

        // Demonstrate explicit locks
        demo.demonstrateExplicitLocks();

        // Demonstrate read-write locks
        demo.demonstrateReadWriteLocks();

        // Demonstrate stamped locks
        demo.demonstrateStampedLocks();

        // Demonstrate atomic variables
        demo.demonstrateAtomicVariables();

        // Demonstrate deadlock
        demo.demonstrateDeadlock();

        // Demonstrate livelock
        demo.demonstrateLivelock();
    }

    // Race condition demonstration
    private void demonstrateRaceCondition() throws InterruptedException {
        System.out.println("\nDemonstrating race condition:");

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                unsynchronizedCounter++; // Not thread-safe
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                unsynchronizedCounter++; // Not thread-safe
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Unsynchronized counter: " + unsynchronizedCounter + 
                          " (expected: 20000)");
    }

    // Synchronized methods demonstration
    private void demonstrateSynchronizedMethods() throws InterruptedException {
        System.out.println("\nDemonstrating synchronized methods:");

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                incrementSynchronized();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                incrementSynchronized();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Synchronized counter: " + synchronizedCounter + 
                          " (expected: 20000)");
    }

    // Synchronized method
    private synchronized void incrementSynchronized() {
        synchronizedCounter++;
    }

    // Synchronized blocks demonstration
    private void demonstrateSynchronizedBlocks() throws InterruptedException {
        System.out.println("\nDemonstrating synchronized blocks:");

        final Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                // Synchronize on the counter object
                synchronized (counter) {
                    counter.increment();
                }
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                // Synchronize on the counter object
                synchronized (counter) {
                    counter.increment();
                }
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Counter with synchronized blocks: " + counter.getValue() + 
                          " (expected: 20000)");

        // Synchronizing on a dedicated lock object
        final Counter counter2 = new Counter();

        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                synchronized (lockObject) {
                    counter2.increment();
                }
            }
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                synchronized (lockObject) {
                    counter2.increment();
                }
            }
        });

        t3.start();
        t4.start();
        t3.join();
        t4.join();

        System.out.println("Counter with dedicated lock object: " + counter2.getValue() + 
                          " (expected: 20000)");
    }

    // Explicit locks demonstration
    private void demonstrateExplicitLocks() throws InterruptedException {
        System.out.println("\nDemonstrating explicit locks (ReentrantLock):");

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                lock.lock();
                try {
                    lockCounter++;
                } finally {
                    lock.unlock();
                }
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                // Try to acquire the lock with timeout
                try {
                    if (lock.tryLock(10, TimeUnit.MILLISECONDS)) {
                        try {
                            lockCounter++;
                        } finally {
                            lock.unlock();
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Lock counter: " + lockCounter);

        // Demonstrate lock interruption
        Thread interruptibleThread = new Thread(() -> {
            try {
                lock.lockInterruptibly();
                try {
                    System.out.println("Acquired lock, sleeping...");
                    Thread.sleep(5000);
                } finally {
                    lock.unlock();
                }
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted while waiting for lock");
            }
        });

        // Acquire the lock first in the main thread
        lock.lock();

        // Start the thread - it will block waiting for the lock
        interruptibleThread.start();
        Thread.sleep(100); // Give the thread time to start

        // Interrupt the waiting thread
        interruptibleThread.interrupt();
        interruptibleThread.join();

        // Release the lock
        lock.unlock();
    }

    // Read-write locks demonstration
    private void demonstrateReadWriteLocks() throws InterruptedException {
        System.out.println("\nDemonstrating read-write locks:");

        // Multiple reader threads
        Thread[] readers = new Thread[5];
        for (int i = 0; i < readers.length; i++) {
            readers[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    readLock.lock();
                    try {
                        // Multiple readers can read simultaneously
                        System.out.println("Reader thread " + Thread.currentThread().getName() + 
                                          " reading value: " + readWriteCounter);
                        Thread.sleep(1); // Simulate reading
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        readLock.unlock();
                    }
                }
            }, "Reader-" + i);
        }

        // Single writer thread
        Thread writer = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                writeLock.lock();
                try {
                    // Only one writer can write at a time, and no readers can read
                    readWriteCounter++;
                    System.out.println("Writer thread incremented to: " + readWriteCounter);
                    Thread.sleep(10); // Simulate writing
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    writeLock.unlock();
                }
            }
        }, "Writer");

        // Start all threads
        writer.start();
        for (Thread reader : readers) {
            reader.start();
        }

        // Wait for writer to finish
        writer.join();

        // Interrupt all readers
        for (Thread reader : readers) {
            reader.interrupt();
            reader.join();
        }

        System.out.println("Final read-write counter: " + readWriteCounter);
    }

    // Stamped locks demonstration
    private void demonstrateStampedLocks() throws InterruptedException {
        System.out.println("\nDemonstrating stamped locks:");

        Thread[] readers = new Thread[3];
        for (int i = 0; i < readers.length; i++) {
            readers[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    // Optimistic read - doesn't block writers
                    long stamp = stampedLock.tryOptimisticRead();
                    int currentValue = stampedCounter;

                    // Check if the value has been modified since we read it
                    if (!stampedLock.validate(stamp)) {
                        // Value was modified, get a pessimistic read lock
                        stamp = stampedLock.readLock();
                        try {
                            currentValue = stampedCounter;
                        } finally {
                            stampedLock.unlockRead(stamp);
                        }
                    }

                    // Use the value
                    System.out.println("Optimistic read: " + currentValue);
                }
            }, "OptimisticReader-" + i);
        }

        Thread writer = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                long stamp = stampedLock.writeLock();
                try {
                    stampedCounter++;
                    Thread.sleep(5); // Simulate writing
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    stampedLock.unlockWrite(stamp);
                }
            }
        }, "StampedWriter");

        // Start all threads
        writer.start();
        for (Thread reader : readers) {
            reader.start();
        }

        // Wait for writer to finish
        writer.join();

        // Interrupt all readers
        for (Thread reader : readers) {
            reader.interrupt();
            reader.join(100);
        }

        System.out.println("Final stamped counter: " + stampedCounter);

        // Demonstrate converting a read lock to a write lock
        System.out.println("\nDemonstrating lock conversion:");

        long stamp = stampedLock.readLock();
        try {
            // Read operation
            int currentValue = stampedCounter;
            System.out.println("Read value: " + currentValue);

            // Try to convert to write lock
            long writeStamp = stampedLock.tryConvertToWriteLock(stamp);
            if (writeStamp != 0L) {
                // Conversion successful
                stamp = writeStamp;
                // Write operation
                stampedCounter++;
                System.out.println("Converted to write lock, incremented to: " + stampedCounter);
            } else {
                // Conversion failed, release read lock and acquire write lock
                stampedLock.unlockRead(stamp);
                stamp = stampedLock.writeLock();
                // Write operation
                stampedCounter++;
                System.out.println("Acquired write lock separately, incremented to: " + stampedCounter);
            }
        } finally {
            // Release the appropriate lock
            if (stampedLock.isReadLocked()) {
                stampedLock.unlockRead(stamp);
            } else if (stampedLock.isWriteLocked()) {
                stampedLock.unlockWrite(stamp);
            }
        }
    }

    // Atomic variables demonstration
    private void demonstrateAtomicVariables() throws InterruptedException {
        System.out.println("\nDemonstrating atomic variables:");

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                atomicCounter.incrementAndGet();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                atomicCounter.incrementAndGet();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Atomic counter: " + atomicCounter.get() + 
                          " (expected: 20000)");

        // Demonstrate atomic operations
        System.out.println("\nAtomic operations:");

        // Get and set
        int original = atomicCounter.getAndSet(100);
        System.out.println("Original value: " + original + ", New value: " + atomicCounter.get());

        // Add and get
        int newValue = atomicCounter.addAndGet(50);
        System.out.println("After adding 50: " + newValue);

        // Compare and set
        boolean success = atomicCounter.compareAndSet(150, 200);
        System.out.println("CAS operation " + (success ? "succeeded" : "failed") + 
                          ", New value: " + atomicCounter.get());

        // Update with function
        int updated = atomicCounter.updateAndGet(x -> x * 2);
        System.out.println("After doubling: " + updated);

        // Accumulate with function
        int accumulated = atomicCounter.accumulateAndGet(100, (x, y) -> x + y);
        System.out.println("After accumulating 100: " + accumulated);
    }

    // Deadlock demonstration
    private void demonstrateDeadlock() {
        System.out.println("\nDemonstrating deadlock (commented out to avoid hanging):");

        // This code is commented out in the actual implementation to avoid hanging
        /*
        final Object resource1 = new Object();
        final Object resource2 = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Thread 1: Holding resource 1...");
                try { Thread.sleep(100); } catch (InterruptedException e) {}

                System.out.println("Thread 1: Waiting for resource 2...");
                synchronized (resource2) {
                    System.out.println("Thread 1: Holding resource 1 and resource 2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread 2: Holding resource 2...");
                try { Thread.sleep(100); } catch (InterruptedException e) {}

                System.out.println("Thread 2: Waiting for resource 1...");
                synchronized (resource1) {
                    System.out.println("Thread 2: Holding resource 2 and resource 1");
                }
            }
        });

        t1.start();
        t2.start();
        */

        System.out.println("Deadlock prevention strategies:");
        System.out.println("1. Always acquire locks in the same order");
        System.out.println("2. Use tryLock with timeout");
        System.out.println("3. Use deadlock detection");
        System.out.println("4. Use higher-level concurrency utilities");
    }

    // Livelock demonstration
    private void demonstrateLivelock() {
        System.out.println("\nDemonstrating livelock (commented out to avoid hanging):");

        // This code is commented out in the actual implementation to avoid hanging
        /*
        final Worker worker1 = new Worker("Worker 1");
        final Worker worker2 = new Worker("Worker 2");

        final SharedResource resource = new SharedResource();

        new Thread(() -> {
            worker1.work(resource, worker2);
        }).start();

        new Thread(() -> {
            worker2.work(resource, worker1);
        }).start();
        */

        System.out.println("Livelock prevention strategies:");
        System.out.println("1. Add randomness to retry logic");
        System.out.println("2. Use exponential backoff");
        System.out.println("3. Implement priority-based access");
    }

    // Helper classes

    static class Counter {
        private int value = 0;

        public void increment() {
            value++;
        }

        public int getValue() {
            return value;
        }
    }

    static class Worker {
        private final String name;
        private boolean active = true;

        public Worker(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }

        public void work(SharedResource resource, Worker otherWorker) {
            while (active) {
                // If the other worker is active, wait
                if (otherWorker.isActive()) {
                    System.out.println(name + ": Giving resource to " + otherWorker.getName());
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                    continue;
                }

                // If the resource is owned, wait
                if (resource.getOwner() != null) {
                    System.out.println(name + ": Resource in use by " + resource.getOwner());
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                    continue;
                }

                // Try to use the resource
                if (resource.setOwner(this)) {
                    try {
                        System.out.println(name + ": Working on the resource");
                        active = false;
                    } finally {
                        resource.setOwner(null);
                    }
                }
            }
        }
    }

    static class SharedResource {
        private Worker owner;

        public synchronized Worker getOwner() {
            return owner;
        }

        public synchronized boolean setOwner(Worker worker) {
            if (owner == null || owner == worker) {
                owner = worker;
                return true;
            }
            return false;
        }
    }
}