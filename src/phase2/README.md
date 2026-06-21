# Phase 2 — the `java.util.concurrent` toolkit

Goal: stop writing raw `synchronized` and learn the standard library that
almost everyone actually uses.

## Concepts
- Executors & pools: `ExecutorService`, `Future`, `Callable`, pool sizing.
- Concurrent collections: `ConcurrentHashMap`, `BlockingQueue`, `CopyOnWriteArrayList`.
- Coordination: `CountDownLatch`, `Semaphore`, `CyclicBarrier`, `Phaser`.
- Async composition: `CompletableFuture` (`thenApply`, `thenCompose`, `allOf`, `anyOf`).
- Parallelism for CPU-bound work: Fork/Join, parallel streams.

## Files
- `ProducerConsumer.java` — bounded `BlockingQueue`; producers offer work,
  consumers take it; use a "poison pill" to shut down cleanly.
- `CompletableFutureAggregator.java` — fan out N async "fetches", combine
  results with `allOf`, handle one that fails without sinking the whole batch.
- `ForkJoinExample.java` — parallel sum/merge-sort with `RecursiveTask`, and
  compare against a sequential stream and a `parallelStream`.

## Run
```bash
./run.sh phase2.ProducerConsumer
./run.sh phase2.CompletableFutureAggregator
./run.sh phase2.ForkJoinExample
```

## Done when…
- You can explain when a `BlockingQueue` backpressures a producer (queue full).
- You can compose two dependent async calls with `thenCompose` (not nested `get()`).
- You can say when Fork/Join helps (CPU-bound, divisible) and when it doesn't (IO-bound).
