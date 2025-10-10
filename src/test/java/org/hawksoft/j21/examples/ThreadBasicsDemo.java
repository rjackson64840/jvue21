package org.hawksoft.j21.examples;

// Topic A: Creating and managing threads

public class ThreadBasicsDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main thread: " + Thread.currentThread().getName());

        // Creating a thread using Thread subclass
        Thread thread1 = new MyThread("Custom-Thread-1");
        thread1.start();  // Start the thread

        // Creating a thread using Runnable interface
        Runnable runnable = new MyRunnable();
        Thread thread2 = new Thread(runnable, "Runnable-Thread-1");
        thread2.start();

        // Creating a thread using lambda expression
        Thread thread3 = new Thread(() -> {
            System.out.println("Lambda thread running: " + Thread.currentThread().getName());
            for (int i = 0; i < 5; i++) {
                System.out.println("Lambda thread count: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("Lambda thread interrupted");
                    Thread.currentThread().interrupt();  // Restore interrupt status
                    return;
                }
            }
            System.out.println("Lambda thread finished");
        }, "Lambda-Thread-1");
        thread3.start();

        // Thread states
        System.out.println("Thread 1 state: " + thread1.getState());
        System.out.println("Thread 2 state: " + thread2.getState());

        // Thread priority
        thread1.setPriority(Thread.MAX_PRIORITY);  // 10
        thread2.setPriority(Thread.MIN_PRIORITY);  // 1
        thread3.setPriority(Thread.NORM_PRIORITY); // 5

        // Joining threads - wait for thread to complete
        System.out.println("Waiting for thread1 to complete...");
        thread1.join(1000);  // Wait up to 1 second

        // Interrupting a thread
        if (thread3.isAlive()) {
            System.out.println("Interrupting thread3");
            thread3.interrupt();
        }

        // Daemon threads - background threads that don't prevent JVM from exiting
        Thread daemonThread = new Thread(() -> {
            try {
                System.out.println("Daemon thread started");
                while (true) {
                    System.out.println("Daemon working...");
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Daemon interrupted");
            }
        });
        daemonThread.setDaemon(true);  // Set as daemon before starting
        daemonThread.start();

        // Thread groups
        ThreadGroup group = new ThreadGroup("WorkerGroup");
        Thread groupThread1 = new Thread(group, () -> {
            System.out.println("Group thread 1 running");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        Thread groupThread2 = new Thread(group, () -> {
            System.out.println("Group thread 2 running");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        groupThread1.start();
        groupThread2.start();

        System.out.println("Active threads in group: " + group.activeCount());

        // Wait for all threads to finish
        try {
            thread2.join();
            if (thread3.isAlive()) thread3.join();
            groupThread1.join();
            groupThread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        System.out.println("All threads completed");
    }
}

// Thread subclass
class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Thread subclass running: " + getName());
        for (int i = 0; i < 5; i++) {
            System.out.println(getName() + " count: " + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted");
                interrupt();  // Restore interrupt status
                return;
            }
        }
        System.out.println(getName() + " finished");
    }
}

// Runnable implementation
class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Runnable running: " + Thread.currentThread().getName());
        for (int i = 0; i < 5; i++) {
            System.out.println("Runnable count: " + i);
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                System.out.println("Runnable interrupted");
                Thread.currentThread().interrupt();  // Restore interrupt status
                return;
            }
        }
        System.out.println("Runnable finished");
    }
}