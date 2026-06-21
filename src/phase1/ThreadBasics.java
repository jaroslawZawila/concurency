package phase1;

/**
 * YOUR TURN — get comfortable with raw threads.
 *
 * Exercises (do them in order, uncomment/extend main as you go):
 *
 *   A. Start a thread that prints "hello from " + Thread.currentThread().
 *      Notice whether it prints before or after main's own print — run a few times.
 *
 *   B. join(): start a worker that sleeps 500ms then sets a result field.
 *      Without join(), main reads the result too early (null/0).
 *      Add join() and see it read the correct value.
 *
 *   C. Daemon threads: start an infinite-loop thread with setDaemon(true).
 *      Observe that the JVM exits anyway when main returns. Flip it to
 *      setDaemon(false) and watch the JVM hang. Understand why.
 *
 *   D. Inspect Thread: print getName(), isDaemon(), threadId(),
 *      and whether it isVirtual() (it isn't yet — that's Phase 3).
 *
 * Run: ./run.sh phase1.ThreadBasics
 */
public class ThreadBasics {
    public static void main(String[] args) throws InterruptedException {
        // TODO A:
        Thread worker = new Thread(() -> System.out.println("hello from " + Thread.currentThread()));
        worker.start();
         worker.join();  // TODO B: try with and without this line

        System.out.println("main thread = " + Thread.currentThread()
                + " isVirtual=" + Thread.currentThread().isVirtual());

        // TODO C & D below.
    }
}
