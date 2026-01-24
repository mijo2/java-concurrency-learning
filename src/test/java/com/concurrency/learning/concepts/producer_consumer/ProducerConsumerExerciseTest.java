package com.concurrency.learning.concepts.producer_consumer;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProducerConsumerExerciseTest extends BaseExerciseTest {

    @Autowired
    private ProducerConsumerExercise1 exercise1;

    @Autowired
    private ProducerConsumerExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use BlockingQueue")
    void testExercise1_BlockingQueueKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ProducerConsumerExercise1.class);
        assertTrue(sourceCode.contains("BlockingQueue") || sourceCode.contains("ArrayBlockingQueue"),
            "Exercise 1 must use BlockingQueue");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use put() and take()")
    void testExercise1_BlockingMethods() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ProducerConsumerExercise1.class);
        assertTrue(sourceCode.contains(".put(") && sourceCode.contains(".take()"),
            "Exercise 1 must use blocking put() and take()");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use ExecutorService")
    void testExercise2_ExecutorKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(ProducerConsumerExercise2.class);
        assertTrue(sourceCode.contains("ExecutorService"),
            "Exercise 2 should use ExecutorService for thread management");
    }
}
