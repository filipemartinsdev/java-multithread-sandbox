package threads;

public class Executing {
    public static void main(String[] args) {
        Runnable myRunnable = () -> {
            System.out.println("Hello, World!");
        };

        Thread thread = new Thread(myRunnable);

//        Just execute the Runnable, on the current Thread
        thread.run();

//        Start a new Thread and execute the Runnable
        thread.start();

        usingVirtualThread();
        usingSOThread();
    }

    private static void usingVirtualThread() {
        Thread virtualThread = Thread.ofVirtual().start(() -> {
            System.out.println("Executing Virtual Thread: " + Thread.currentThread().getName());
        });
    }

    private static void usingSOThread() {
        Thread soThread = Thread.ofPlatform().start(() -> {
            System.out.println("Executing Platform Thread: " + Thread.currentThread().getName());
        });
    }


}
