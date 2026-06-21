package phase3;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/**
 * WORKED EXAMPLE — a huge number of virtual threads, cheaply.
 *
 * We launch COUNT virtual threads, each of which "does IO" by sleeping. With
 * platform threads this many would exhaust memory; with virtual threads it's
 * fine, because a sleeping virtual thread is unmounted from its carrier and
 * costs almost nothing.
 *
 * try-with-resources on the ExecutorService calls close(), which waits for all
 * submitted tasks to finish (since JDK 19+ ExecutorService is AutoCloseable).
 *
 * EXPERIMENTS for you:
 *   - Bump COUNT to 1_000_000. Still fine on virtual threads.
 *   - Swap newVirtualThreadPerTaskExecutor() for newFixedThreadPool(200) and
 *     watch the wall-clock time balloon (only 200 sleeps happen at once).
 *   - Now try a fixed pool with COUNT = 100_000 platform threads -> likely OOM
 *     / "unable to create native thread". That's the point of virtual threads.
 *
 * Run: ./run.sh phase3.MillionThreads
 */
public class MillionThreads {

    static final int COUNT = 100_000;

    public static void main(String[] args) throws InterruptedException {
        var completed = new AtomicLong();

        long t0 = System.nanoTime();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < COUNT; i++) {
                executor.submit(() -> {
                    try {
                        Thread.sleep(Duration.ofMillis(100)); // simulate blocking IO
                        completed.incrementAndGet();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        } // close() blocks until all tasks finish

        long ms = (System.nanoTime() - t0) / 1_000_000;
        System.out.printf("%d virtual threads each slept 100ms; completed=%d in %d ms%n",
                COUNT, completed.get(), ms);
        System.out.println("(If these were OS threads, " + COUNT
                + " of them would likely have crashed the JVM.)");
    }
}
