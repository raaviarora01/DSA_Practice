package MapMultithreadingExperiment;

import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.*;

public class MapLockingExperiment {
    public static void main(String[] args)
            throws InterruptedException {

        test("Hashtable", new Hashtable<>());

        test("SynchronizedMap",
                Collections.synchronizedMap(new HashMap<>()));

        test("ConcurrentHashMap",
                new ConcurrentHashMap<>());
    }

    static void test(
            String name,
            Map<Integer, Integer> map
    ) throws InterruptedException {

        map.put(1, 10);
        map.put(2, 20);

        CountDownLatch insideCompute =
                new CountDownLatch(1);

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        System.out.println("\nTesting: " + name);

        // Thread 1 holds the update operation for 1 second.
        Future<?> first = executor.submit(() -> {

            map.compute(1, (key, value) -> {

                insideCompute.countDown();

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                return value + 1;
            });
        });

        // Ensure Thread 1 has entered compute()
        insideCompute.await();

        // Thread 2 updates a DIFFERENT key.
        long start = System.nanoTime();

        Future<?> second = executor.submit(() -> {
            map.put(2, 99);
        });

        try {
            second.get();

            long elapsed =
                    System.nanoTime() - start;

            System.out.printf(
                    "Thread 2 completed in %.2f ms%n",
                    elapsed / 1_000_000.0
            );

            first.get();

        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        executor.shutdown();
    }
}
