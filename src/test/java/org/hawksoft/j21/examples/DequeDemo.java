package org.hawksoft.j21.examples;

import java.util.*;

/**
 * Demonstrates Deque collections in Java.
 * This example covers ArrayDeque, LinkedList as Deque, and common Deque operations.
 */
public class DequeDemo {
    public static void main(String[] args) {
        // ArrayDeque - resizable-array implementation of Deque
        Deque<String> arrayDeque = new ArrayDeque<>();

        // Adding elements at the front (head)
        arrayDeque.addFirst("First");
        arrayDeque.offerFirst("Very First");

        // Adding elements at the end (tail)
        arrayDeque.addLast("Last");
        arrayDeque.offerLast("Very Last");

        // Alternative methods
        arrayDeque.push("New First");  // Same as addFirst
        arrayDeque.add("New Last");    // Same as addLast
        arrayDeque.offer("Offered Last");  // Same as offerLast

        // Size of the deque
        System.out.println("ArrayDeque size: " + arrayDeque.size());

        // Peek at elements (without removing)
        String first = arrayDeque.peekFirst();  // Get first element
        String last = arrayDeque.peekLast();    // Get last element
        System.out.println("First element: " + first);
        System.out.println("Last element: " + last);

        // Alternative peek methods
        String head = arrayDeque.peek();  // Same as peekFirst
        String element = arrayDeque.element();  // Same as peekFirst but throws if empty

        // Removing elements
        String removedFirst = arrayDeque.removeFirst();  // Remove and return first element
        String removedLast = arrayDeque.removeLast();    // Remove and return last element
        System.out.println("Removed first: " + removedFirst);
        System.out.println("Removed last: " + removedLast);

        // Alternative remove methods
        String polledFirst = arrayDeque.pollFirst();  // Like removeFirst but returns null if empty
        String popped = arrayDeque.pop();  // Same as removeFirst
        String removed = arrayDeque.remove();  // Same as removeFirst

        // Iterating through ArrayDeque
        System.out.println("\nArrayDeque elements:");
        for (String item : arrayDeque) {
            System.out.println(item);
        }

        // Using ArrayDeque as a stack (LIFO - Last In First Out)
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);  // Add to front
        stack.push(2);
        stack.push(3);

        System.out.println("\nStack elements (popping):");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());  // 3, 2, 1
        }

        // Using ArrayDeque as a queue (FIFO - First In First Out)
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(1);  // Add to end
        queue.offer(2);
        queue.offer(3);

        System.out.println("\nQueue elements (polling):");
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());  // 1, 2, 3
        }

        // LinkedList as Deque
        Deque<String> linkedListDeque = new LinkedList<>();
        linkedListDeque.addFirst("A");
        linkedListDeque.addLast("B");
        linkedListDeque.addFirst("C");
        linkedListDeque.addLast("D");

        System.out.println("\nLinkedList as Deque:");
        Iterator<String> descendingIterator = linkedListDeque.descendingIterator();
        while (descendingIterator.hasNext()) {
            System.out.println(descendingIterator.next());  // Reverse order
        }

        // Deque as a bounded buffer
        Deque<Task> taskQueue = new ArrayDeque<>(10);  // Bounded size

        // Producer adds tasks
        for (int i = 1; i <= 5; i++) {
            Task task = new Task("Task " + i);
            taskQueue.offerLast(task);
            System.out.println("Produced: " + task);
        }

        // Consumer processes tasks
        while (!taskQueue.isEmpty()) {
            Task task = taskQueue.pollFirst();
            System.out.println("Consumed: " + task);
        }
    }
}

class Task {
    private String name;

    public Task(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}