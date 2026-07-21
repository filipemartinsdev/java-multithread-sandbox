package executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SingleThread {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService ex = Executors.newSingleThreadExecutor();
        try {
            ex.execute(new Task());
            ex.execute(new Task());
        } catch (Exception e) {
            throw e;
        } finally {
            ex.shutdown();
        }
    }
}

class Task implements Runnable {
    @Override
    public void run() {
        System.out.println("Executing task on: " + Thread.currentThread().getName());
    }
}
