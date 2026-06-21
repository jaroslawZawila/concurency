package phase2;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

/**
 * YOUR TURN — fan out async work and combine the results.
 *
 * Build it:
 *   - Write `CompletableFuture<String> fetch(int id)` that simulates a slow
 *     network call: CompletableFuture.supplyAsync(() -> { sleep; return "result-"+id; }).
 *   - Kick off, say, 10 fetches at once.
 *   - Combine them: CompletableFuture.allOf(futures).thenApply(v -> collect all results).
 *   - Make ONE fetch throw. Use .exceptionally(...) or .handle(...) on that
 *     future so a single failure becomes a fallback value instead of sinking allOf.
 *
 * Then try:
 *   - thenCompose: chain a SECOND call that depends on the first's result
 *     (flatMap for futures) — contrast with thenApply (map).
 *   - anyOf: return as soon as the FIRST fetch completes.
 *   - Pass your own Executor (e.g. a fixed thread pool) to supplyAsync instead
 *     of the common ForkJoinPool, and remember to shut it down.
 *
 * Useful imports:
 *   java.util.concurrent.CompletableFuture
 *   java.util.concurrent.ExecutorService / Executors
 *
 * Run: ./run.sh phase2.CompletableFutureAggregator
 */
public class CompletableFutureAggregator {


    public static CompletableFuture<String> fetch(int id) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                if (id == 5) throw new RuntimeException("Boom");
                Thread.sleep(500L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            return "result - %d".formatted(id);
        }).exceptionally(t ->  { return "Exception" + t.getMessage(); });
    }

    public static void main(String[] args) throws Exception {

        List<CompletableFuture<String>> futures = IntStream.rangeClosed(0, 10)
                .mapToObj(CompletableFutureAggregator::fetch)
                .toList();

        CompletableFuture<String> combined = CompletableFuture
                .allOf(futures.toArray(new CompletableFuture[0]))
                .thenApply(v -> futures.stream()
                        .map(CompletableFuture::join)
                        .toList()
                        .toString());

        IO.println(combined.get());
    }
}
