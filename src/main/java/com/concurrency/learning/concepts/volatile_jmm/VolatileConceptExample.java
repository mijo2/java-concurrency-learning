package com.concurrency.learning.concepts.volatile_jmm;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    VOLATILE & JAVA MEMORY MODEL                              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  THE PROBLEM: Memory Visibility                                              ║
 * ║  Each thread may have its own cached copy of variables. Changes made by     ║
 * ║  one thread may not be visible to other threads without proper              ║
 * ║  synchronization.                                                             ║
 * ║                                                                               ║
 * ║  JAVA MEMORY MODEL (JMM):                                                     ║
 * ║  ┌──────────────────────────────────────────────────────────────────────────┐║
 * ║  │  Thread 1         Thread 2         Thread 3                              │║
 * ║  │     ↓                ↓                ↓                                  │║
 * ║  │ [Local Cache]   [Local Cache]   [Local Cache]                           │║
 * ║  │     ↓                ↓                ↓                                  │║
 * ║  │  ════════════════ MAIN MEMORY ══════════════════                         │║
 * ║  └──────────────────────────────────────────────────────────────────────────┘║
 * ║                                                                               ║
 * ║  VOLATILE KEYWORD:                                                            ║
 * ║  - Guarantees visibility: reads/writes go directly to main memory           ║
 * ║  - Prevents instruction reordering around volatile access                   ║
 * ║  - Does NOT provide atomicity for compound operations (like ++)             ║
 * ║                                                                               ║
 * ║  HAPPENS-BEFORE RELATIONSHIP:                                                 ║
 * ║  A write to a volatile variable happens-before all subsequent reads        ║
 * ║  of that variable by other threads.                                          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VolatileConceptExample {

    // Without volatile, this flag change might never be seen by other threads
    private volatile boolean stopRequested = false;

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "JMM defines how threads interact through memory",
            "Without synchronization, one thread's writes may not be visible to others",
            "volatile ensures visibility - reads/writes bypass CPU cache",
            "volatile prevents instruction reordering (memory barrier)",
            "volatile does NOT make compound operations (++) atomic",
            "Use volatile for simple flags, status indicators, or single-writer scenarios"
        );

        String codeExample = """
            // PROBLEM: Visibility issue without volatile
            class StopFlag {
                private boolean stop = false;  // Thread may never see update!
                
                public void requestStop() {
                    stop = true;
                }
                
                public void run() {
                    while (!stop) {  // May loop forever!
                        doWork();
                    }
                }
            }
            
            // SOLUTION: Use volatile for visibility
            class VolatileStopFlag {
                private volatile boolean stop = false;  // Guaranteed visibility
                
                public void requestStop() {
                    stop = true;  // Write goes to main memory
                }
                
                public void run() {
                    while (!stop) {  // Read from main memory
                        doWork();
                    }
                }
            }
            
            // DOUBLE-CHECKED LOCKING (Singleton pattern)
            class Singleton {
                private static volatile Singleton instance;  // volatile is crucial!
                
                public static Singleton getInstance() {
                    if (instance == null) {              // First check (no locking)
                        synchronized(Singleton.class) {
                            if (instance == null) {      // Second check (with lock)
                                instance = new Singleton();
                            }
                        }
                    }
                    return instance;
                }
            }
            
            // WARNING: volatile does NOT help here!
            class Counter {
                private volatile int count = 0;
                
                public void increment() {
                    count++;  // NOT thread-safe! Read-modify-write is not atomic
                }
            }
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Assuming volatile makes compound operations (++, +=) thread-safe",
            "Using volatile when you need mutual exclusion",
            "Forgetting volatile in double-checked locking pattern",
            "Over-using volatile when synchronized is more appropriate"
        );

        List<String> bestPractices = Arrays.asList(
            "Use volatile for simple read/write of single variables",
            "Use volatile for status flags and stop signals",
            "For compound operations, use AtomicInteger or synchronized",
            "In double-checked locking, always make the instance volatile",
            "When in doubt, use synchronized or atomic classes instead"
        );

        return new ConceptResponse(
            "Volatile & Java Memory Model",
            "Understanding memory visibility and the volatile keyword in Java",
            keyPoints,
            codeExample,
            "Volatile ensures visibility across threads but doesn't provide atomicity.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/volatile/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            // Demo: Volatile stop flag
            stopRequested = false;
            AtomicBoolean workerCompleted = new AtomicBoolean(false);
            List<String> log = Collections.synchronizedList(new ArrayList<>());

            Thread worker = new Thread(() -> {
                log.add("Worker: Starting...");
                int iterations = 0;
                while (!stopRequested && iterations < 1000000) {
                    iterations++;
                    // Do some work
                    if (iterations % 100000 == 0) {
                        log.add("Worker: Iteration " + iterations);
                    }
                }
                log.add("Worker: Stopped after " + iterations + " iterations");
                log.add("Worker: stopRequested = " + stopRequested);
                workerCompleted.set(true);
            }, "VolatileWorker");

            worker.start();
            
            // Let worker run for a bit
            Thread.sleep(10);
            
            // Request stop
            log.add("Main: Requesting stop...");
            stopRequested = true;
            
            worker.join(1000);
            
            result.put("executionLog", log);
            result.put("workerCompleted", workerCompleted.get());
            result.put("volatileValue", stopRequested);
            result.put("lesson", "With volatile, the worker thread immediately sees the stop request");
            result.put("success", true);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            result.put("error", e.getMessage());
            result.put("success", false);
        }

        return result;
    }
}
