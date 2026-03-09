package Threads.BasicThreads;
  class Task1 extends Thread {
    public void run() {
        for(int i=1;i<=5;i++){
            System.out.print(i+" ");
        }
        System.out.println("IST Task Done");
    }
}
class Task2 implements Runnable{
    public void run(){
        System.out.println("task2 started");
        for(int i=10;i<=15;i++){
            System.out.print(i+" ");
        }
        System.out.println("second Task Done");
    }
}

public class ThreadsBasicsDriver {
    public static void main(String[] args) throws InterruptedException {
        //task1
        System.out.println("task1 kicked off");
        Task1 task1 = new Task1();
        task1.setPriority(10);
        task1.start();
        //task1.run();

        System.out.println("task2 kicked off");
        Task2 task2 = new Task2();
        Thread task2Thread = new Thread(task2);
        task2Thread.start();

        task1.join();
        task2Thread.join();

        System.out.println("task3 kicked off");

        for(int i=100;i<=105;i++){
            System.out.print(i+" ");
        }
        System.out.println("third Task Done");
    }
}
