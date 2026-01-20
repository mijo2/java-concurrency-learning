package com.concurrency.learning.concepts.atomic_cas;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    ATOMIC VARIABLES & CAS (Compare-And-Swap)                 ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  ATOMIC OPERATIONS are indivisible - they complete entirely or not at all.  ║
 * ║  Java provides atomic classes that use CAS (Compare-And-Swap) operations   ║
 * ║  for lock-free thread safety.                                                ║
 * ║                                                                               ║
 * ║  CAS OPERATION:                                                               ║
 * ║  ┌─────────────────────────────────────────────────────────────────────────┐ ║
 * ║  │  compareAndSet(expectedValue, newValue)                                 │ ║
 * ║  │  1. Read current value                                                   │ ║
 * ║  │  2. Compare with expected value                                          │ ║
 * ║  │  3. If equal, atomically set to new value and return true               │ ║
 * ║  │  4. If not equal, return false (another thread modified it)             │ ║
 * ║  └─────────────────────────────────────────────────────────────────────────┘ ║
 * ║                                                                               ║
 * ║  ATOMIC CLASSES:                                                              ║
 * ║  - AtomicInteger, AtomicLong, AtomicBoolean                                  ║
 * ║  - AtomicReference<T>                                                         ║
 * ║  - AtomicIntegerArray, AtomicLongArray, AtomicReferenceArray                ║
 * ║  - LongAdder, DoubleAdder (high-contention counters)                        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class AtomicConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "Atomic operations are indivisible - complete entirely or not at all",
            "CAS (Compare-And-Swap) is the foundation of lock-free algorithms",
            "AtomicInteger/Long provide atomic increment, decrement, add operations",
            "AtomicReference allows atomic updates to object references",
            "LongAdder is more efficient than AtomicLong under high contention",
            "No locks means no deadlocks, but requires careful algorithm design"
        );

        String codeExample = """
            // ATOMIC INTEGER - Thread-safe counter
            AtomicInteger counter = new AtomicInteger(0);
            counter.incrementAndGet();    // Returns new value
            counter.getAndIncrement();    // Returns old value
            counter.addAndGet(10);        // Add and return new value
            counter.compareAndSet(10, 20); // CAS operation
            
            // ATOMIC WITH UPDATE FUNCTION
            counter.updateAndGet(x -> x * 2);     // Atomic multiplication
            counter.accumulateAndGet(5, Math::max); // Atomic max
            
            // ATOMIC REFERENCE - For objects
            AtomicReference<String> ref = new AtomicReference<>("initial");
            ref.compareAndSet("initial", "updated");
            
            // ATOMIC REFERENCE with CAS loop pattern
            AtomicReference<Node> head = new AtomicReference<>();
            
            public void push(Node newNode) {
                while (true) {
                    Node currentHead = head.get();
                    newNode.next = currentHead;
                    if (head.compareAndSet(currentHead, newNode)) {
                        return;  // Success!
                    }
                    // CAS failed, retry
                }
            }
            
            // LONGADDER - Better for high-contention counting
            LongAdder adder = new LongAdder();
            adder.increment();
            adder.add(10);
            long sum = adder.sum();  // Get final count
            
            // ATOMIC FIELD UPDATER - For existing fields
            class MyClass {
                volatile int value;
            }
            AtomicIntegerFieldUpdater<MyClass> updater = 
                AtomicIntegerFieldUpdater.newUpdater(MyClass.class, "value");
            updater.incrementAndGet(myInstance);
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Assuming get() + set() is atomic (it's not, use updateAndGet)",
            "ABA problem: value changed A->B->A, CAS doesn't detect it",
            "Using atomic for compound operations that need to be atomic together",
            "Not handling CAS failure properly in loops"
        );

        List<String> bestPractices = Arrays.asList(
            "Use atomic classes for simple counters and flags",
            "Use LongAdder for high-contention counting scenarios",
            "Use AtomicStampedReference to solve ABA problem",
            "Keep CAS retry loops short to avoid livelock",
            "Consider lock-based approaches for complex atomic operations"
        );

        return new ConceptResponse(
            "Atomic Variables & CAS",
            "Lock-free programming with atomic operations",
            keyPoints,
            codeExample,
            "Atomic classes provide thread-safe operations without locks using CAS.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/atomic/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            // Demo AtomicInteger vs non-atomic
            AtomicInteger atomicCounter = new AtomicInteger(0);
            int[] nonAtomicCounter = {0};  // Mutable holder
            int numThreads = 4;
            int incrementsPerThread = 1000;
            CountDownLatch latch = new CountDownLatch(numThreads * 2);
            
            // Atomic increments
            for (int i = 0; i < numThreads; i++) {
                new Thread(() -> {
                    for (int j = 0; j < incrementsPerThread; j++) {
                        atomicCounter.incrementAndGet();
                    }
                    latch.countDown();
                }).start();
            }
            
            // Non-atomic increments (will have race condition)
            for (int i = 0; i < numThreads; i++) {
                new Thread(() -> {
                    for (int j = 0; j < incrementsPerThread; j++) {
                        nonAtomicCounter[0]++;
                    }
                    latch.countDown();
                }).start();
            }
            
            latch.await();
            
            int expected = numThreads * incrementsPerThread;
            result.put("expected_count", expected);
            result.put("atomic_counter_result", atomicCounter.get());
            result.put("atomic_correct", atomicCounter.get() == expected);
            result.put("non_atomic_counter_result", nonAtomicCounter[0]);
            result.put("non_atomic_correct", nonAtomicCounter[0] == expected);
            result.put("race_condition_detected", nonAtomicCounter[0] != expected);
            
            // Demo CAS operation
            AtomicInteger casDemo = new AtomicInteger(100);
            boolean casSuccess1 = casDemo.compareAndSet(100, 200);
            boolean casSuccess2 = casDemo.compareAndSet(100, 300);
            
            result.put("cas_initial", 100);
            result.put("cas_first_attempt_100_to_200", casSuccess1);
            result.put("cas_second_attempt_100_to_300", casSuccess2);
            result.put("cas_final_value", casDemo.get());
            result.put("cas_lesson", "Second CAS failed because expected 100 but found 200");
            
            // Demo LongAdder
            LongAdder adder = new LongAdder();
            for (int i = 0; i < 1000; i++) {
                adder.increment();
            }
            result.put("longAdder_sum", adder.sum());
            
            result.put("success", true);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
}
