package phase1;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * YOUR TURN — fix the race from RaceConditionDemo three different ways.
 *
 * Implement each counter below so that, with THREADS threads each doing
 * INCREMENTS_PER_THREAD increments, the final value is ALWAYS exactly
 * THREADS * INCREMENTS_PER_THREAD.
 *
 *   1. SynchronizedCounter — guard the increment with `synchronized`.
 *   2. AtomicCounter       — use java.util.concurrent.atomic.AtomicInteger.
 *   3. LockCounter         — use java.util.concurrent.locks.ReentrantLock
 *                            (lock() in a try, unlock() in finally).
 *
 * Then think: which is fastest here, and why? (Hint: contention + CAS vs locks.)
 *
 * Run: ./run.sh phase1.CounterFixes
 */
public class CounterFixes {

    static final int THREADS = 8;
    static final int INCREMENTS_PER_THREAD = 100_000;
    static final int EXPECTED = THREADS * INCREMENTS_PER_THREAD;

    interface Counter {
        void increment();
        int get();
    }

    // TODO 1: synchronized
    static final class SynchronizedCounter implements Counter {
        private int value = 0;
        public void increment() { synchronized (this) { value++; } }
        public int get() { synchronized (this) { return value; } }
    }

    // TODO 2: AtomicInteger
    static final class AtomicCounter implements Counter {
        private final AtomicInteger value = new AtomicInteger(0);
        public void increment() { value.incrementAndGet(); }
        public int get() { return value.get(); }
    }

    // TODO 3: ReentrantLock
    static final class LockCounter implements Counter {
        private volatile int value = 0;
        private final ReentrantLock lock = new ReentrantLock();
        public void increment() {
            lock.lock();
            try {
                value++;
            } finally {
                lock.unlock();
            }
        }
        public int get() { /* TODO */ return value; }
    }

    public static void main(String[] args) throws InterruptedException {
        runAndReport("synchronized", new SynchronizedCounter());
        runAndReport("AtomicInteger", new AtomicCounter());
        runAndReport("ReentrantLock", new LockCounter());
    }

    static void runAndReport(String name, Counter counter) throws InterruptedException {
        var startGate = new CountDownLatch(1);
        var doneGate = new CountDownLatch(THREADS);

        for (int t = 0; t < THREADS; t++) {
            new Thread(() -> {
                try {
                    startGate.await();
                    for (int i = 0; i < INCREMENTS_PER_THREAD; i++) counter.increment();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    doneGate.countDown();
                }
            }).start();
        }

        long t0 = System.nanoTime();
        startGate.countDown();
        doneGate.await();
        long ms = (System.nanoTime() - t0) / 1_000_000;

        int actual = counter.get();
        System.out.printf("%-14s -> %d (expected %d) %s  [%d ms]%n",
                name, actual, EXPECTED,
                actual == EXPECTED ? "OK" : "WRONG", ms);
    }
}
