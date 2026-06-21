package phase3;

/**
 * YOUR TURN — understand carrier "pinning".
 *
 * A virtual thread normally unmounts from its carrier (an OS thread) when it
 * blocks, freeing the carrier to run other virtual threads. In some situations
 * it CAN'T unmount and stays "pinned" to its carrier — which can starve the
 * carrier pool and hurt throughput.
 *
 * Explore:
 *   1. Run a batch of virtual threads where each one blocks (e.g. sleeps) INSIDE
 *      a `synchronized` block on a shared lock. Compare throughput to blocking
 *      outside any synchronized block.
 *   2. Launch with pinning tracing to see it reported:
 *         java --enable-preview -Djdk.tracePinnedThreads=full -cp out phase3.PinningDemo
 *      (or run normally via ./run.sh and add the flag to run.sh temporarily.)
 *   3. Note the modern fix: prefer java.util.concurrent.locks.ReentrantLock over
 *      `synchronized` for sections that block, so the virtual thread can unmount.
 *      Rewrite the synchronized version with a ReentrantLock and compare.
 *
 * Background: how many carriers exist? It defaults to the number of CPU cores;
 * you can inspect/tune via the system property `jdk.virtualThreadScheduler.parallelism`.
 *
 * Run: ./run.sh phase3.PinningDemo
 */
public class PinningDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("carriers (cores) = " + Runtime.getRuntime().availableProcessors());
        // TODO: demonstrate pinning with synchronized+block, then fix with ReentrantLock.
        System.out.println("TODO: show pinning, then avoid it with ReentrantLock");
    }
}
