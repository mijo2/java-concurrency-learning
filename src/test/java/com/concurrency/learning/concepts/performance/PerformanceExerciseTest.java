package com.concurrency.learning.concepts.performance;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PerformanceExerciseTest extends BaseExerciseTest {

    @Autowired
    private PerformanceExercise1 exercise1;

    @Autowired
    private PerformanceExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use LongAdder")
    void testExercise1_LongAdderKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(PerformanceExercise1.class);
        assertTrue(sourceCode.contains("LongAdder"),
            "Exercise 1 must use LongAdder for high-performance counting");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use appropriate concurrent collections")
    void testExercise2_ConcurrentCollections() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(PerformanceExercise2.class);
        assertTrue(
            sourceCode.contains("ConcurrentHashMap") || 
            sourceCode.contains("CopyOnWriteArrayList") ||
            sourceCode.contains("ConcurrentSkipListMap"),
            "Exercise 2 should use appropriate concurrent collections"
        );
    }
}
