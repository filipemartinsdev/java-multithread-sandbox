package executors;


import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
    }

    static void usingExecute() throws InterruptedException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            System.out.println("Executing the task");
        });
        executor.awaitTermination(1, TimeUnit.SECONDS);
        executor.shutdown();
    }

    // The submit retrieve a Future
    static void usingSubmit() throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<String> result = executor.submit(() -> {
            System.out.println("Submitting the task");
            return "Success";
        });
        System.out.println("Submit result is done? " + result.isDone());
        System.out.println("Submit result = " + result.get()); // The future.get() await for the result
//        We can also use get() with a timeout: result.get(1, TimeUnit.SECONDS)
        System.out.println("Submit result is done? " + result.isDone());
        executor.shutdown();
    }

    static void usingInvokeAll() throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newCachedThreadPool();
        List<Future<String>> result = executor.invokeAll(List.of(new Task(), new Task(), new Task()));

        result.forEach(future -> {
            try {
                System.out.println("InvokeAll result = " + future.get());
            } catch (Exception e){}
        });
    }

    static void usingInvokeAny() throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newCachedThreadPool();

//        Get the first/fastest result
        String result = executor.invokeAny(List.of(new Task(), new Task(), new Task()));

        System.out.println("InvokeAny result = " + result);
        executor.shutdown();
    }


    private static class Task implements Callable<String> {
        @Override
        public String call() throws Exception {
            return "Success on " + Thread.currentThread().getName();
        }
    }
}


