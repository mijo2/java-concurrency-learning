package com.concurrency.learning.concepts.threads;

import com.concurrency.learning.BaseExerciseTest;
import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Thread exercises.
 * 
 * Tests verify:
 * 1. Correct usage of Thread API (keyword verification)
 * 2. Functional correctness of the implementation
 * 3. Thread safety where applicable
 */
@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ThreadExerciseTest extends BaseExerciseTest {

    @Autowired
    private ThreadExercise1 exercise1;

    @Autowired
    private ThreadExercise2 exercise2;

    @Autowired
    private ThreadExercise3 exercise3;

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 1 TESTS: Create Thread by Extending Thread Class
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should skip if not implemented")
    void testExercise1_SkipIfNotImplemented() {
        skipIfNotImplemented(() -> exercise1.execute());
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use 'extends Thread' keyword")
    void testExercise1_KeywordVerification() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ThreadExercise1.class);
        assertTrue(sourceCode.contains("extends Thread"),
            "Exercise 1 must use 'extends Thread' to create a thread by extending Thread class");
    }

    @Test
    @Order(3)
    @DisplayName("Exercise 1: Should override run() method")
    void testExercise1_RunMethodOverride() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ThreadExercise1.class);
        assertTrue(sourceCode.contains("@Override") && sourceCode.contains("void run()"),
            "Exercise 1 must override the run() method");
    }

    @Test
    @Order(4)
    @DisplayName("Exercise 1: Should use start() method (not run())")
    void testExercise1_StartMethod() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ThreadExercise1.class);
        assertTrue(sourceCode.contains(".start()"),
            "Exercise 1 must call start() method to begin thread execution");
    }

    @Test
    @Order(5)
    @DisplayName("Exercise 1: Should use join() for synchronization")
    void testExercise1_JoinMethod() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ThreadExercise1.class);
        assertTrue(sourceCode.contains(".join()"),
            "Exercise 1 must call join() to wait for thread completion");
    }

    @Test
    @Order(6)
    @DisplayName("Exercise 1: Should print numbers 1 to 5 correctly")
    void testExercise1_FunctionalCorrectness() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        ExerciseResponse response = exercise1.execute();
        
        assertTrue(response.success(), 
            "Exercise 1 should complete successfully. Feedback: " + response.feedback());
        
        List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5);
        assertEquals(expected, exercise1.getPrintedNumbers(),
            "Thread should print numbers 1 to 5 in order");
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 2 TESTS: Create Thread using Runnable Interface
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should skip if not implemented")
    void testExercise2_SkipIfNotImplemented() {
        skipIfNotImplemented(() -> exercise2.execute());
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should use 'implements Runnable' keyword")
    void testExercise2_KeywordVerification() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(ThreadExercise2.class);
        assertTrue(sourceCode.contains("implements Runnable"),
            "Exercise 2 must use 'implements Runnable' to create a thread via Runnable interface");
    }

    @Test
    @Order(12)
    @DisplayName("Exercise 2: Should create Thread with Runnable")
    void testExercise2_ThreadWithRunnable() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(ThreadExercise2.class);
        assertTrue(sourceCode.contains("new Thread(") && sourceCode.contains("Runnable"),
            "Exercise 2 must pass Runnable to Thread constructor");
    }

    @Test
    @Order(13)
    @DisplayName("Exercise 2: Should calculate sum of 1 to N correctly")
    void testExercise2_FunctionalCorrectness() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        ExerciseResponse response = exercise2.execute();
        
        assertTrue(response.success(),
            "Exercise 2 should complete successfully. Feedback: " + response.feedback());
        
        int targetNumber = exercise2.getTargetNumber();
        int expectedSum = targetNumber * (targetNumber + 1) / 2;
        assertEquals(expectedSum, exercise2.getCalculatedSum(),
            "Sum of 1 to " + targetNumber + " should be " + expectedSum);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXERCISE 3 TESTS: Thread Lifecycle States
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    @Order(20)
    @DisplayName("Exercise 3: Should skip if not implemented")
    void testExercise3_SkipIfNotImplemented() {
        skipIfNotImplemented(() -> exercise3.execute());
    }

    @Test
    @Order(21)
    @DisplayName("Exercise 3: Should use Thread.State or getState()")
    void testExercise3_KeywordVerification() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(ThreadExercise3.class);
        assertTrue(sourceCode.contains("getState()") || sourceCode.contains("Thread.State"),
            "Exercise 3 must use getState() or Thread.State to observe thread states");
    }

    @Test
    @Order(22)
    @DisplayName("Exercise 3: Should observe NEW state")
    void testExercise3_NewState() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        exercise3.execute();
        List<Thread.State> states = exercise3.getStatesObserved();
        
        assertTrue(states.contains(Thread.State.NEW),
            "Exercise 3 should observe NEW state before thread starts");
    }

    @Test
    @Order(23)
    @DisplayName("Exercise 3: Should observe TERMINATED state")
    void testExercise3_TerminatedState() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        exercise3.execute();
        List<Thread.State> states = exercise3.getStatesObserved();
        
        assertTrue(states.contains(Thread.State.TERMINATED),
            "Exercise 3 should observe TERMINATED state after thread completes");
    }

    @Test
    @Order(24)
    @DisplayName("Exercise 3: Should observe at least 3 different states")
    void testExercise3_MultipleStates() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        ExerciseResponse response = exercise3.execute();
        List<Thread.State> states = exercise3.getStatesObserved();
        
        assertTrue(states.size() >= 3,
            "Exercise 3 should observe at least 3 states. Found: " + states);
        
        assertTrue(response.success(),
            "Exercise 3 should complete successfully. Feedback: " + response.feedback());
    }
}
