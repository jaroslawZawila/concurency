package phase1;

import java.util.concurrent.CountDownLatch;

/**
 * WORKED EXAMPLE — a race condition you can see.
 *
 * Many threads each increment a shared plain `int` field many times.
 * `count++` looks like one step but is really three:
 *     1. read count
 *     2. add 1
 *     3. write count back
 * Two threads can read the same value, both add 1, and both write back the
 * same result — so one increment is lost. The final total is almost always
 * LESS than expected.
 *
 * The CountDownLatch makes every thread start its loop at the same instant,
 * which maximizes contention and makes the bug show up reliably.
 *
 * Run it a few times: ./run.sh phase1.RaceConditionDemo
 */
public class RaceConditionDemo {

    static final int THREADS = 8;
    static final int INCREMENTS_PER_THREAD = 100_000;

    // Shared, unsynchronized state — this is the bug.
    static int count = 0;

    public static void main(String[] args) throws InterruptedException {
        var startGate = new CountDownLatch(1);
        var doneGate = new CountDownLatch(THREADS);

        for (int t = 0; t < THREADS; t++) {
            new Thread(() -> {
                try {
                    startGate.await();              // line up...
                    for (int i = 0; i < INCREMENTS_PER_THREAD; i++) {
                        count++;                    // ...and race
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    doneGate.countDown();
                }
            }).start();
        }

        startGate.countDown();   // GO
        doneGate.await();        // wait for everyone

        int expected = THREADS * INCREMENTS_PER_THREAD;
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + count);
        System.out.println(count == expected
                ? "No lost updates this time (try running again — it's nondeterministic)"
                : "Lost " + (expected - count) + " updates to the race!");
    }
}
