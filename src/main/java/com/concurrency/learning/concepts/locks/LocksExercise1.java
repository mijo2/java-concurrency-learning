package com.concurrency.learning.concepts.locks;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: REENTRANTLOCK WITH TRY-LOCK                          ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a resource manager with timeout-based locking         ║
 * ║                                                                               ║
 * ║  SCENARIO:                                                                    ║
 * ║  You have a shared resource that should not cause threads to wait           ║
 * ║  indefinitely. Use tryLock with timeout to avoid deadlocks.                 ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create a ReentrantLock for the resource                                  ║
 * ║  2. Use tryLock(timeout, TimeUnit) for lock acquisition                     ║
 * ║  3. Return true if resource was accessed, false if timeout occurred         ║
 * ║  4. Always unlock in finally block                                           ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service  
public class LocksExercise1 {

    public class TimedResourceManager {
        // TODO: Create a ReentrantLock
        // private final ReentrantLock lock = new ReentrantLock();
        private int accessCount = 0;
        private List<String> accessLog = Collections.synchronizedList(new ArrayList<>());

        /**
         * TODO: Implement this method
         * 
         * Try to access the resource with a timeout.
         * If lock is acquired within timeout, increment accessCount and return true.
         * If timeout expires, log the failure and return false.
         * 
         * @param timeout maximum time to wait
         * @param unit time unit
         * @return true if accessed, false if timeout
         */
        public boolean accessResource(long timeout, TimeUnit unit) throws InterruptedException {
            // TODO: Implement using tryLock(timeout, unit)
            // if (lock.tryLock(timeout, unit)) {
            //     try {
            //         accessCount++;
            //         accessLog.add(Thread.currentThread().getName() + " acquired lock");
            //         Thread.sleep(100);  // Simulate work
            //         return true;
            //     } finally {
            //         lock.unlock();
            //     }
            // } else {
            //     accessLog.add(Thread.currentThread().getName() + " timeout waiting for lock");
            //     return false;
            // }
            
            throw new NotImplementedException("Implement tryLock with timeout");
        }

        public int getAccessCount() { return accessCount; }
        public List<String> getAccessLog() { return accessLog; }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Create a TimedResourceManager that uses " +
            "ReentrantLock.tryLock() with timeout to avoid indefinite waiting."
        );
    }
}
