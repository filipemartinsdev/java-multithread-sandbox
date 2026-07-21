package executors;

import java.util.concurrent.*;

// Limited threads count
public class FixedThreadPool {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService ex = Executors.newFixedThreadPool(4);

        Future<String> result1 = ex.submit(new Task());
        Future<String> result2 = ex.submit(new Task());
        Future<String> result3 = ex.submit(new Task());

        System.out.println(result1.get());
        System.out.println(result2.get());
        System.out.println(result3.get());

        ex.shutdown();
    }

    private static class Task implements Callable<String> {

        @Override
        public String call() throws Exception {
            Thread.sleep(1000);
            return "Success from " + Thread.currentThread().getName();
        }
    }
}

