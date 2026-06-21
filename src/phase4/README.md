# Phase 4 — Structured Concurrency + Scoped Values ⭐

Goal: write concurrent code that reads like sequential code, where a group of
subtasks lives and dies as a unit (no leaked threads, errors and cancellation
propagate automatically), and where context flows down cleanly.

> **Preview note:** `StructuredTaskScope` is a *preview* API in JDK 26, hence
> `--enable-preview` (already wired into `run.sh`). `ScopedValue` is final.
> The preview API has changed shape across recent JDKs — if a method name
> differs in your build, check `java.util.concurrent.StructuredTaskScope`'s
> javadoc for JDK 26 and adjust. The *concepts* below are stable.

## Concepts
- **Structured concurrency**: if you split a task into concurrent subtasks, they
  should all complete (or all be cancelled) before the parent moves on — like a
  scoped block. Open a scope, `fork()` subtasks, `join()`, then read results.
  Common policies: *all must succeed* (fail fast, cancel siblings on first error)
  and *any one success* (cancel the rest once one wins).
- **Scoped values** (`ScopedValue`): an immutable value bound for the dynamic
  extent of a `ScopedValue.where(KEY, value).run(...)` call, automatically
  visible to subtasks forked inside that extent. The modern replacement for
  `ThreadLocal` — no mutation, no leaks, cheap with millions of virtual threads.

## Files
- `StructuredFirstSuccess.java` — call two "replica" services concurrently,
  take the first successful answer, cancel the loser; and a fail-fast variant
  that aborts all subtasks if any one fails.
- `ScopedValueContext.java` — bind a request-id in a `ScopedValue` and read it
  from deep inside concurrently-forked subtasks, without passing it as a param.

## Run
```bash
./run.sh phase4.StructuredFirstSuccess
./run.sh phase4.ScopedValueContext
```

## Done when…
- You can explain how structured concurrency prevents a leaked/orphaned subtask.
- You can describe "fail-fast (all succeed)" vs "first success" join policies.
- You can say why `ScopedValue` beats `ThreadLocal` in a virtual-thread world.
