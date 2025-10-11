package org.hawksoft.j21.examples;

// Topic F: Concurrent collections

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class ConcurrentCollectionsDemo {
    public static void main(String[] args) throws InterruptedException {
        // Demonstrate problems with non-thread-safe collections
        demonstrateNonThreadSafeCollection();

        // ConcurrentHashMap
        demonstrateConcurrentHashMap();

        // CopyOnWriteArrayList
        demonstrateCopyOnWriteArrayList();

        // CopyOnWriteArraySet
        demonstrateCopyOnWriteArraySet();

        // ConcurrentLinkedQueue
        demonstrateConcurrentLinkedQueue();

        // ConcurrentLinkedDeque
        demonstrateConcurrentLinkedDeque();

        // BlockingQueue implementations
        demonstrateBlockingQueues();

        // ConcurrentSkipListMap and ConcurrentSkipListSet
        demonstrateSkipListCollections();
    }

    // Demonstrate problems with non-thread-safe collections
    private static void demonstrateNonThreadSafeCollection() throws InterruptedException {
        System.out.println("\nDemonstrating non-thread-safe collection issues:");

        // Using a regular HashMap (not thread-safe)
        Map<String, Integer> regularMap = new HashMap<>();

        // Using Collections.synchronizedMap (thread-safe but with performance overhead)
        Map<String, Integer> synchronizedMap = Collections.synchronizedMap(new HashMap<>());

        // Populate the maps
        for (int i = 0; i < 100; i++) {
            regularMap.put("Key" + i, i);
            synchronizedMap.put("Key" + i, i);
        }

        // Create threads that will modify the maps concurrently
        Thread t1 = new Thread(() -> {
            try {
                // This might throw ConcurrentModificationException
                for (String key : regularMap.keySet()) {
                    regularMap.remove(key);
                    Thread.sleep(1);
                }
            } catch (Exception e) {
                System.out.println("Exception in regularMap thread: " + e.getClass().getName());
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                // Need to synchronize when iterating
                synchronized (synchronizedMap) {
                    for (String key : synchronizedMap.keySet()) {
                        synchronizedMap.remove(key);
                        Thread.sleep(1);
                    }
                }
            } catch (Exception e) {
                System.out.println("Exception in synchronizedMap thread: " + e.getClass().getName());
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("regularMap size after concurrent modification: " + regularMap.size());
        System.out.println("synchronizedMap size after concurrent modification: " + synchronizedMap.size());
    }

    // Demonstrate ConcurrentHashMap
    private static void demonstrateConcurrentHashMap() throws InterruptedException {
        System.out.println("\nDemonstrating ConcurrentHashMap:");

        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();

        // Populate the map
        for (int i = 0; i < 100; i++) {
            concurrentMap.put("Key" + i, i);
        }

        // Create threads that will modify the map concurrently
        Thread t1 = new Thread(() -> {
            // Safe to iterate without external synchronization
            for (String key : concurrentMap.keySet()) {
                concurrentMap.remove(key);
                try { Thread.sleep(1); } catch (InterruptedException e) {}
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 100; i < 200; i++) {
                concurrentMap.put("Key" + i, i);
                try { Thread.sleep(1); } catch (InterruptedException e) {}
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("concurrentMap size after concurrent modification: " + concurrentMap.size());

        // Demonstrate atomic operations
        ConcurrentHashMap<String, AtomicInteger> counterMap = new ConcurrentHashMap<>();
        counterMap.put("counter", new AtomicInteger(0));

        // Multiple threads incrementing the same counter
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Thread t = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counterMap.get("counter").incrementAndGet();
                }
            });
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Counter value: " + counterMap.get("counter").get() + " (expected: 10000)");

        // Demonstrate compute methods
        ConcurrentHashMap<String, Integer> wordCounts = new ConcurrentHashMap<>();
        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple"};

        for (String word : words) {
            wordCounts.compute(word, (k, v) -> (v == null) ? 1 : v + 1);
        }

        System.out.println("Word counts: " + wordCounts);

        // Demonstrate bulk operations
        ConcurrentHashMap<String, Integer> numbers = new ConcurrentHashMap<>();
        for (int i = 1; i <= 100; i++) {
            numbers.put("num" + i, i);
        }

        // Find maximum value
        Integer max = numbers.reduceValues(1, Integer::max);
        System.out.println("Maximum value: " + max);

        // Sum all values
        Integer sum = numbers.reduceValues(1, Integer::sum);
        System.out.println("Sum of all values: " + sum);

        // Count values greater than 50
        long count = numbers.reduceValuesToLong(1, v -> v > 50 ? 1 : 0, 0, Long::sum);
        System.out.println("Count of values > 50: " + count);
    }

    // Demonstrate CopyOnWriteArrayList
    private static void demonstrateCopyOnWriteArrayList() throws InterruptedException {
        System.out.println("\nDemonstrating CopyOnWriteArrayList:");

        // Regular ArrayList (not thread-safe)
        List<Integer> regularList = new ArrayList<>();

        // CopyOnWriteArrayList (thread-safe for iterations)
        List<Integer> copyOnWriteList = new CopyOnWriteArrayList<>();

        // Populate the lists
        for (int i = 0; i < 100; i++) {
            regularList.add(i);
            copyOnWriteList.add(i);
        }

        // Create threads that will modify and iterate the lists concurrently
        Thread t1 = new Thread(() -> {
            try {
                // This might throw ConcurrentModificationException
                for (Integer i : regularList) {
                    regularList.remove(i);
                }
            } catch (Exception e) {
                System.out.println("Exception in regularList thread: " + e.getClass().getName());
            }
        });

        Thread t2 = new Thread(() -> {
            // Safe to iterate while modifying
            Iterator<Integer> iterator = copyOnWriteList.iterator();
            while (iterator.hasNext()) {
                Integer i = iterator.next();
                copyOnWriteList.remove(i);
                // Note: iterator still sees the original list snapshot
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("regularList size after concurrent modification: " + regularList.size());
        System.out.println("copyOnWriteList size after concurrent modification: " + copyOnWriteList.size());

        // Demonstrate iterator behavior
        copyOnWriteList.clear();
        for (int i = 0; i < 10; i++) {
            copyOnWriteList.add(i);
        }

        // Iterator captures the state of the list at creation time
        Iterator<Integer> iterator = copyOnWriteList.iterator();

        // Modify the list after creating the iterator
        copyOnWriteList.add(100);
        copyOnWriteList.add(200);

        System.out.println("List after modification: " + copyOnWriteList);
        System.out.print("Iterator elements: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }

    // Demonstrate CopyOnWriteArraySet
    private static void demonstrateCopyOnWriteArraySet() {
        System.out.println("\nDemonstrating CopyOnWriteArraySet:");

        Set<String> copyOnWriteSet = new CopyOnWriteArraySet<>();

        // Add elements
        copyOnWriteSet.add("apple");
        copyOnWriteSet.add("banana");
        copyOnWriteSet.add("orange");

        // Create an iterator
        Iterator<String> iterator = copyOnWriteSet.iterator();

        // Modify the set after creating the iterator
        copyOnWriteSet.add("grape");
        copyOnWriteSet.remove("apple");

        System.out.println("Set after modification: " + copyOnWriteSet);
        System.out.print("Iterator elements: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }

    // Demonstrate ConcurrentLinkedQueue
    private static void demonstrateConcurrentLinkedQueue() throws InterruptedException {
        System.out.println("\nDemonstrating ConcurrentLinkedQueue:");

        Queue<Integer> concurrentQueue = new ConcurrentLinkedQueue<>();

        // Producer thread
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                concurrentQueue.offer(i);
                try { Thread.sleep(1); } catch (InterruptedException e) {}
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                Integer value = concurrentQueue.poll();
                if (value != null) {
                    System.out.print(value + " ");
                }
                try { Thread.sleep(2); } catch (InterruptedException e) {}
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        System.out.println("\nQueue size after producer/consumer: " + concurrentQueue.size());

        // Demonstrate non-blocking nature
        concurrentQueue.clear();

        // Add some elements
        for (int i = 0; i < 5; i++) {
            concurrentQueue.offer(i);
        }

        // peek() - view the head without removing
        System.out.println("Peek: " + concurrentQueue.peek());

        // poll() - remove and return the head, or null if empty
        System.out.println("Poll: " + concurrentQueue.poll());

        // poll() on empty queue returns null
        Queue<Integer> emptyQueue = new ConcurrentLinkedQueue<>();
        System.out.println("Poll on empty queue: " + emptyQueue.poll());
    }

    // Demonstrate ConcurrentLinkedDeque
    private static void demonstrateConcurrentLinkedDeque() {
        System.out.println("\nDemonstrating ConcurrentLinkedDeque:");

        Deque<String> concurrentDeque = new ConcurrentLinkedDeque<>();

        // Add elements at both ends
        concurrentDeque.addFirst("First");
        concurrentDeque.addLast("Last");
        concurrentDeque.offerFirst("New First");
        concurrentDeque.offerLast("New Last");

        System.out.println("Deque: " + concurrentDeque);

        // Remove elements from both ends
        System.out.println("Remove first: " + concurrentDeque.removeFirst());
        System.out.println("Remove last: " + concurrentDeque.removeLast());

        // peek at both ends
        System.out.println("Peek first: " + concurrentDeque.peekFirst());
        System.out.println("Peek last: " + concurrentDeque.peekLast());

        // poll from both ends
        System.out.println("Poll first: " + concurrentDeque.pollFirst());
        System.out.println("Poll last: " + concurrentDeque.pollLast());

        System.out.println("Deque after operations: " + concurrentDeque);
    }

    // Demonstrate BlockingQueue implementations
    private static void demonstrateBlockingQueues() throws InterruptedException {
        System.out.println("\nDemonstrating BlockingQueue implementations:");

        // ArrayBlockingQueue - bounded blocking queue
        demonstrateArrayBlockingQueue();

        // LinkedBlockingQueue - optionally bounded blocking queue
        demonstrateLinkedBlockingQueue();

        // PriorityBlockingQueue - unbounded blocking priority queue
        demonstratePriorityBlockingQueue();

        // DelayQueue - delay before elements can be taken
        demonstrateDelayQueue();

        // SynchronousQueue - handoff queue with no internal capacity
        demonstrateSynchronousQueue();

        // LinkedTransferQueue - combines features of other queues
        demonstrateLinkedTransferQueue();
    }

    // Demonstrate ArrayBlockingQueue
    private static void demonstrateArrayBlockingQueue() throws InterruptedException {
        System.out.println("\nArrayBlockingQueue:");

        // Create a bounded blocking queue with capacity 5
        BlockingQueue<Integer> arrayQueue = new ArrayBlockingQueue<>(5);

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Producing: " + i);
                    arrayQueue.put(i);  // Blocks if queue is full
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    // Simulate slower consumer
                    Thread.sleep(100);
                    Integer value = arrayQueue.take();  // Blocks if queue is empty
                    System.out.println("Consuming: " + value);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }

    // Demonstrate LinkedBlockingQueue
    private static void demonstrateLinkedBlockingQueue() throws InterruptedException {
        System.out.println("\nLinkedBlockingQueue:");

        // Create an unbounded LinkedBlockingQueue
        BlockingQueue<String> linkedQueue = new LinkedBlockingQueue<>();

        // Add elements
        linkedQueue.put("Item 1");
        linkedQueue.put("Item 2");

        // Demonstrate offer with timeout
        boolean offered = linkedQueue.offer("Item 3", 1, TimeUnit.SECONDS);
        System.out.println("Offer successful: " + offered);

        // Demonstrate poll with timeout
        String item = linkedQueue.poll(1, TimeUnit.SECONDS);
        System.out.println("Polled item: " + item);

        // Demonstrate drainTo
        List<String> drained = new ArrayList<>();
        linkedQueue.drainTo(drained);
        System.out.println("Drained items: " + drained);
        System.out.println("Queue after drain: " + linkedQueue);
    }

    // Demonstrate PriorityBlockingQueue
    private static void demonstratePriorityBlockingQueue() throws InterruptedException {
        System.out.println("\nPriorityBlockingQueue:");

        // Create a PriorityBlockingQueue with custom comparator
        BlockingQueue<Task> priorityQueue = new PriorityBlockingQueue<>(
            11, Comparator.comparingInt(Task::getPriority).reversed());

        // Add tasks with different priorities
        priorityQueue.put(new Task("Low priority task", 1));
        priorityQueue.put(new Task("High priority task", 10));
        priorityQueue.put(new Task("Medium priority task", 5));

        // Tasks will be processed in priority order
        System.out.println("Processing tasks in priority order:");
        while (!priorityQueue.isEmpty()) {
            Task task = priorityQueue.take();
            System.out.println("Processing: " + task);
        }
    }

    // Demonstrate DelayQueue
    private static void demonstrateDelayQueue() throws InterruptedException {
        System.out.println("\nDelayQueue:");

        // Create a DelayQueue
        DelayQueue<DelayedTask> delayQueue = new DelayQueue<>();

        // Add tasks with different delays
        long now = System.currentTimeMillis();
        delayQueue.put(new DelayedTask("Task 1", now + 500));
        delayQueue.put(new DelayedTask("Task 2", now + 1000));
        delayQueue.put(new DelayedTask("Task 3", now + 1500));

        System.out.println("Waiting for delayed tasks...");

        // Process tasks as they become available
        for (int i = 0; i < 3; i++) {
            DelayedTask task = delayQueue.take();  // Blocks until a task is available
            System.out.println("Took: " + task + " at " + System.currentTimeMillis());
        }
    }

    // Demonstrate SynchronousQueue
    private static void demonstrateSynchronousQueue() throws InterruptedException {
        System.out.println("\nSynchronousQueue:");

        // Create a SynchronousQueue
        BlockingQueue<String> synchronousQueue = new SynchronousQueue<>();

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                System.out.println("Consumer waiting...");
                String item = synchronousQueue.take();
                System.out.println("Consumed: " + item);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Start consumer
        consumer.start();

        // Give consumer time to start
        Thread.sleep(100);

        // Producer thread (main thread)
        System.out.println("Producing item...");
        synchronousQueue.put("Synchronous Item");  // Blocks until consumer takes the item
        System.out.println("Item was taken by consumer");

        consumer.join();
    }

    // Demonstrate LinkedTransferQueue
    private static void demonstrateLinkedTransferQueue() throws InterruptedException {
        System.out.println("\nLinkedTransferQueue:");

        // Create a LinkedTransferQueue
        TransferQueue<String> transferQueue = new LinkedTransferQueue<>();

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                Thread.sleep(1000);  // Wait before consuming
                System.out.println("Consumer taking item...");
                String item = transferQueue.take();
                System.out.println("Consumed: " + item);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Start consumer
        consumer.start();

        // Producer thread (main thread)
        System.out.println("Trying to transfer item...");
        boolean transferred = transferQueue.tryTransfer("Transferred Item", 2, TimeUnit.SECONDS);
        System.out.println("Item transferred: " + transferred);

        // Add more items
        transferQueue.add("Regular Item");

        // Check if consumer is waiting
        boolean hasWaitingConsumer = transferQueue.hasWaitingConsumer();
        System.out.println("Has waiting consumer: " + hasWaitingConsumer);

        consumer.join();
    }

    // Demonstrate ConcurrentSkipListMap and ConcurrentSkipListSet
    private static void demonstrateSkipListCollections() {
        System.out.println("\nDemonstrating ConcurrentSkipListMap and ConcurrentSkipListSet:");

        // ConcurrentSkipListMap - concurrent sorted map
        ConcurrentNavigableMap<Integer, String> skipListMap = new ConcurrentSkipListMap<>();

        // Add elements
        skipListMap.put(3, "Three");
        skipListMap.put(1, "One");
        skipListMap.put(5, "Five");
        skipListMap.put(2, "Two");
        skipListMap.put(4, "Four");

        // Elements are sorted by key
        System.out.println("SkipListMap (sorted): " + skipListMap);

        // Navigation methods
        System.out.println("First entry: " + skipListMap.firstEntry());
        System.out.println("Last entry: " + skipListMap.lastEntry());
        System.out.println("Floor entry of 2: " + skipListMap.floorEntry(2));
        System.out.println("Ceiling entry of 3: " + skipListMap.ceilingEntry(3));

        // Submap views
        System.out.println("Submap (2 to 4): " + skipListMap.subMap(2, true, 4, true));

        // Descending map
        System.out.println("Descending map: " + skipListMap.descendingMap());

        // ConcurrentSkipListSet - concurrent sorted set
        NavigableSet<String> skipListSet = new ConcurrentSkipListSet<>();

        // Add elements
        skipListSet.add("banana");
        skipListSet.add("apple");
        skipListSet.add("orange");
        skipListSet.add("grape");

        // Elements are sorted
        System.out.println("SkipListSet (sorted): " + skipListSet);

        // Navigation methods
        System.out.println("First: " + skipListSet.first());
        System.out.println("Last: " + skipListSet.last());
        System.out.println("Lower than orange: " + skipListSet.lower("orange"));
        System.out.println("Higher than orange: " + skipListSet.higher("orange"));

        // Subset views
        System.out.println("Subset (apple to orange): " + 
                          skipListSet.subSet("apple", true, "orange", true));

        // Descending set
        System.out.println("Descending set: " + skipListSet.descendingSet());
    }

    // Helper classes

    static class Task {
        private final String name;
        private final int priority;

        public Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }

        public String getName() {
            return name;
        }

        public int getPriority() {
            return priority;
        }

        @Override
        public String toString() {
            return name + " (priority: " + priority + ")";
        }
    }

    static class DelayedTask implements Delayed {
        private final String name;
        private final long availableTime;

        public DelayedTask(String name, long availableTime) {
            this.name = name;
            this.availableTime = availableTime;
        }

        @Override
        public long getDelay(TimeUnit unit) {
            long diff = availableTime - System.currentTimeMillis();
            return unit.convert(diff, TimeUnit.MILLISECONDS);
        }

        @Override
        public int compareTo(Delayed other) {
            if (other == this) {
                return 0;
            }
            long diff = getDelay(TimeUnit.MILLISECONDS) - other.getDelay(TimeUnit.MILLISECONDS);
            return (diff == 0) ? 0 : ((diff < 0) ? -1 : 1);
        }

        @Override
        public String toString() {
            return name + " (available at: " + availableTime + ")";
        }
    }
}
