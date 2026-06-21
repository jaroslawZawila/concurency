package phase4;

/**
 * YOUR TURN — propagate context with ScopedValue (final API in JDK 26).
 *
 * ScopedValue replaces ThreadLocal for the common "carry request context down
 * the call stack" case. It is immutable and bound only for the dynamic extent
 * of a run()/call(), and it flows into subtasks forked by StructuredTaskScope.
 *
 * Sketch:
 *
 *   static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();
 *
 *   void handleRequest(String id) {
 *       ScopedValue.where(REQUEST_ID, id).run(() -> {
 *           // anything called here (and subtasks forked here) can read REQUEST_ID
 *           doWork();
 *       });
 *   }
 *
 *   void doWork() {
 *       // no parameter threading needed:
 *       System.out.println("[" + REQUEST_ID.get() + "] doing work on " + Thread.currentThread());
 *   }
 *
 * Build it:
 *   - Define a REQUEST_ID ScopedValue.
 *   - Simulate handling 3 requests concurrently (one virtual thread each),
 *     each binding a different id, each calling a deep method that reads
 *     REQUEST_ID.get(). Show that values never bleed between requests.
 *   - BONUS: inside one request, fork subtasks with StructuredTaskScope and
 *     confirm they all see the SAME inherited REQUEST_ID.
 *   - Contrast: REQUEST_ID.get() OUTSIDE any where(...) throws — values aren't
 *     "set and forgotten" like ThreadLocal; they're scoped.
 *
 * Useful: java.lang.ScopedValue
 *
 * Run: ./run.sh phase4.ScopedValueContext
 */
public class ScopedValueContext {
    public static void main(String[] args) throws Exception {
        // TODO: bind REQUEST_ID and read it from deep / from forked subtasks.
        System.out.println("TODO: carry request context with ScopedValue");
    }
}
