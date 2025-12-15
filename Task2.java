

/**
 * Lab Task 2: Thread Synchronization
 * Objective: To implement thread synchronization to avoid race conditions.
 */
public class Task2 {

    // Shared resource
    static class Counter {
        private int count = 0;

        // Synchronized method to ensure thread safety
        public synchronized void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    public static void main(String[] args) {
        Counter counter = new Counter();

        // Runnable task to increment counter 100 times
        Runnable incrementTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 100; i++) {
                    counter.increment();
                }
            }
        };

        // Create three threads
        Thread t1 = new Thread(incrementTask, "Thread-1");
        Thread t2 = new Thread(incrementTask, "Thread-2");
        Thread t3 = new Thread(incrementTask, "Thread-3");

        // Start threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print final value
        System.out.println("Final Counter Value: " + counter.getCount());
        System.out.println("Expected Value: 300");
    }
}
