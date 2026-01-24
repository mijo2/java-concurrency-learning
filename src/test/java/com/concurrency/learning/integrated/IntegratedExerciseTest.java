package com.concurrency.learning.integrated;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class IntegratedExerciseTest extends BaseExerciseTest {

    @Autowired
    private IntegratedExercise1 exercise1;

    @Autowired
    private IntegratedExercise2 exercise2;

    @Autowired
    private IntegratedExercise3 exercise3;

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 1: Web Crawler (Executors + BlockingQueue + ConcurrentCollections)
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use ExecutorService")
    void testExercise1_ExecutorServiceKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(IntegratedExercise1.class);
        assertTrue(sourceCode.contains("ExecutorService"),
            "Exercise 1 must use ExecutorService for thread pool");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use BlockingQueue")
    void testExercise1_BlockingQueueKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(IntegratedExercise1.class);
        assertTrue(sourceCode.contains("BlockingQueue"),
            "Exercise 1 must use BlockingQueue for URL queue");
    }

    @Test
    @Order(3)
    @DisplayName("Exercise 1: Should use ConcurrentHashMap")
    void testExercise1_ConcurrentMapKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(IntegratedExercise1.class);
        assertTrue(sourceCode.contains("ConcurrentHashMap") || sourceCode.contains("newKeySet()"),
            "Exercise 1 must use concurrent collections for visited URLs");
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 2: Stock Trading (Locks + Atomics + Producer-Consumer)
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use ReadWriteLock")
    void testExercise2_ReadWriteLockKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(IntegratedExercise2.class);
        assertTrue(sourceCode.contains("ReadWriteLock"),
            "Exercise 2 must use ReadWriteLock for price access");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should use atomic operations")
    void testExercise2_AtomicKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(IntegratedExercise2.class);
        assertTrue(sourceCode.contains("AtomicLong") || sourceCode.contains("LongAdder"),
            "Exercise 2 must use atomic operations for counters");
    }

    @Test
    @Order(12)
    @DisplayName("Exercise 2: Should use BlockingQueue")
    void testExercise2_BlockingQueueKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(IntegratedExercise2.class);
        assertTrue(sourceCode.contains("BlockingQueue"),
            "Exercise 2 must use BlockingQueue for order queue");
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 3: Async Pipeline (CompletableFuture + Fork/Join + Virtual Threads)
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(20)
    @DisplayName("Exercise 3: Should use CompletableFuture")
    void testExercise3_CompletableFutureKeyword() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(IntegratedExercise3.class);
        assertTrue(sourceCode.contains("CompletableFuture"),
            "Exercise 3 must use CompletableFuture for async operations");
    }

    @Test
    @Order(21)
    @DisplayName("Exercise 3: Should use Virtual Threads")
    void testExercise3_VirtualThreadsKeyword() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(IntegratedExercise3.class);
        assertTrue(sourceCode.contains("newVirtualThreadPerTaskExecutor") || 
                   sourceCode.contains("Thread.ofVirtual()"),
            "Exercise 3 must use Virtual Threads for I/O");
    }
}
