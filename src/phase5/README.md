# Phase 5 — Capstone

Goal: combine everything into one realistic program and prove to yourself you
can reason about it.

## The project: a concurrent API aggregator / scraper

Build a small tool that, given a list of "URLs" (you can simulate fetches with
sleeps + occasional failures — no real network needed), does all of this:

1. **Virtual threads (Phase 3):** one virtual thread per fetch via
   `Executors.newVirtualThreadPerTaskExecutor()` — thousands of concurrent fetches.
2. **Bounded concurrency (Phase 2):** a `Semaphore` to cap *in-flight* fetches
   (e.g. at most 100 at once) so you don't hammer the "server", even though you
   have thousands of virtual threads ready to go.
3. **Structured concurrency (Phase 4):** for each page, fork subtasks (e.g.
   "fetch page" + "fetch its metadata") in a `StructuredTaskScope`; if the main
   fetch fails, cancel the metadata fetch. Optionally a "first of N mirrors wins".
4. **Scoped values (Phase 4):** attach a per-request id / trace id via
   `ScopedValue` and include it in every log line, without threading it through.
5. **Aggregation (Phase 2):** collect results into a `ConcurrentHashMap` (or
   merge `CompletableFuture`s), tally successes/failures, and print a summary.
6. **Resilience:** retry a failed fetch up to N times with a small backoff;
   apply an overall timeout.

## Stretch goals
- Add a **race test** that surfaces a bug, then fix it (e.g. an unsynchronized
  shared counter for stats — then switch to `LongAdder`/`AtomicLong`).
- Capture a thread dump while it runs and find your virtual threads.
- Record a JFR profile and look at `jdk.VirtualThreadPinned` events.

## Run
```bash
./run.sh phase5.Capstone
```

## Done when…
- It runs thousands of simulated fetches, bounded by the semaphore, on virtual
  threads, with structured scopes per item and scoped-value trace ids.
- You can point at each Phase 1–4 concept in your own code and explain why it's
  there.
