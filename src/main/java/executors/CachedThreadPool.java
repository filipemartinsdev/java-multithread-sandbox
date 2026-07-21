package executors;

import java.util.concurrent.*;


// Create threads on demand. Haven't threads limit!
public class CachedThreadPool {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService ex = Executors.newCachedThreadPool();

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
