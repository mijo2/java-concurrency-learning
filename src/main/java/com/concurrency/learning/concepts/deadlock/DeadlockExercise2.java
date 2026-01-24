package com.concurrency.learning.concepts.deadlock;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: TRYLOCK WITH TIMEOUT                                 ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Use tryLock with timeout to prevent deadlock                    ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Use ReentrantLock.tryLock(timeout, unit) to attempt lock acquisition    ║
 * ║  2. If first lock acquired but second fails, release first and retry       ║
 * ║  3. Use backoff between retries to avoid livelock                           ║
 * ║                                                                               ║
 * ║  KEY CONCEPT: tryLock() never blocks indefinitely!                           ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class DeadlockExercise2 {

    private final ReentrantLock lock1 = new ReentrantLock();
    private final ReentrantLock lock2 = new ReentrantLock();

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement safe dual-lock acquisition with timeout
     * 
     * Algorithm:
     * 1. Calculate deadline = System.nanoTime() + unit.toNanos(timeout)
     * 2. Loop while not past deadline:
     *    a. Try to acquire lock1 with remaining time
     *    b. If lock1 acquired, try to acquire lock2 with remaining time
     *    c. If both acquired, return true
     *    d. If lock2 failed, release lock1, sleep briefly, retry
     * 3. If deadline passed without both locks, return false
     */
    public boolean acquireBothLocks(long timeout, TimeUnit unit) throws InterruptedException {
        // TODO: Implement the algorithm above
        // Use lock1.tryLock(timeout, unit) and lock2.tryLock(timeout, unit)
        // Remember to release lock1 if lock2 acquisition fails
        return false;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public void releaseBothLocks() {
        if (lock2.isHeldByCurrentThread()) lock2.unlock();
        if (lock1.isHeldByCurrentThread()) lock1.unlock();
    }

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement acquireBothLocks() with tryLock and timeout
     * 2. If first lock acquired but second fails, release first and retry
     * 3. Use backoff between retries to avoid livelock
     * 4. Uncomment the code below
     */
    public ExerciseResponse execute() {
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing acquireBothLocks()
        // ─────────────────────────────────────────────────────────────────────
        // boolean acquired = false;
        // try {
        //     acquired = acquireBothLocks(1, TimeUnit.SECONDS);
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement acquireBothLocks() using tryLock() with timeout. " +
            "If first lock acquired but second fails, release first and retry with backoff. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("locksAcquired", acquired);
        result.put("lock1HeldByCurrentThread", lock1.isHeldByCurrentThread());
        result.put("lock2HeldByCurrentThread", lock2.isHeldByCurrentThread());
        
        boolean success = acquired && lock1.isHeldByCurrentThread() && lock2.isHeldByCurrentThread();
        
        // Clean up
        releaseBothLocks();
        
        return new ExerciseResponse(
            "Deadlock Exercise 2",
            "Use tryLock with timeout for safe lock acquisition",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Both locks acquired with timeout mechanism!" 
                    : "Failed to acquire both locks. Check tryLock implementation.",
            Arrays.asList("tryLock", "timeout", "deadlock prevention", "backoff")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: long deadline = System.nanoTime() + unit.toNanos(timeout);",
            "HINT 2: if (lock1.tryLock(remainingTime, TimeUnit.NANOSECONDS)) { ... }",
            "HINT 3: If lock2 fails: lock1.unlock(); Thread.sleep(random_backoff);",
            "HINT 4: Calculate remaining time: deadline - System.nanoTime()"
        );
    }

    private String getCodeTemplate() {
        return """
            public boolean acquireBothLocks(long timeout, TimeUnit unit) throws InterruptedException {
                long deadline = System.nanoTime() + unit.toNanos(timeout);
                
                while (true) {
                    if (lock1.tryLock(deadline - System.nanoTime(), TimeUnit.NANOSECONDS)) {
                        try {
                            if (lock2.tryLock(deadline - System.nanoTime(), TimeUnit.NANOSECONDS)) {
                                return true;  // Both locks acquired!
                            }
                        } finally {
                            if (!lock2.isHeldByCurrentThread()) {
                                lock1.unlock();  // Release lock1 if we didn't get lock2
                            }
                        }
                    }
                    
                    if (System.nanoTime() >= deadline) {
                        return false;  // Timeout
                    }
                    Thread.sleep(10);  // Backoff before retry
                }
            }
            """;
    }
}
