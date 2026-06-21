package phase5;

/**
 * YOUR TURN — the capstone. See src/phase5/README.md for the full brief.
 *
 * A concurrent API aggregator that ties together everything:
 *   - virtual-thread-per-task executor              (Phase 3)
 *   - a Semaphore bounding in-flight fetches         (Phase 2)
 *   - StructuredTaskScope per page (fetch + metadata) (Phase 4, preview)
 *   - a ScopedValue trace id in every log line        (Phase 4)
 *   - ConcurrentHashMap / atomics for aggregation     (Phase 1 & 2)
 *   - retries with backoff + an overall timeout       (resilience)
 *
 * Suggested shape:
 *
 *   static final ScopedValue<String> TRACE_ID = ScopedValue.newInstance();
 *   static final Semaphore IN_FLIGHT = new Semaphore(100);
 *
 *   String fetch(String url) { acquire; try { sleep/maybe-fail; return body; } finally { release; } }
 *
 *   void process(String url) {
 *       ScopedValue.where(TRACE_ID, idFor(url)).run(() -> {
 *           try (var scope = StructuredTaskScope.open()) {
 *               var body = scope.fork(() -> fetch(url));
 *               var meta = scope.fork(() -> fetchMeta(url));
 *               scope.join();
 *               record(url, body.get(), meta.get());
 *           }
 *       });
 *   }
 *
 *   main: try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
 *       urls.forEach(u -> exec.submit(() -> process(u)));
 *   }  // close() waits for all
 *   ...print summary...
 *
 * Build incrementally — get a single fetch working, then add one concept at a time.
 *
 * Run: ./run.sh phase5.Capstone
 */
public class Capstone {
    public static void main(String[] args) throws Exception {
        // TODO: build the aggregator described above and in the phase README.
        System.out.println("TODO: build the concurrent aggregator capstone");
    }
}
