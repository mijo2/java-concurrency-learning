package com.concurrency.learning.concepts.blocking_queues;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BlockingQueuesExerciseTest extends BaseExerciseTest {

    @Autowired
    private BlockingQueuesExercise1 exercise1;

    @Autowired
    private BlockingQueuesExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use ArrayBlockingQueue")
    void testExercise1_ArrayBlockingQueueKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(BlockingQueuesExercise1.class);
        assertTrue(sourceCode.contains("ArrayBlockingQueue"),
            "Exercise 1 must use ArrayBlockingQueue");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use put() and take()")
    void testExercise1_BlockingMethods() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(BlockingQueuesExercise1.class);
        assertTrue(sourceCode.contains(".put(") && sourceCode.contains(".take()"),
            "Exercise 1 must use blocking put() and take() methods");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use PriorityBlockingQueue")
    void testExercise2_PriorityBlockingQueueKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(BlockingQueuesExercise2.class);
        assertTrue(sourceCode.contains("PriorityBlockingQueue"),
            "Exercise 2 must use PriorityBlockingQueue");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Job should implement Comparable")
    void testExercise2_ComparableImplementation() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(BlockingQueuesExercise2.class);
        assertTrue(sourceCode.contains("implements Comparable") || sourceCode.contains("compareTo"),
            "Exercise 2 Job class must implement Comparable");
    }
}
