package phase4;

/**
 * YOUR TURN — structured concurrency with StructuredTaskScope.
 *
 * PREVIEW API (JDK 26): import java.util.concurrent.StructuredTaskScope.
 * The exact factory/method names have evolved across JDK previews. As of the
 * recent design you open a scope with a *joiner* policy, e.g.:
 *
 *   // "first subtask to succeed wins; the rest are cancelled"
 *   try (var scope = StructuredTaskScope.open(Joiner.anySuccessfulResultOrThrow())) {
 *       scope.fork(() -> callReplica("A"));
 *       scope.fork(() -> callReplica("B"));
 *       String winner = scope.join();   // returns the first success
 *   }
 *
 *   // "all must succeed; abort everything on the first failure"
 *   try (var scope = StructuredTaskScope.open()) {     // default: throw on first failure
 *       var user  = scope.fork(() -> loadUser());
 *       var order = scope.fork(() -> loadOrder());
 *       scope.join();                  // throws if either failed
 *       combine(user.get(), order.get());
 *   }
 *
 * >>> Verify these names against the JDK 26 javadoc for StructuredTaskScope and
 *     adjust if your build differs. The CONCEPT is what matters.
 *
 * Build it:
 *   - Write `String callReplica(String name)` that sleeps a random-ish amount
 *     (vary by name so results are deterministic-ish) and returns a response,
 *     and sometimes throws to simulate a failing replica.
 *   - TASK 1: race two replicas, return the first success, confirm the loser
 *     was cancelled (print when each starts/ends).
 *   - TASK 2: fail-fast — fork two subtasks where one throws; confirm join()
 *     propagates the error and the sibling is cancelled.
 *
 * Run: ./run.sh phase4.StructuredFirstSuccess
 */
public class StructuredFirstSuccess {
    public static void main(String[] args) throws Exception {
        // TODO: implement TASK 1 (first success) and TASK 2 (fail fast).
        System.out.println("TODO: race replicas with StructuredTaskScope (preview API)");
    }
}
