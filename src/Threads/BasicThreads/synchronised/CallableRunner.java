package Threads.BasicThreads.synchronised;


import java.util.concurrent.*;

//task that calculates sum

class Sum implements Callable<Integer> {
    int n;
    Sum(int n) {
        this.n = n;
    }
    public Integer call() throws Exception {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;

        }
        return sum;
    }
}

public class CallableRunner {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Sum task1 = new Sum(3);
        Sum task2 = new Sum(8);

        Future<Integer> future1 = executorService.submit(task1);
        Future<Integer> future2 = executorService.submit(task2);

        System.out.println("Sum 1 to 3 = " + future1.get());
        System.out.println("Sum 1 to 8 = " + future2.get());


    }
}
