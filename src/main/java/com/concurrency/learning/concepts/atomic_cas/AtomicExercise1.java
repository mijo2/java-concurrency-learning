package com.concurrency.learning.concepts.atomic_cas;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: ATOMICINTEGER COUNTER                                ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a thread-safe statistics tracker using AtomicInteger  ║
 * ║                                                                               ║
 * ║  SCENARIO:                                                                    ║
 * ║  Track request statistics: total count, success count, error count          ║
 * ║  Multiple threads will be recording statistics simultaneously               ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for TODO sections in RequestStatistics class):              ║
 * ║  1. Change the int fields to AtomicInteger                                   ║
 * ║  2. Implement recordSuccess() using incrementAndGet()                        ║
 * ║  3. Implement recordError() using incrementAndGet()                          ║
 * ║  4. Implement getters using get()                                            ║
 * ║  5. Implement getSuccessRate() calculation                                   ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class AtomicExercise1 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class RequestStatistics {
        // TODO: Change these to AtomicInteger
        // Example: private final AtomicInteger totalRequests = new AtomicInteger(0);
        private final AtomicInteger totalRequests = new AtomicInteger(0);
        private final AtomicInteger successCount = new AtomicInteger(0);
        private final AtomicInteger errorCount = new AtomicInteger(0);

        /**
         * TODO: Record a successful request
         * Increment both totalRequests and successCount using incrementAndGet()
         */
        public void recordSuccess() {
            // TODO: totalRequests.incrementAndGet();
            // TODO: successCount.incrementAndGet();
        }

        /**
         * TODO: Record a failed request
         * Increment both totalRequests and errorCount using incrementAndGet()
         */
        public void recordError() {
            // TODO: totalRequests.incrementAndGet();
            // TODO: errorCount.incrementAndGet();
        }

        /**
         * TODO: Calculate and return success rate as percentage
         * @return success rate (0.0 to 100.0)
         */
        public double getSuccessRate() {
            // TODO: Get total, if 0 return 0.0, otherwise return (success * 100.0) / total
            return 0.0;
        }

        public int getTotalRequests() { 
            return totalRequests.get();
        }
        public int getSuccessCount() { 
            return successCount.get();
        }
        public int getErrorCount() { 
            return errorCount.get();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create threads that record statistics, then verify results
     * 
     * 1. Create threads that call recordSuccess() or recordError()
     * 2. Start all threads
     * 3. Wait for all threads to complete
     * 4. Uncomment the result verification code
     */
    public ExerciseResponse execute() {
        RequestStatistics stats = new RequestStatistics();
        int numThreads = 4;
        int operationsPerThread = 250;
        CountDownLatch latch = new CountDownLatch(numThreads);
        
        int expectedTotal = numThreads * operationsPerThread;
        int expectedSuccess = (numThreads / 2) * operationsPerThread;
        int expectedError = (numThreads / 2) * operationsPerThread;
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Create threads to record statistics
        // ─────────────────────────────────────────────────────────────────────
        // 2 threads record success, 2 threads record error
        // for (int i = 0; i < numThreads; i++) {
        //     final boolean recordSuccess = (i % 2 == 0);
        //     new Thread(() -> {
        //         for (int j = 0; j < operationsPerThread; j++) {
        //             if (recordSuccess) {
        //                 stats.recordSuccess();
        //             } else {
        //                 stats.recordError();
        //             }
        //         }
        //         latch.countDown();
        //     }, "StatsThread-" + i).start();
        // }
        // latch.await();
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 1: Implement recordSuccess() and recordError() using incrementAndGet(), " +
            "then create threads that record statistics. Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("totalRequests", stats.getTotalRequests());
            result.put("successCount", stats.getSuccessCount());
            result.put("errorCount", stats.getErrorCount());
            result.put("successRate", stats.getSuccessRate());
            result.put("expectedTotal", expectedTotal);
            
            boolean totalCorrect = stats.getTotalRequests() == expectedTotal;
            boolean successCorrect = stats.getSuccessCount() == expectedSuccess;
            boolean errorCorrect = stats.getErrorCount() == expectedError;
            boolean success = totalCorrect && successCorrect && errorCorrect;
            
            return new ExerciseResponse(
                "Atomic Exercise 1",
                "Thread-safe statistics using AtomicInteger",
                "BEGINNER",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Excellent! Your statistics are thread-safe with AtomicInteger!" 
                        : "Counts incorrect. Expected total: " + expectedTotal + ", Got: " + stats.getTotalRequests(),
                Arrays.asList("AtomicInteger", "incrementAndGet()", "get()", "lock-free")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 1 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: In recordSuccess(): totalRequests.incrementAndGet(); successCount.incrementAndGet();",
            "HINT 2: In recordError(): totalRequests.incrementAndGet(); errorCount.incrementAndGet();",
            "HINT 3: In getSuccessRate(): int total = totalRequests.get(); return total == 0 ? 0.0 : (successCount.get() * 100.0) / total;"
        );
    }

    private String getCodeTemplate() {
        return """
            public class RequestStatistics {
                private final AtomicInteger totalRequests = new AtomicInteger(0);
                private final AtomicInteger successCount = new AtomicInteger(0);
                private final AtomicInteger errorCount = new AtomicInteger(0);
                
                public void recordSuccess() {
                    totalRequests.incrementAndGet();
                    successCount.incrementAndGet();
                }
                
                public void recordError() {
                    totalRequests.incrementAndGet();
                    errorCount.incrementAndGet();
                }
                
                public double getSuccessRate() {
                    int total = totalRequests.get();
                    return total == 0 ? 0.0 : (successCount.get() * 100.0) / total;
                }
            }
            """;
    }
}
