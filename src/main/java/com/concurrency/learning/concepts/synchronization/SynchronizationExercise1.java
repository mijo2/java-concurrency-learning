package com.concurrency.learning.concepts.synchronization;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CountDownLatch;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: SYNCHRONIZED METHODS - THREAD-SAFE COUNTER           ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Create a thread-safe counter using synchronized methods          ║
 * ║                                                                               ║
 * ║  PROBLEM SCENARIO:                                                            ║
 * ║  Multiple threads incrementing a counter simultaneously can cause lost       ║
 * ║  updates due to the race condition in read-modify-write operations.          ║
 * ║                                                                               ║
 * ║  count++ is NOT atomic! It involves:                                          ║
 * ║  1. Read current value                                                        ║
 * ║  2. Add 1                                                                     ║
 * ║  3. Write new value                                                           ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Complete the ThreadSafeCounter class                                      ║
 * ║  2. Make increment() and getCount() methods synchronized                     ║
 * ║  3. Verify the counter works correctly with multiple threads                 ║
 * ║                                                                               ║
 * ║  EXPECTED: After 2 threads each incrementing 1000 times, count = 2000        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class SynchronizationExercise1 {

    /**
     * TODO: Complete this class with synchronized methods
     * 
     * REQUIREMENTS:
     * 1. Add 'synchronized' keyword to increment() method
     * 2. Add 'synchronized' keyword to getCount() method
     * 3. Both methods must lock on the same monitor (this)
     */
    public class ThreadSafeCounter {
        private int count = 0;

        // TODO: Make this method synchronized
        public void increment() {
            count++;
        }

        // TODO: Make this method synchronized
        public int getCount() {
            return count;
        }
    }

    /**
     * Executes the exercise by running multiple threads against the counter.
     */
    public ExerciseResponse execute() {
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION STARTS HERE
        // ═══════════════════════════════════════════════════════════════════
        
        throw new NotImplementedException(
            "Exercise 1 not implemented. Make the ThreadSafeCounter methods synchronized " +
            "and verify thread safety with multiple threads. See docstring for details."
        );
        
        // TEMPLATE CODE (uncomment and modify after making methods synchronized):
        //
        // ThreadSafeCounter counter = new ThreadSafeCounter();
        // int numThreads = 2;
        // int incrementsPerThread = 1000;
        // CountDownLatch latch = new CountDownLatch(numThreads);
        //
        // Runnable task = () -> {
        //     for (int i = 0; i < incrementsPerThread; i++) {
        //         counter.increment();
        //     }
        //     latch.countDown();
        // };
        //
        // for (int i = 0; i < numThreads; i++) {
        //     new Thread(task, "CounterThread-" + i).start();
        // }
        //
        // latch.await();
        //
        // int expectedCount = numThreads * incrementsPerThread;
        // int actualCount = counter.getCount();
        //
        // Map<String, Object> result = new HashMap<>();
        // result.put("expectedCount", expectedCount);
        // result.put("actualCount", actualCount);
        // result.put("threadsUsed", numThreads);
        // result.put("incrementsPerThread", incrementsPerThread);
        //
        // boolean success = actualCount == expectedCount;
        //
        // return new ExerciseResponse(
        //     "Synchronization Exercise 1",
        //     "Create a thread-safe counter using synchronized methods",
        //     "BEGINNER",
        //     getHints(),
        //     getCodeTemplate(),
        //     result,
        //     success,
        //     success ? "Perfect! Your counter is thread-safe!" 
        //             : "Race condition detected! Did you add 'synchronized' to both methods?",
        //     Arrays.asList("synchronized", "thread-safe", "monitor", "mutual exclusion")
        // );
        
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION ENDS HERE
        // ═══════════════════════════════════════════════════════════════════
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: public synchronized void increment() { ... }",
            "HINT 2: public synchronized int getCount() { ... }",
            "HINT 3: Both methods must be synchronized on the same object",
            "HINT 4: synchronized methods lock on 'this' by default"
        );
    }

    private String getCodeTemplate() {
        return """
            public class ThreadSafeCounter {
                private int count = 0;
                
                public synchronized void increment() {
                    count++;  // Thread-safe with synchronized
                }
                
                public synchronized int getCount() {
                    return count;  // Also synchronized for visibility
                }
            }
            """;
    }
}
