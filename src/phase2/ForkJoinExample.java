package phase2;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.LongStream;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

/**
 * YOUR TURN — divide-and-conquer parallelism for CPU-bound work.
 *
 * Build it:
 *   - Create a big long[] (e.g. 50_000_000 elements) filled with values.
 *   - Implement a RecursiveTask<Long> that sums a sub-range:
 *       * if the range is small (below a THRESHOLD), sum sequentially;
 *       * otherwise split in half, fork() one half, compute the other,
 *         then join() and add.
 *   - Run it on ForkJoinPool.commonPool() via pool.invoke(task).
 *
 * Compare three approaches and time them:
 *   1. sequential for-loop
 *   2. Arrays.stream(arr).sum()            (sequential stream)
 *   3. Arrays.stream(arr).parallel().sum() (parallel stream)
 *   4. your Fork/Join task
 *
 * Reflect:
 *   - Does parallelism actually win here? It depends on array size, core count,
 *     and THRESHOLD. Too small a threshold = task overhead dominates.
 *   - Why is Fork/Join the WRONG tool for IO-bound work? (Phase 3 answers this.)
 *
 * Useful imports:
 *   java.util.concurrent.RecursiveTask
 *   java.util.concurrent.ForkJoinPool
 *   java.util.Arrays
 *
 * Run: ./run.sh phase2.ForkJoinExample
 */
public class ForkJoinExample {

    private static final long LIMIT = 200000000;
    private static final long[] numbers = LongStream.generate(() -> new Random().nextLong(1200)).limit(LIMIT).toArray();


    static class Summer extends RecursiveTask<Long> {
        private static final int THRESHOLD = 50_000;
        private final long[] numbers;
        private final int start;
        private final int end;

        Summer(long[] numbers, int start, int end) {
            this.numbers = numbers;
            this.start = start;
            this.end = end;
        }

        @Override
        protected Long compute() {
            int length = end - start;
            if (length <= THRESHOLD) {
                long sum = 0;
                for (int i = start; i < end; i++) sum += numbers[i];
                return sum;
            }
            int mid = start + length / 2;
            Summer left = new Summer(numbers, start, mid);
            Summer right = new Summer(numbers, mid, end);
            left.fork();
            long rightResult = right.compute();
            long leftResult = left.join();
            return leftResult + rightResult;
        }
    }


    public static void main(String[] args) {
        ForkJoinPool pool = ForkJoinPool.commonPool();


        Long startTime1 = System.currentTimeMillis();
        Arrays.stream(numbers).sum();
        Long endTime1 = System.currentTimeMillis();
        IO.println(String.format("Time: %d ms", endTime1 - startTime1));

        Long startTime2 = System.currentTimeMillis();
        Arrays.stream(numbers).parallel().sum();
        Long endTime2 = System.currentTimeMillis();
        IO.println(String.format("Time: %d ms", endTime2 - startTime2));

        Long startTime = System.currentTimeMillis();
        pool.invoke(new Summer(numbers, 0, numbers.length));
        Long endTime = System.currentTimeMillis();
        IO.println(String.format("Time: %d ms", endTime - startTime));

        System.out.println("available processors = " + Runtime.getRuntime().availableProcessors());
    }
}
