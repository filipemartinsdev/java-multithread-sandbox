package atomics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class AtomicIntegerTest {
    static AtomicInteger count = new AtomicInteger(0);


    public static void main(String[] args) {
        Runnable readTask = () -> {
            System.out.println("Reading: " + count.get());
        };

        Runnable writeTask = () -> {
            System.out.println("Writing: " + count.incrementAndGet());
        };

        ExecutorService ex = Executors.newCachedThreadPool();

        for (int i = 0; i < 10; i++) {
            ex.execute(writeTask);
        }

        ex.shutdown();
    }
}
