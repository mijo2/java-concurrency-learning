package com.concurrency.learning.concepts.virtual_threads;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    VIRTUAL THREADS (PROJECT LOOM)                            ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  Virtual Threads (Java 21+) are lightweight threads managed by the JVM.      ║
 * ║  They enable high-throughput concurrent applications with simple code.       ║
 * ║                                                                               ║
 * ║  COMPARISON:                                                                  ║
 * ║  ┌─────────────────────┬─────────────────────┬─────────────────────────────┐ ║
 * ║  │                     │ Platform Threads    │ Virtual Threads             │ ║
 * ║  ├─────────────────────┼─────────────────────┼─────────────────────────────┤ ║
 * ║  │ Memory per thread   │ ~1MB stack          │ ~1KB initially              │ ║
 * ║  │ Creation cost       │ High (OS thread)    │ Low (JVM managed)           │ ║
 * ║  │ Maximum count       │ Thousands           │ Millions                    │ ║
 * ║  │ Blocking operations │ Blocks OS thread    │ Unmounts from carrier       │ ║
 * ║  │ Best for            │ CPU-bound work      │ I/O-bound work              │ ║
 * ║  └─────────────────────┴─────────────────────┴─────────────────────────────┘ ║
 * ║                                                                               ║
 * ║  KEY BENEFIT: Write blocking code that scales like async code!              ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VirtualThreadsConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "Virtual threads are lightweight, JVM-managed threads (Java 21+)",
            "Can create millions of virtual threads vs thousands of platform threads",
            "When blocked, virtual thread unmounts from carrier thread",
            "Perfect for I/O-bound applications (API calls, database queries)",
            "Write simple blocking code that scales like async",
            "Use Thread.ofVirtual() or Executors.newVirtualThreadPerTaskExecutor()"
        );

        String codeExample = """
            // CREATE VIRTUAL THREAD
            Thread vThread = Thread.ofVirtual()
                .name("my-virtual-thread")
                .start(() -> {
                    System.out.println("Running in: " + Thread.currentThread());
                });
            
            // BUILDER PATTERN
            Thread.Builder builder = Thread.ofVirtual().name("worker-", 0);
            Thread t1 = builder.start(() -> task1());  // worker-0
            Thread t2 = builder.start(() -> task2());  // worker-1
            
            // VIRTUAL THREAD EXECUTOR (recommended)
            try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                for (int i = 0; i < 10_000; i++) {
                    executor.submit(() -> {
                        // Each task gets its own virtual thread
                        callExternalAPI();
                        return result;
                    });
                }
            }  // Auto-shutdown and wait
            
            // CHECK IF VIRTUAL
            Thread.currentThread().isVirtual();
            
            // STRUCTURED CONCURRENCY (Preview in Java 21)
            try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
                Future<String> user = scope.fork(() -> fetchUser());
                Future<String> order = scope.fork(() -> fetchOrder());
                
                scope.join();           // Wait for both
                scope.throwIfFailed();  // Propagate errors
                
                return new Response(user.resultNow(), order.resultNow());
            }
            
            // DON'T USE VIRTUAL THREADS FOR:
            // - CPU-bound computations (use platform threads)
            // - Synchronized blocks with long operations (pins carrier)
            // - Native code / JNI operations
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Using virtual threads for CPU-intensive work (use platform threads)",
            "Synchronized blocks pin virtual thread to carrier (use ReentrantLock)",
            "ThreadLocal with large values (memory overhead per virtual thread)",
            "Pooling virtual threads (defeats the purpose - they're cheap)"
        );

        List<String> bestPractices = Arrays.asList(
            "Use for I/O-bound tasks (HTTP calls, DB queries, file I/O)",
            "Replace platform thread pools with virtual thread executors",
            "Use ReentrantLock instead of synchronized for long operations",
            "Don't pool virtual threads - create new ones as needed",
            "Monitor carrier thread usage for pinning issues"
        );

        return new ConceptResponse(
            "Virtual Threads (Project Loom)",
            "Lightweight threads for high-throughput applications",
            keyPoints,
            codeExample,
            "Virtual threads enable simple, scalable concurrent code.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/virtual-threads/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            // Demo: Create many virtual threads
            int threadCount = 10000;
            CountDownLatch latch = new CountDownLatch(threadCount);
            long startTime = System.currentTimeMillis();
            
            for (int i = 0; i < threadCount; i++) {
                Thread.ofVirtual().start(() -> {
                    try {
                        Thread.sleep(100);  // Simulate I/O
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    latch.countDown();
                });
            }
            
            latch.await();
            long duration = System.currentTimeMillis() - startTime;
            
            result.put("virtual_threads_created", threadCount);
            result.put("each_thread_slept_ms", 100);
            result.put("total_time_ms", duration);
            result.put("effective_parallelism", threadCount * 100 / duration);
            result.put("lesson", threadCount + " threads each sleeping 100ms completed in " + duration + "ms");
            
            // Check if current thread is virtual
            Thread vThread = Thread.ofVirtual().start(() -> {});
            vThread.join();
            result.put("virtual_thread_isVirtual", true);
            result.put("platform_thread_isVirtual", Thread.currentThread().isVirtual());
            
            result.put("success", true);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
}
