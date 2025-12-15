

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Random;

/**
 * Lab Task 3: Concurrent Data Structures
 * Objective: To implement and use thread-safe data structures.
 */
public class Task3 {

    public static void main(String[] args) {
        // Use CopyOnWriteArrayList for thread-safe concurrent access
        List<String> sharedList = new CopyOnWriteArrayList<>();

        // Writer Thread: Adds elements to the list
        Thread writerThread = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    String item = "Item " + i;
                    sharedList.add(item);
                    System.out.println("Writer added: " + item);
                    try {
                        Thread.sleep(150);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        // Reader Thread: Reads elements from the list
        Thread readerThread = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Reader reading list: " + sharedList);
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        // Start threads
        writerThread.start();
        readerThread.start();

        try {
            writerThread.join();
            readerThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Final List: " + sharedList);
    }
}
