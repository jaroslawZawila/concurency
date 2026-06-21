# Learning Concurrency in Java 26

A self-paced, hands-on roadmap. Each phase is a Java package under `src/` with a
`README.md`, a worked example or two, and exercise stubs full of `TODO`s and hints.

## Prerequisites

- **JDK 26** on your PATH. Check with `java --version` (must say 26).
  Your terminal currently defaults to JDK 8 — install/select 26, e.g. with
  [SDKMAN](https://sdkman.io/): `sdk install java 26-open && sdk use java 26-open`.
- Why preview flags? **Virtual Threads** and **Scoped Values** are final APIs,
  but **Structured Concurrency** (`StructuredTaskScope`) is still a *preview*
  API in JDK 26, so everything is compiled/run with `--enable-preview`.

## How to run anything

```bash
./run.sh phase1.RaceConditionDemo      # compiles all of src/, runs that class
```

The helper compiles every file under `src/` into `out/` and runs the
fully-qualified class you name. (`out/` is git-ignored.)

## The roadmap

| Phase | Topic | Package |
|------|-------|---------|
| 1 | Foundations: threads, races, the memory model | [`src/phase1`](src/phase1) |
| 2 | `java.util.concurrent` toolkit | [`src/phase2`](src/phase2) |
| 3 | ⭐ Virtual Threads (Project Loom) | [`src/phase3`](src/phase3) |
| 4 | ⭐ Structured Concurrency + Scoped Values | [`src/phase4`](src/phase4) |
| 5 | Capstone project | [`src/phase5`](src/phase5) |

Work top to bottom — later phases build on earlier ones. Each phase README lists
"Done when…" criteria so you know when to move on.

## Progress checklist

- [ ] **Phase 0** — JDK 26 installed, `./run.sh phase1.RaceConditionDemo` works
- [ ] **Phase 1** — Foundations
  - [ ] Understand the broken counter (`RaceConditionDemo`)
  - [ ] Fix it 3 ways (`CounterFixes`)
  - [ ] Thread basics (`ThreadBasics`)
- [ ] **Phase 2** — java.util.concurrent
  - [ ] Producer/consumer with `BlockingQueue` (`ProducerConsumer`)
  - [ ] Fan-out/fan-in with `CompletableFuture` (`CompletableFutureAggregator`)
  - [ ] Parallelism with Fork/Join (`ForkJoinExample`)
- [ ] **Phase 3** — Virtual Threads
  - [ ] A million virtual threads (`MillionThreads`)
  - [ ] Observe carrier pinning (`PinningDemo`)
- [ ] **Phase 4** — Structured Concurrency + Scoped Values
  - [ ] First-success / cancel-the-loser (`StructuredFirstSuccess`)
  - [ ] Request context via `ScopedValue` (`ScopedValueContext`)
- [ ] **Phase 5** — Capstone (`Capstone`)

## A note on testing concurrency

Bugs hide behind timing. Throughout, practice *reproducing* races:
- Run many iterations in a loop.
- Use a `CountDownLatch` so all threads start at the same instant (maximizes contention).
- For deep memory-model experiments, look into [jcstress](https://github.com/openjdk/jcstress).
