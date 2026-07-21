package locks;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockTest {

    public static void main(String[] args) {
        ExecutorService ex = Executors.newCachedThreadPool();

        for (int i = 0; i < 10; i++) {
            ex.execute(new Task());
        }

        ex.shutdown();
    }

    private static class Task implements Runnable {
        static Lock lock = new ReentrantLock();
        static int count = 0;

        @Override
        public void run() {
            lock.lock();
            System.out.println("["+(++count)+"] Running Task");
            lock.unlock();
        }
    }
}
