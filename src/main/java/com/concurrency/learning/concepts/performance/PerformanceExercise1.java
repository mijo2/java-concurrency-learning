package com.concurrency.learning.concepts.performance;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: REDUCE LOCK CONTENTION                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Optimize a high-contention counter                              ║
 * ║                                                                               ║
 * ║  PROBLEM:                                                                     ║
 * ║  The synchronized counter creates a bottleneck                              ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Replace synchronized with LongAdder                                     ║
 * ║  2. Compare performance with original                                        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class PerformanceExercise1 {

    // SLOW VERSION: High contention
    public class SynchronizedCounter {
        private long count = 0;
        public synchronized void increment() { count++; }
        public synchronized long getCount() { return count; }
    }

    // TODO: Implement fast version using LongAdder
    public class FastCounter {
        // private final LongAdder count = new LongAdder();
        
        public void increment() {
            // count.increment();
            throw new NotImplementedException("Use LongAdder.increment()");
        }
        
        public long getCount() {
            // return count.sum();
            throw new NotImplementedException("Use LongAdder.sum()");
        }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Replace synchronized with LongAdder."
        );
    }
}
