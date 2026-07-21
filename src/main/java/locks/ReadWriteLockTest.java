package locks;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockTest {
    static int count = 0;

    static ReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    static Lock writeLock = readWriteLock.writeLock();
    static Lock readLock = readWriteLock.readLock();

    public static void main(String[] args) {
        Runnable readTask = () -> {
            readLock.lock();
            System.out.println("[" + Thread.currentThread() + "] Reading: " + count);
            readLock.unlock();
        };

        Runnable writeTask = () -> {
            writeLock.lock();
            System.out.println("[" + Thread.currentThread() + "] Writing: " + (++count));
            writeLock.unlock();
        };

        try(ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10; i++) {
                ex.execute(readTask);
                ex.execute(writeTask);
            }
        }
    }
}
