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

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class TimedResourceManager {
        // TODO: Add a ReentrantLock field
        private final ReentrantLock lock = new ReentrantLock();
        private int accessCount = 0;
        private List<String> accessLog = Collections.synchronizedList(new ArrayList<>());

        /**
         * TODO: Implement using tryLock(timeout, unit)
         * 
         * Steps:
         * 1. Call lock.tryLock(timeout, unit)
         * 2. If returns true: increment accessCount, log success, return true
         * 3. If returns false: log timeout, return false
         * 4. IMPORTANT: Always call lock.unlock() in finally block!
         */
        public boolean accessResource(long timeout, TimeUnit unit) throws InterruptedException {
            // TODO: Use tryLock and remember to unlock in finally!
            return false;
        }

        public int getAccessCount() { return accessCount; }
        public List<String> getAccessLog() { return accessLog; }
        public ReentrantLock getLock() { return lock; }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Test the resource manager by calling accessResource()
     * 
     * 1. Call manager.accessResource(100, TimeUnit.MILLISECONDS)
     * 2. Test with a locked resource from another thread
     * 3. Uncomment the result code
     */
    public ExerciseResponse execute() {
        TimedResourceManager manager = new TimedResourceManager();
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Test the access resource method
        // ─────────────────────────────────────────────────────────────────────
        // boolean result1 = manager.accessResource(100, TimeUnit.MILLISECONDS);
        // 
        // // Test 2: Hold lock and try from another thread (should timeout)
        // manager.getLock().lock();
        // try {
        //     Thread testThread = new Thread(() -> {
        //         try {
        //             manager.accessResource(50, TimeUnit.MILLISECONDS);
        //         } catch (InterruptedException e) {
        //             Thread.currentThread().interrupt();
        //         }
        //     });
        //     testThread.start();
        //     testThread.join();
        // } finally {
        //     manager.getLock().unlock();
        // }
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 1: Implement accessResource() using tryLock(timeout, unit), " +
            "then test it by calling the method. Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("accessCount", manager.getAccessCount());
            result.put("accessLog", manager.getAccessLog());
            
            boolean success = manager.getAccessCount() >= 1;
            
            return new ExerciseResponse(
                "Locks Exercise 1",
                "Use ReentrantLock.tryLock() with timeout",
                "INTERMEDIATE",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Great! You've implemented tryLock with timeout!" 
                        : "tryLock should return true when lock is available",
                Arrays.asList("ReentrantLock", "tryLock", "timeout", "finally")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 1 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: if (lock.tryLock(timeout, unit)) { try { ... } finally { lock.unlock(); } }",
            "HINT 2: Inside try block: accessCount++; accessLog.add(...); return true;",
            "HINT 3: If tryLock returns false: accessLog.add(\"timeout\"); return false;",
            "HINT 4: NEVER forget to unlock in finally block!"
        );
    }

    private String getCodeTemplate() {
        return """
            public boolean accessResource(long timeout, TimeUnit unit) throws InterruptedException {
                if (lock.tryLock(timeout, unit)) {
                    try {
                        accessCount++;
                        accessLog.add(Thread.currentThread().getName() + " acquired lock");
                        return true;
                    } finally {
                        lock.unlock();
                    }
                } else {
                    accessLog.add(Thread.currentThread().getName() + " timeout");
                    return false;
                }
            }
            """;
    }
}
