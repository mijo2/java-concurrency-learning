package com.concurrency.learning.concepts.threads;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                     THREADS & THREAD LIFECYCLE                                ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  A Thread is the smallest unit of execution within a process. Java provides  ║
 * ║  built-in support for multithreading, allowing multiple threads to run       ║
 * ║  concurrently within a single program.                                        ║
 * ║                                                                               ║
 * ║  THREAD LIFECYCLE STATES:                                                     ║
 * ║  ┌─────────────────────────────────────────────────────────────────────────┐ ║
 * ║  │                                                                          │ ║
 * ║  │   NEW ──start()──> RUNNABLE ──scheduler──> RUNNING                      │ ║
 * ║  │                        │                       │                         │ ║
 * ║  │                        │                       ├──sleep()/wait()──> WAITING/TIMED_WAITING ║
 * ║  │                        │                       │                              │            ║
 * ║  │                        │                       ├──blocked on monitor──> BLOCKED         │ ║
 * ║  │                        │                       │                              │            ║
 * ║  │                        │                       └──run() completes──> TERMINATED          │ ║
 * ║  │                        │                                                     │            ║
 * ║  │                        └────────────────────────────────────────────────────┘            │ ║
 * ║  └─────────────────────────────────────────────────────────────────────────┘ ║
 * ║                                                                               ║
 * ║  TWO WAYS TO CREATE THREADS:                                                  ║
 * ║  1. Extend Thread class:     class MyThread extends Thread { ... }           ║
 * ║  2. Implement Runnable:      class MyRunnable implements Runnable { ... }    ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadConceptExample {

    /**
     * Demonstrates thread creation and lifecycle.
     * This is a fully working example that shows:
     * - Creating threads by extending Thread class
     * - Creating threads by implementing Runnable
     * - Observing thread states
     */
    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "A Thread is the smallest unit of execution in a Java program",
            "Thread lifecycle states: NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED",
            "Create threads by extending Thread class or implementing Runnable interface",
            "Use start() to begin execution (not run() directly)",
            "Each thread has its own stack but shares heap memory with other threads",
            "Thread.sleep() pauses execution; join() waits for thread completion"
        );

        String codeExample = """
            // Method 1: Extending Thread class
            class MyThread extends Thread {
                @Override
                public void run() {
                    System.out.println("Thread running: " + getName());
                }
            }
            
            // Method 2: Implementing Runnable interface (PREFERRED)
            class MyRunnable implements Runnable {
                @Override
                public void run() {
                    System.out.println("Runnable running: " + Thread.currentThread().getName());
                }
            }
            
            // Usage:
            MyThread t1 = new MyThread();
            t1.start();  // Start the thread
            
            Thread t2 = new Thread(new MyRunnable());
            t2.start();
            
            // Wait for threads to complete
            t1.join();
            t2.join();
            
            // Lambda version (Java 8+)
            Thread t3 = new Thread(() -> System.out.println("Lambda thread!"));
            t3.start();
            """;

        // Execute live demonstration
        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Calling run() instead of start() - runs in current thread, not new thread",
            "Not handling InterruptedException properly",
            "Assuming thread execution order - it's non-deterministic",
            "Creating too many threads - consider thread pools instead",
            "Not joining threads before program exit"
        );

        List<String> bestPractices = Arrays.asList(
            "Prefer implementing Runnable over extending Thread (composition over inheritance)",
            "Use meaningful thread names for debugging: new Thread(runnable, 'worker-1')",
            "Handle InterruptedException by restoring interrupt status or terminating",
            "Use thread pools for better resource management",
            "Consider using higher-level concurrency utilities (ExecutorService)"
        );

        return new ConceptResponse(
            "Threads & Thread Lifecycle",
            "Understanding how to create threads and manage their lifecycle in Java",
            keyPoints,
            codeExample,
            "Threads allow concurrent execution of code. The JVM manages thread scheduling.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/threads/exercise1"
        );
    }

    /**
     * Executes a live demonstration of thread creation and lifecycle.
     */
    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        List<String> threadLog = Collections.synchronizedList(new ArrayList<>());

        try {
            // Create a thread using Thread extension
            Thread extendedThread = new Thread("ExtendedThread") {
                @Override
                public void run() {
                    threadLog.add("ExtendedThread: Started - State: " + getState());
                    try {
                        Thread.sleep(100);
                        threadLog.add("ExtendedThread: After sleep - State: " + getState());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    threadLog.add("ExtendedThread: Finishing");
                }
            };

            // Create a thread using Runnable
            Runnable task = () -> {
                threadLog.add("RunnableThread: Started - State: " + Thread.currentThread().getState());
                for (int i = 0; i < 3; i++) {
                    threadLog.add("RunnableThread: Count = " + i);
                }
                threadLog.add("RunnableThread: Finishing");
            };
            Thread runnableThread = new Thread(task, "RunnableThread");

            // Observe states
            result.put("extendedThread_initial_state", extendedThread.getState().toString());
            result.put("runnableThread_initial_state", runnableThread.getState().toString());

            // Start threads
            extendedThread.start();
            runnableThread.start();

            result.put("extendedThread_after_start", extendedThread.getState().toString());
            result.put("runnableThread_after_start", runnableThread.getState().toString());

            // Wait for completion
            extendedThread.join();
            runnableThread.join();

            result.put("extendedThread_final_state", extendedThread.getState().toString());
            result.put("runnableThread_final_state", runnableThread.getState().toString());
            result.put("execution_log", threadLog);
            result.put("success", true);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            result.put("error", "Interrupted: " + e.getMessage());
            result.put("success", false);
        }

        return result;
    }
}
