package com.concurrency.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Java Concurrency Learning Platform
 * 
 * This application provides an interactive learning experience for Java concurrency concepts.
 * 
 * Learning Flow:
 * 1. CONCEPT EXAMPLES - Read explanatory docstrings and see working code examples
 * 2. GUIDED EXERCISES - Fill in code with docstring hints (2-3 exercises per concept)
 * 3. INTEGRATED EXERCISES - Apply multiple concepts in complex, real-world scenarios
 * 
 * Concepts Covered:
 * - Threads & Thread Lifecycle
 * - Synchronization & Monitors
 * - Volatile & JMM Visibility
 * - Locks (ReentrantLock, ReadWriteLock, StampedLock)
 * - Atomic & CAS
 * - Concurrent Collections
 * - Blocking Queues
 * - Executors & Thread Pools
 * - CompletableFuture Pipelines
 * - Fork/Join Framework
 * - Virtual Threads (Project Loom)
 * - Producer/Consumer Patterns
 * - Deadlock Avoidance
 * - Thread Confinement & Immutability
 * - Performance & Contention Considerations
 * 
 * API Endpoints: /swagger-ui.html for full API documentation
 * 
 * @author Concurrency Learning Platform
 * @version 1.0.0
 */
@SpringBootApplication
public class ConcurrencyLearningApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConcurrencyLearningApplication.class, args);
    }
}
