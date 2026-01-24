package com.concurrency.learning.concepts.deadlock;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                         DEADLOCK AVOIDANCE                                   ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  DEADLOCK occurs when threads are blocked forever, each waiting for a       ║
 * ║  lock held by another thread in a circular dependency.                       ║
 * ║                                                                               ║
 * ║  FOUR CONDITIONS FOR DEADLOCK (all required):                                ║
 * ║  1. Mutual Exclusion    - Resources cannot be shared                        ║
 * ║  2. Hold and Wait       - Thread holds lock while waiting for another       ║
 * ║  3. No Preemption       - Locks cannot be forcibly taken                    ║
 * ║  4. Circular Wait       - Circular chain of threads waiting                 ║
 * ║                                                                               ║
 * ║  DEADLOCK EXAMPLE:                                                            ║
 * ║  Thread 1: locks A, waits for B                                              ║
 * ║  Thread 2: locks B, waits for A                                              ║
 * ║  Result: Both threads blocked forever!                                       ║
 * ║                                                                               ║
 * ║  PREVENTION STRATEGIES:                                                       ║
 * ║  - Lock ordering (always acquire locks in same order)                        ║
 * ║  - Lock timeout (tryLock with timeout)                                       ║
 * ║  - Deadlock detection (thread dump analysis)                                 ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class DeadlockConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "Deadlock requires: mutual exclusion, hold-and-wait, no preemption, circular wait",
            "Break any condition to prevent deadlock",
            "Lock ordering: always acquire locks in consistent global order",
            "Use tryLock() with timeout to avoid indefinite waiting",
            "Use thread dumps to detect deadlocks in production",
            "Consider lock-free algorithms to eliminate lock-related deadlocks"
        );

        String codeExample = """
            // DEADLOCK-PRONE CODE (DO NOT USE)
            class DeadlockExample {
                Object lockA = new Object();
                Object lockB = new Object();
                
                void method1() {
                    synchronized(lockA) {      // Thread 1 holds A
                        synchronized(lockB) {  // Thread 1 waits for B
                            // ...
                        }
                    }
                }
                
                void method2() {
                    synchronized(lockB) {      // Thread 2 holds B
                        synchronized(lockA) {  // Thread 2 waits for A → DEADLOCK!
                            // ...
                        }
                    }
                }
            }
            
            // FIX 1: LOCK ORDERING (always A before B)
            void method1Fixed() {
                synchronized(lockA) {
                    synchronized(lockB) { /* ... */ }
                }
            }
            
            void method2Fixed() {
                synchronized(lockA) {      // Same order!
                    synchronized(lockB) { /* ... */ }
                }
            }
            
            // FIX 2: TRY-LOCK WITH TIMEOUT
            ReentrantLock lockA = new ReentrantLock();
            ReentrantLock lockB = new ReentrantLock();
            
            void safeMethod() {
                while (true) {
                    if (lockA.tryLock(100, TimeUnit.MILLISECONDS)) {
                        try {
                            if (lockB.tryLock(100, TimeUnit.MILLISECONDS)) {
                                try {
                                    // Got both locks!
                                    return;
                                } finally {
                                    lockB.unlock();
                                }
                            }
                        } finally {
                            lockA.unlock();
                        }
                    }
                    // Backoff and retry
                    Thread.sleep(10);
                }
            }
            
            // FIX 3: LOCK ORDERING BY HASH/ID
            void transfer(Account from, Account to, int amount) {
                Account first = from.id < to.id ? from : to;
                Account second = from.id < to.id ? to : from;
                
                synchronized(first) {
                    synchronized(second) {
                        // Safe: consistent ordering
                    }
                }
            }
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Acquiring locks in different orders across methods",
            "Holding locks while calling external code (callbacks)",
            "Nested synchronized blocks without consistent ordering",
            "Using Thread.stop() (deprecated, doesn't release locks)"
        );

        List<String> bestPractices = Arrays.asList(
            "Define a global lock ordering and document it",
            "Use tryLock() with timeout for flexibility",
            "Keep synchronized blocks as small as possible",
            "Consider higher-level concurrency utilities",
            "Use thread dumps (jstack) to diagnose deadlocks"
        );

        return new ConceptResponse(
            "Deadlock Avoidance",
            "Preventing and detecting deadlock situations",
            keyPoints,
            codeExample,
            "Deadlocks can be prevented by breaking one of the four required conditions.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/deadlock/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        // Demo: Safe lock acquisition with ordering
        ReentrantLock lock1 = new ReentrantLock();
        ReentrantLock lock2 = new ReentrantLock();
        
        CountDownLatch done = new CountDownLatch(2);
        List<String> log = Collections.synchronizedList(new ArrayList<>());
        
        // Both threads acquire in same order - no deadlock
        Runnable task1 = () -> {
            try {
                if (lock1.tryLock(1, TimeUnit.SECONDS)) {
                    try {
                        log.add("Thread 1: acquired lock1");
                        Thread.sleep(50);
                        if (lock2.tryLock(1, TimeUnit.SECONDS)) {
                            try {
                                log.add("Thread 1: acquired lock2");
                            } finally {
                                lock2.unlock();
                            }
                        }
                    } finally {
                        lock1.unlock();
                    }
                }
            } catch (InterruptedException e) {}
            done.countDown();
        };
        
        Runnable task2 = () -> {
            try {
                if (lock1.tryLock(1, TimeUnit.SECONDS)) {  // Same order!
                    try {
                        log.add("Thread 2: acquired lock1");
                        Thread.sleep(50);
                        if (lock2.tryLock(1, TimeUnit.SECONDS)) {
                            try {
                                log.add("Thread 2: acquired lock2");
                            } finally {
                                lock2.unlock();
                            }
                        }
                    } finally {
                        lock1.unlock();
                    }
                }
            } catch (InterruptedException e) {}
            done.countDown();
        };
        
        try {
            new Thread(task1, "Thread-1").start();
            new Thread(task2, "Thread-2").start();
            boolean completed = done.await(5, TimeUnit.SECONDS);
            
            result.put("execution_log", log);
            result.put("completed_without_deadlock", completed);
            result.put("lesson", "Both threads acquire locks in same order - no deadlock");
            result.put("success", completed);
        } catch (InterruptedException e) {
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
}
