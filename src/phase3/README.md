# Phase 3 — Virtual Threads ⭐ (Project Loom)

Goal: understand the feature that changed how Java does concurrency. A virtual
thread is a lightweight thread managed by the JVM, not the OS. You can have
*millions* of them. The old "thread-per-request, but pool them because threads
are expensive" workaround is no longer necessary for IO-bound work.

## Concepts
- **Platform thread** = thin wrapper over an OS thread (expensive, ~1MB stack).
  **Virtual thread** = cheap, JVM-scheduled, parked when it blocks.
- **Carrier threads**: virtual threads are *mounted* onto a small pool of
  platform threads while running, and *unmounted* when they block on IO/locks —
  freeing the carrier to run another virtual thread.
- Creating them: `Thread.ofVirtual().start(r)`, `Thread.startVirtualThread(r)`,
  and `Executors.newVirtualThreadPerTaskExecutor()`.
- **Pinning**: a virtual thread that blocks while it can't be unmounted keeps
  its carrier busy. Historically `synchronized` blocks caused this; recent JDKs
  mitigate most cases, but you should still know what pinning is.
- Rule of thumb: **don't pool virtual threads** — create one per task.

## Files
- `MillionThreads.java` — launch a huge number of virtual threads each doing a
  fake blocking IO call; compare time/feasibility vs platform threads.
- `PinningDemo.java` — explore what pinning is and how to observe it.

## Run
```bash
./run.sh phase3.MillionThreads
./run.sh phase3.PinningDemo
```

## Done when…
- You can explain why a virtual thread that calls `Thread.sleep` doesn't tie up
  an OS thread.
- You can articulate why you should NOT use a fixed thread pool of virtual threads.
- You know what carrier pinning is and one way to detect it
  (`-Djdk.tracePinnedThreads=full`, or JFR `jdk.VirtualThreadPinned` events).
