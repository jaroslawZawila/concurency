# Phase 1 — Foundations

Goal: understand *why* concurrency is hard before reaching for the fancy tools.
Virtual threads and structured concurrency all sit on top of these basics.

## Concepts
- `Thread`, `Runnable`, lifecycle, `join()`, daemon threads.
- **Race conditions**: interleaved read-modify-write losing updates.
- **The Java Memory Model**: visibility, `volatile`, `synchronized`, happens-before, atomicity.
- Concurrency (many things in progress) vs parallelism (many things at once).

## Files
- `RaceConditionDemo.java` — **worked example**. A counter incremented by many
  threads that loses updates. Run it, see the wrong total. Read the comments.
- `CounterFixes.java` — **your turn**. Fix the race three ways: `synchronized`,
  `AtomicInteger`, `ReentrantLock`. Each should reliably print the correct total.
- `ThreadBasics.java` — **your turn**. Create/start/join threads; observe daemon
  vs non-daemon behavior.

## Run
```bash
./run.sh phase1.RaceConditionDemo
./run.sh phase1.CounterFixes
./run.sh phase1.ThreadBasics
```

## Done when…
- You can explain *why* `count++` is not atomic (read, increment, write).
- All three fixes in `CounterFixes` print the correct total every run.
- You can articulate the difference between a visibility bug and an atomicity bug.
