package Threads.BasicThreads.synchronised;

public class Counter {
    private int counter = 0;
    public synchronized void increment() {
        counter++;
    }
    public  int getCounter() {
        return counter;
    }
}
class MyThread extends Thread {
    Counter c;
    MyThread(Counter c) {
        this.c = c;
    }
    public void run() {
        for(int i=0;i<100;i++){
            c.increment();
        }
    }
}
