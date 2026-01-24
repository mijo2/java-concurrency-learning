package com.concurrency.learning.concepts.performance;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: REDUCE LOCK CONTENTION                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Optimize a high-contention counter                              ║
 * ║                                                                               ║
 * ║  PROBLEM:                                                                     ║
 * ║  Synchronized counters create bottlenecks under high contention             ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Add a LongAdder field to FastCounter                                      ║
 * ║  2. Implement increment() using LongAdder.increment()                        ║
 * ║  3. Implement getCount() using LongAdder.sum()                               ║
 * ║                                                                               ║
 * ║  LongAdder vs AtomicLong:                                                    ║
 * ║  - LongAdder is faster under high contention                                  ║
 * ║  - It maintains striped counters that reduce contention                      ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class PerformanceExercise1 {

    // SLOW VERSION: High contention on single lock
    public class SynchronizedCounter {
        private long count = 0;
        public synchronized void increment() { count++; }
        public synchronized long getCount() { return count; }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement fast version using LongAdder
     * 
     * Steps:
     * 1. Add field: private final LongAdder counter = new LongAdder();
     * 2. In increment(): counter.increment();
     * 3. In getCount(): return counter.sum();
     */
    public class FastCounter {
        // TODO: Add LongAdder field
        
        public void increment() {
            // TODO: counter.increment();
        }
        
        public long getCount() {
            // TODO: return counter.sum();
            return 0;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Add LongAdder field to FastCounter
     * 2. Implement increment() using counter.increment()
     * 3. Implement getCount() using counter.sum()
     * 4. Uncomment the thread code and result code below
     */
    public ExerciseResponse execute() {
        int numThreads = 4;
        int incrementsPerThread = 10000;
        int expectedTotal = numThreads * incrementsPerThread;
        FastCounter fastCounter = new FastCounter();
        CountDownLatch latch = new CountDownLatch(numThreads);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the thread code below after implementing FastCounter
        // ─────────────────────────────────────────────────────────────────────
        // long startTime = System.nanoTime();
        // 
        // for (int i = 0; i < numThreads; i++) {
        //     new Thread(() -> {
        //         for (int j = 0; j < incrementsPerThread; j++) {
        //             fastCounter.increment();
        //         }
        //         latch.countDown();
        //     }).start();
        // }
        // 
        // try { latch.await(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        // long endTime = System.nanoTime();
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Add LongAdder field to FastCounter, " +
            "implement increment() and getCount() using LongAdder methods. " +
            "Then uncomment the thread code and result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        long actualCount = fastCounter.getCount();
        
        Map<String, Object> result = new HashMap<>();
        result.put("numThreads", numThreads);
        result.put("incrementsPerThread", incrementsPerThread);
        result.put("expectedTotal", expectedTotal);
        result.put("actualCount", actualCount);
        result.put("timeMs", (endTime - startTime) / 1_000_000);
        
        boolean success = actualCount == expectedTotal;
        
        return new ExerciseResponse(
            "Performance Exercise 1",
            "Reduce lock contention using LongAdder",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! LongAdder provides accurate, low-contention counting!" 
                    : "Count incorrect. Expected: " + expectedTotal + ", Got: " + actualCount,
            Arrays.asList("LongAdder", "contention", "scalability", "performance")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Add field: private final LongAdder counter = new LongAdder();",
            "HINT 2: In increment(): counter.increment();",
            "HINT 3: In getCount(): return counter.sum();",
            "HINT 4: LongAdder has less contention than synchronized or AtomicLong"
        );
    }

    private String getCodeTemplate() {
        return """
            public class FastCounter {
                private final LongAdder counter = new LongAdder();
                
                public void increment() {
                    counter.increment();
                }
                
                public long getCount() {
                    return counter.sum();
                }
            }
            """;
    }
}
