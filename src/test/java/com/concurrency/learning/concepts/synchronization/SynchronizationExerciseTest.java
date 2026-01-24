package com.concurrency.learning.concepts.synchronization;

import com.concurrency.learning.BaseExerciseTest;
import com.concurrency.learning.model.ExerciseResponse;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Synchronization exercises.
 */
@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SynchronizationExerciseTest extends BaseExerciseTest {

    @Autowired
    private SynchronizationExercise1 exercise1;

    @Autowired
    private SynchronizationExercise2 exercise2;

    @Autowired
    private SynchronizationExercise3 exercise3;

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 1 TESTS: Synchronized Methods
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use 'synchronized' keyword")
    void testExercise1_KeywordVerification() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(SynchronizationExercise1.class);
        assertTrue(sourceCode.contains("synchronized"),
            "Exercise 1 must use 'synchronized' keyword for thread-safe counter");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Counter should be thread-safe")
    void testExercise1_ThreadSafety() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        ExerciseResponse response = exercise1.execute();
        assertTrue(response.success(),
            "Exercise 1: Counter should maintain correct count with multiple threads. " +
            "Feedback: " + response.feedback());
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 2 TESTS: Synchronized Blocks
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use synchronized block")
    void testExercise2_KeywordVerification() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(SynchronizationExercise2.class);
        assertTrue(sourceCode.contains("synchronized(") || sourceCode.contains("synchronized ("),
            "Exercise 2 must use synchronized blocks with a lock object");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should have private lock object")
    void testExercise2_PrivateLock() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(SynchronizationExercise2.class);
        assertTrue(sourceCode.contains("private final Object lock") || 
                   sourceCode.contains("private final Object lock"),
            "Exercise 2 should use a private final lock object");
    }

    @Test
    @Order(12)
    @DisplayName("Exercise 2: BankAccount should be thread-safe")
    void testExercise2_ThreadSafety() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        ExerciseResponse response = exercise2.execute();
        assertTrue(response.success(),
            "Exercise 2: BankAccount should handle concurrent transactions correctly. " +
            "Feedback: " + response.feedback());
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 3 TESTS: Wait/Notify
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(20)
    @DisplayName("Exercise 3: Should use wait() method")
    void testExercise3_WaitKeyword() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(SynchronizationExercise3.class);
        assertTrue(sourceCode.contains("wait()"),
            "Exercise 3 must use wait() for thread coordination");
    }

    @Test
    @Order(21)
    @DisplayName("Exercise 3: Should use notify() or notifyAll()")
    void testExercise3_NotifyKeyword() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(SynchronizationExercise3.class);
        assertTrue(sourceCode.contains("notify()") || sourceCode.contains("notifyAll()"),
            "Exercise 3 must use notify() or notifyAll() to wake waiting threads");
    }

    @Test
    @Order(22)
    @DisplayName("Exercise 3: Should use while loop with wait()")
    void testExercise3_WhileLoop() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(SynchronizationExercise3.class);
        // Check for while loop pattern near wait()
        assertTrue(sourceCode.contains("while") && sourceCode.contains("wait()"),
            "Exercise 3 should use 'while' loop with wait() to handle spurious wakeups");
    }

    @Test
    @Order(23)
    @DisplayName("Exercise 3: MessageQueue should work correctly")
    void testExercise3_FunctionalCorrectness() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        ExerciseResponse response = exercise3.execute();
        assertTrue(response.success(),
            "Exercise 3: MessageQueue should coordinate producer and consumer. " +
            "Feedback: " + response.feedback());
    }
}
