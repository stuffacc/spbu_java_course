package src;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main() {
        Lazy<String> lazy = new Lazy<>(() -> "12345");

        System.out.println(lazy.get());
        System.out.println(lazy.get());
        System.out.println(lazy.get());
        System.out.println(lazy.get());
        System.out.println(lazy.get());
        System.out.println(lazy.get());
        System.out.println(lazy.get());

        AtomicInteger atomicInteger = new AtomicInteger(0);

        Lazy<Long> lazyThread = new Lazy<>(() -> (long) atomicInteger.incrementAndGet());

        int threadCount = 1000;

        ArrayList<Thread> threads = new ArrayList<>(threadCount);


        CountDownLatch readyCountDown = new CountDownLatch(threadCount);
        CountDownLatch startCountDown = new CountDownLatch(1);

        for (int i = 0; i < threadCount; i++) {
            Runnable runnable = () -> {
                try {
                    readyCountDown.countDown();
                    startCountDown.await();

                    lazyThread.get();

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            };
            Thread thread = new Thread(runnable);

            threads.add(thread);
            thread.start();
        }

        try {
            readyCountDown.await();
            startCountDown.countDown();

            for (Thread thread : threads) {
                thread.join();
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(lazyThread.get());
    }
}
