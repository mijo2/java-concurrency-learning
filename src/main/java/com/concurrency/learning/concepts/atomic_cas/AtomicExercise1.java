package com.concurrency.learning.concepts.atomic_cas;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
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
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use AtomicInteger for all counters                                       ║
 * ║  2. Implement recordSuccess() - increment both total and success            ║
 * ║  3. Implement recordError() - increment both total and error                ║
 * ║  4. Implement getSuccessRate() - calculate success/total ratio              ║
 * ║                                                                               ║
 * ║  METHODS TO USE:                                                              ║
 * ║  - incrementAndGet(): atomically increment and return new value             ║
 * ║  - get(): get current value                                                  ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class AtomicExercise1 {

    public class RequestStatistics {
        // TODO: Use AtomicInteger instead of int
        // private final AtomicInteger totalRequests = new AtomicInteger(0);
        // private final AtomicInteger successCount = new AtomicInteger(0);
        // private final AtomicInteger errorCount = new AtomicInteger(0);
        
        private int totalRequests = 0;
        private int successCount = 0;
        private int errorCount = 0;

        /**
         * TODO: Implement using atomic operations
         * Record a successful request
         */
        public void recordSuccess() {
            // totalRequests.incrementAndGet();
            // successCount.incrementAndGet();
            totalRequests++;  // NOT thread-safe!
            successCount++;
        }

        /**
         * TODO: Implement using atomic operations
         * Record a failed request
         */
        public void recordError() {
            // totalRequests.incrementAndGet();
            // errorCount.incrementAndGet();
            totalRequests++;  // NOT thread-safe!
            errorCount++;
        }

        /**
         * TODO: Implement to return success rate
         * @return success rate as percentage (0.0 to 100.0)
         */
        public double getSuccessRate() {
            // int total = totalRequests.get();
            // if (total == 0) return 0.0;
            // return (successCount.get() * 100.0) / total;
            if (totalRequests == 0) return 0.0;
            return (successCount * 100.0) / totalRequests;
        }

        public int getTotalRequests() { 
            return totalRequests;  // return totalRequests.get();
        }
        public int getSuccessCount() { 
            return successCount;  // return successCount.get();
        }
        public int getErrorCount() { 
            return errorCount;  // return errorCount.get();
        }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Convert RequestStatistics to use AtomicInteger " +
            "for thread-safe statistics tracking."
        );
    }
}
