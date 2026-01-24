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
 * ║  YOUR TASK:                                                                   ║
 * ║  1. Add 'synchronized' keyword to increment() method                         ║
 * ║  2. Add 'synchronized' keyword to getCount() method                          ║
 * ║  3. Implement the method bodies (count++ and return count)                   ║
 * ║  4. In execute(), create threads that call increment()                       ║
 * ║  5. Uncomment the result/response code in execute()                          ║
 * ║                                                                               ║
 * ║  EXPECTED: After 2 threads each incrementing 1000 times, count = 2000        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class SynchronizationExercise1 {

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 1: Fix this class - add 'synchronized' keyword to methods
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Add 'synchronized' keyword to both methods
     * 
     * 1. Change "public void increment()" to "public synchronized void increment()"
     * 2. Implement increment(): count++
     * 3. Change "public int getCount()" to "public synchronized int getCount()"
     * 4. Implement getCount(): return count
     */
    public class ThreadSafeCounter {
        private int count = 0;

        // TODO: Add 'synchronized' keyword and implement
        public void increment() {  // Add 'synchronized' here
            // TODO: count++;
        }

        // TODO: Add 'synchronized' keyword and implement
        public int getCount() {  // Add 'synchronized' here
            // TODO: return count;
            return 0;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create threads that increment the counter, then uncomment result code
     */
    public ExerciseResponse execute() {
        ThreadSafeCounter counter = new ThreadSafeCounter();
        int numThreads = 2;
        int incrementsPerThread = 1000;
        int expectedCount = numThreads * incrementsPerThread;
        CountDownLatch latch = new CountDownLatch(numThreads);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Create and run threads that increment the counter
        // ─────────────────────────────────────────────────────────────────────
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
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 1: Add 'synchronized' to increment() and getCount(), implement their bodies, " +
            "then create threads that call increment(). Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            int actualCount = counter.getCount();
            
            Map<String, Object> result = new HashMap<>();
            result.put("expectedCount", expectedCount);
            result.put("actualCount", actualCount);
            result.put("threadsUsed", numThreads);
            result.put("incrementsPerThread", incrementsPerThread);
            
            boolean success = actualCount == expectedCount;
            
            return new ExerciseResponse(
                "Synchronization Exercise 1",
                "Create a thread-safe counter using synchronized methods",
                "BEGINNER",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Perfect! Your counter is thread-safe!" 
                        : "Race condition detected! Expected: " + expectedCount + ", Got: " + actualCount,
                Arrays.asList("synchronized", "thread-safe", "monitor", "mutual exclusion")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 1 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Add 'synchronized' keyword: public synchronized void increment()",
            "HINT 2: Add 'synchronized' keyword: public synchronized int getCount()",
            "HINT 3: In increment(): count++",
            "HINT 4: In getCount(): return count",
            "HINT 5: synchronized ensures only one thread executes the method at a time"
        );
    }

    private String getCodeTemplate() {
        return """
            public class ThreadSafeCounter {
                private int count = 0;
                
                public synchronized void increment() {
                    count++;
                }
                
                public synchronized int getCount() {
                    return count;
                }
            }
            
            // In execute():
            Runnable task = () -> {
                for (int i = 0; i < incrementsPerThread; i++) {
                    counter.increment();
                }
                latch.countDown();
            };
            for (int i = 0; i < numThreads; i++) {
                new Thread(task).start();
            }
            latch.await();
            """;
    }
}
