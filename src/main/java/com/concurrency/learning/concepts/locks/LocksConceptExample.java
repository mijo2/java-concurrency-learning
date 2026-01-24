package com.concurrency.learning.concepts.locks;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.locks.*;
import java.util.concurrent.TimeUnit;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    LOCKS: ReentrantLock, ReadWriteLock, StampedLock          ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  EXPLICIT LOCKS provide more flexibility than synchronized:                  ║
 * ║  - Interruptible lock acquisition                                            ║
 * ║  - Timed lock attempts (tryLock with timeout)                               ║
 * ║  - Non-block-structured locking                                              ║
 * ║  - Multiple Condition objects                                                 ║
 * ║  - Fair vs non-fair lock acquisition                                         ║
 * ║                                                                               ║
 * ║  LOCK TYPES:                                                                  ║
 * ║  ┌────────────────────┬─────────────────────────────────────────────────────┐║
 * ║  │ ReentrantLock      │ Basic explicit lock, same semantics as synchronized│║
 * ║  │ ReadWriteLock      │ Separate read/write locks, multiple readers allowed│║
 * ║  │ StampedLock        │ Optimistic read mode, best performance for reads   │║
 * ║  └────────────────────┴─────────────────────────────────────────────────────┘║
 * ║                                                                               ║
 * ║  CRITICAL: Always use try-finally to ensure unlock!                          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class LocksConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "ReentrantLock provides same mutual exclusion as synchronized with more features",
            "ReadWriteLock allows multiple concurrent readers OR one exclusive writer",
            "StampedLock offers optimistic reading for best read-heavy performance",
            "Always unlock in finally block to prevent deadlocks",
            "tryLock() allows non-blocking lock attempts with optional timeout",
            "Locks can be fair (FIFO) or non-fair (better throughput)"
        );

        String codeExample = """
            // REENTRANT LOCK - Basic usage
            ReentrantLock lock = new ReentrantLock();
            lock.lock();
            try {
                // Critical section
            } finally {
                lock.unlock();  // ALWAYS in finally!
            }
            
            // REENTRANT LOCK - Try with timeout
            if (lock.tryLock(1, TimeUnit.SECONDS)) {
                try {
                    // Got the lock
                } finally {
                    lock.unlock();
                }
            } else {
                // Couldn't get lock in time
            }
            
            // READ-WRITE LOCK - Multiple readers OR one writer
            ReadWriteLock rwLock = new ReentrantReadWriteLock();
            
            // Read operation (many threads can read simultaneously)
            rwLock.readLock().lock();
            try {
                return data;  // Read shared data
            } finally {
                rwLock.readLock().unlock();
            }
            
            // Write operation (exclusive access)
            rwLock.writeLock().lock();
            try {
                data = newValue;  // Modify shared data
            } finally {
                rwLock.writeLock().unlock();
            }
            
            // STAMPED LOCK - Optimistic reading (Java 8+)
            StampedLock sl = new StampedLock();
            
            // Optimistic read (no blocking!)
            long stamp = sl.tryOptimisticRead();
            int currentX = x;
            int currentY = y;
            if (!sl.validate(stamp)) {
                // Data might have changed, get read lock
                stamp = sl.readLock();
                try {
                    currentX = x;
                    currentY = y;
                } finally {
                    sl.unlockRead(stamp);
                }
            }
            
            // Write with StampedLock
            long stamp = sl.writeLock();
            try {
                x = newX;
                y = newY;
            } finally {
                sl.unlockWrite(stamp);
            }
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Forgetting to unlock in finally block - causes deadlock",
            "Acquiring read lock then trying to upgrade to write lock - deadlock!",
            "Not checking tryLock() return value",
            "Using StampedLock when you need reentrant locking",
            "Holding locks longer than necessary"
        );

        List<String> bestPractices = Arrays.asList(
            "Always unlock in finally block",
            "Prefer ReadWriteLock for read-heavy workloads",
            "Use StampedLock's optimistic read for best read performance",
            "Consider fairness only when thread starvation is an issue",
            "Keep lock scope as small as possible"
        );

        return new ConceptResponse(
            "Locks (ReentrantLock, ReadWriteLock, StampedLock)",
            "Understanding explicit locks and their advanced features",
            keyPoints,
            codeExample,
            "Explicit locks provide more control than synchronized blocks.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/locks/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            // Demo ReentrantLock
            ReentrantLock lock = new ReentrantLock();
            result.put("reentrantLock_holdCount_before", lock.getHoldCount());
            
            lock.lock();
            try {
                result.put("reentrantLock_holdCount_after_lock", lock.getHoldCount());
                result.put("reentrantLock_isLocked", lock.isLocked());
                result.put("reentrantLock_isHeldByCurrentThread", lock.isHeldByCurrentThread());
            } finally {
                lock.unlock();
            }
            
            // Demo ReadWriteLock
            ReadWriteLock rwLock = new ReentrantReadWriteLock();
            List<String> readLog = Collections.synchronizedList(new ArrayList<>());
            
            // Multiple readers can acquire read lock simultaneously
            Thread reader1 = new Thread(() -> {
                rwLock.readLock().lock();
                try {
                    readLog.add("Reader1 acquired read lock");
                    Thread.sleep(50);
                    readLog.add("Reader1 releasing read lock");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    rwLock.readLock().unlock();
                }
            });
            
            Thread reader2 = new Thread(() -> {
                rwLock.readLock().lock();
                try {
                    readLog.add("Reader2 acquired read lock");
                    Thread.sleep(50);
                    readLog.add("Reader2 releasing read lock");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    rwLock.readLock().unlock();
                }
            });
            
            reader1.start();
            reader2.start();
            reader1.join();
            reader2.join();
            
            result.put("readWriteLock_log", readLog);
            result.put("readWriteLock_concurrent_readers", "Both readers held lock simultaneously");
            
            // Demo StampedLock optimistic read
            StampedLock stampedLock = new StampedLock();
            long stamp = stampedLock.tryOptimisticRead();
            result.put("stampedLock_optimistic_stamp", stamp);
            result.put("stampedLock_validate_before_write", stampedLock.validate(stamp));
            
            // Simulate a write
            long writeStamp = stampedLock.writeLock();
            stampedLock.unlockWrite(writeStamp);
            
            result.put("stampedLock_validate_after_write", stampedLock.validate(stamp));
            result.put("stampedLock_lesson", "Optimistic read invalidated after write - must retry");
            
            result.put("success", true);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
}
