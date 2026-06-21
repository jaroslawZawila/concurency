package phase2;

/**
 * YOUR TURN — classic producer/consumer over a bounded BlockingQueue.
 *
 * Build it:
 *   - Use an ArrayBlockingQueue<Integer> with a SMALL capacity (e.g. 4) so you
 *     can observe backpressure: when the queue is full, producer.put() blocks.
 *   - Start P producer threads that put() integers (e.g. 0..N).
 *   - Start C consumer threads that take() and "process" them.
 *   - Shut down cleanly with a "poison pill": after producers finish, put one
 *     sentinel value per consumer; each consumer stops when it takes a sentinel.
 *
 * Observe:
 *   - Why put()/take() are better than offer()/poll() here (they block instead
 *     of spinning or dropping work).
 *   - What happens if capacity is 1 vs 1000.
 *
 * Useful imports:
 *   java.util.concurrent.ArrayBlockingQueue
 *   java.util.concurrent.BlockingQueue
 *   java.util.concurrent.atomic.AtomicInteger   // to total what consumers saw
 *
 * Run: ./run.sh phase2.ProducerConsumer
 */
public class ProducerConsumer {
    public static void main(String[] args) throws Exception {
        // TODO: implement the pipeline described above.
        System.out.println("TODO: build a bounded producer/consumer pipeline");
    }
}
