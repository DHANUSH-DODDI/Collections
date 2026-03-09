package Threads.BasicThreads.synchronised;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// Task1
class Task1 implements Runnable {
    public void run() {
        System.out.println("Task1 started");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\nTask1 Done");
    }
}

// Task2
class Task2 implements Runnable {
    public void run() {
        System.out.println("Task2 started");
        for (int i = 10; i <= 15; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\nTask2 Done");
    }
}

// Task3
class Task3 implements Runnable {
    public void run() {
        System.out.println("Task3 started");
        for (int i = 100; i <= 105; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\nTask3 Done");
    }
}

// Driver class
public class ExecutorServiceRunner {
    public static void main(String[] args) throws InterruptedException {
        // Create ExecutorService with a single thread to maintain order
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        // Submit tasks
        executorService.execute(new Task1());
        executorService.execute(new Task2());
        executorService.execute(new Task3());

        // Shutdown executor after tasks complete
        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES); // wait for all tasks to finish

        System.out.println("All Tasks Completed");
    }
}

