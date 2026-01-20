package com.concurrency.learning.concepts.thread_confinement;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ThreadConfinementExerciseTest extends BaseExerciseTest {

    @Autowired
    private ThreadConfinementExercise1 exercise1;

    @Autowired
    private ThreadConfinementExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use ThreadLocal")
    void testExercise1_ThreadLocalKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ThreadConfinementExercise1.class);
        assertTrue(sourceCode.contains("ThreadLocal"),
            "Exercise 1 must use ThreadLocal");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use withInitial or set")
    void testExercise1_ThreadLocalMethods() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ThreadConfinementExercise1.class);
        assertTrue(sourceCode.contains("withInitial") || sourceCode.contains(".set("),
            "Exercise 1 should use ThreadLocal.withInitial() or set()");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use final fields")
    void testExercise2_FinalFields() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(ThreadConfinementExercise2.class);
        // Count final keywords in the ImmutableMessage class
        assertTrue(sourceCode.contains("private final"),
            "Exercise 2 should make fields final for immutability");
    }
}
