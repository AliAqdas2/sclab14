

/**
 * Lab Task 1: Introduction to Multithreading
 * Objective: To create and execute multiple threads in Java.
 */
public class Task1 {

    public static void main(String[] args) {
        // Thread 1: Prints numbers from 1 to 10
        Thread numberThread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Number Thread started.");
                for (int i = 1; i <= 10; i++) {
                    System.out.println("Number: " + i);
                    try {
                        Thread.sleep(100); // Sleep to simulate some work and allow context switching
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println("Number Thread finished.");
            }
        });

        // Thread 2: Prints squares of numbers from 1 to 10
        Thread squareThread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Square Thread started.");
                for (int i = 1; i <= 10; i++) {
                    System.out.println("Square of " + i + ": " + (i * i));
                    try {
                        Thread.sleep(100); // Sleep to simulate some work and allow context switching
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println("Square Thread finished.");
            }
        });

        // Start both threads
        numberThread.start();
        squareThread.start();
    }
}
