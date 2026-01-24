package com.concurrency.learning.concepts.synchronization;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CountDownLatch;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                     SYNCHRONIZATION & MONITORS                                ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  Synchronization is the mechanism that controls access to shared resources   ║
 * ║  by multiple threads. It prevents race conditions and ensures data           ║
 * ║  consistency.                                                                 ║
 * ║                                                                               ║
 * ║  MONITOR CONCEPT:                                                             ║
 * ║  Every Java object has an intrinsic lock (monitor). When a thread enters     ║
 * ║  a synchronized block/method, it acquires the monitor. Other threads must    ║
 * ║  wait until the monitor is released.                                          ║
 * ║                                                                               ║
 * ║  SYNCHRONIZATION TYPES:                                                       ║
 * ║  ┌────────────────────────┬──────────────────────────────────────────────┐  ║
 * ║  │ Synchronized Method    │ synchronized void method() { ... }           │  ║
 * ║  │ Synchronized Block     │ synchronized(lockObject) { ... }             │  ║
 * ║  │ Static Synchronized    │ static synchronized void method() { ... }    │  ║
 * ║  └────────────────────────┴──────────────────────────────────────────────┘  ║
 * ║                                                                               ║
 * ║  WAIT/NOTIFY:                                                                 ║
 * ║  - wait()   : Releases lock and waits for notification                       ║
 * ║  - notify() : Wakes up one waiting thread                                    ║
 * ║  - notifyAll(): Wakes up all waiting threads                                 ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class SynchronizationConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "Synchronization prevents race conditions when multiple threads access shared data",
            "Every Java object has an intrinsic lock (monitor)",
            "synchronized keyword can be applied to methods or blocks",
            "Only one thread can hold the monitor at a time",
            "wait() releases the lock; notify() wakes waiting threads",
            "Always call wait() and notify() inside synchronized blocks"
        );

        String codeExample = """
            // PROBLEM: Race condition without synchronization
            class UnsafeCounter {
                private int count = 0;
                public void increment() { count++; }  // NOT thread-safe!
            }
            
            // SOLUTION 1: Synchronized method
            class SafeCounter {
                private int count = 0;
                public synchronized void increment() { 
                    count++;  // Thread-safe!
                }
                public synchronized int getCount() { 
                    return count; 
                }
            }
            
            // SOLUTION 2: Synchronized block (more flexible)
            class Counter {
                private int count = 0;
                private final Object lock = new Object();
                
                public void increment() {
                    synchronized(lock) {
                        count++;
                    }
                }
            }
            
            // WAIT/NOTIFY pattern
            class SharedBuffer {
                private int data;
                private boolean hasData = false;
                
                public synchronized void produce(int value) throws InterruptedException {
                    while (hasData) {
                        wait();  // Wait until consumed
                    }
                    data = value;
                    hasData = true;
                    notify();  // Wake up consumer
                }
                
                public synchronized int consume() throws InterruptedException {
                    while (!hasData) {
                        wait();  // Wait until produced
                    }
                    hasData = false;
                    notify();  // Wake up producer
                    return data;
                }
            }
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Race condition: Multiple threads modifying shared state without synchronization",
            "Forgetting to synchronize getter methods (visibility issue)",
            "Using if instead of while with wait() (spurious wakeups)",
            "Calling wait()/notify() without holding the monitor (IllegalMonitorStateException)",
            "Over-synchronization causing performance issues"
        );

        List<String> bestPractices = Arrays.asList(
            "Keep synchronized blocks as small as possible",
            "Use private final lock objects for better encapsulation",
            "Always use while loops with wait() to handle spurious wakeups",
            "Document which locks protect which state variables",
            "Consider using java.util.concurrent utilities instead of raw synchronization"
        );

        return new ConceptResponse(
            "Synchronization & Monitors",
            "Understanding thread synchronization and the monitor pattern in Java",
            keyPoints,
            codeExample,
            "Synchronization ensures mutual exclusion and memory visibility between threads.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/synchronization/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();

        // Demo 1: Show race condition vs synchronized
        try {
            // Unsafe counter (race condition)
            UnsafeCounter unsafeCounter = new UnsafeCounter();
            CountDownLatch unsafeLatch = new CountDownLatch(2);
            
            Runnable unsafeTask = () -> {
                for (int i = 0; i < 1000; i++) {
                    unsafeCounter.increment();
                }
                unsafeLatch.countDown();
            };
            
            new Thread(unsafeTask).start();
            new Thread(unsafeTask).start();
            unsafeLatch.await();
            
            result.put("unsafe_counter_expected", 2000);
            result.put("unsafe_counter_actual", unsafeCounter.getCount());
            result.put("unsafe_counter_race_condition", unsafeCounter.getCount() != 2000);

            // Safe counter (synchronized)
            SafeCounter safeCounter = new SafeCounter();
            CountDownLatch safeLatch = new CountDownLatch(2);
            
            Runnable safeTask = () -> {
                for (int i = 0; i < 1000; i++) {
                    safeCounter.increment();
                }
                safeLatch.countDown();
            };
            
            new Thread(safeTask).start();
            new Thread(safeTask).start();
            safeLatch.await();
            
            result.put("safe_counter_expected", 2000);
            result.put("safe_counter_actual", safeCounter.getCount());
            result.put("safe_counter_correct", safeCounter.getCount() == 2000);
            
            result.put("success", true);
            result.put("lesson", "Synchronized ensures thread-safe access to shared state");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            result.put("error", e.getMessage());
            result.put("success", false);
        }

        return result;
    }

    // Helper classes for demonstration
    static class UnsafeCounter {
        private int count = 0;
        public void increment() { count++; }
        public int getCount() { return count; }
    }

    static class SafeCounter {
        private int count = 0;
        public synchronized void increment() { count++; }
        public synchronized int getCount() { return count; }
    }
}
