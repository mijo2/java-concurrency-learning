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
        
        // Virtual Threads require Java 21+
        // This demo shows what the output would look like
        result.put("note", "Virtual Threads require Java 21+. This is a simulated demo.");
        result.put("java_version_required", "21+");
        result.put("current_java_version", System.getProperty("java.version"));
        
        result.put("simulated_demo", Map.of(
            "virtual_threads_created", 10000,
            "each_thread_slept_ms", 100,
            "total_time_ms", "~150-300ms (with virtual threads)",
            "platform_threads_comparison", "~10000+ ms (without virtual threads)",
            "effective_parallelism", "Very high due to carrier thread unmounting"
        ));
        
        result.put("key_apis", Arrays.asList(
            "Thread.ofVirtual().start(() -> { ... })",
            "Thread.ofVirtual().name(\"worker\").factory()",
            "Executors.newVirtualThreadPerTaskExecutor()",
            "Thread.currentThread().isVirtual()"
        ));
        
        result.put("upgrade_instructions", 
            "To run live demos, upgrade to Java 21+ and update pom.xml java.version to 21");
        
        result.put("success", true);
        
        return result;
    }
}
