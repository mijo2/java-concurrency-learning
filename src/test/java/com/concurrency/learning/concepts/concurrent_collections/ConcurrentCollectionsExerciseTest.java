package com.concurrency.learning.concepts.concurrent_collections;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ConcurrentCollectionsExerciseTest extends BaseExerciseTest {

    @Autowired
    private ConcurrentCollectionsExercise1 exercise1;

    @Autowired
    private ConcurrentCollectionsExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use ConcurrentHashMap")
    void testExercise1_ConcurrentHashMapKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ConcurrentCollectionsExercise1.class);
        assertTrue(sourceCode.contains("ConcurrentHashMap"),
            "Exercise 1 must use ConcurrentHashMap");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use merge() for atomic counting")
    void testExercise1_MergeMethod() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ConcurrentCollectionsExercise1.class);
        assertTrue(sourceCode.contains(".merge(") || sourceCode.contains(".compute("),
            "Exercise 1 should use merge() or compute() for atomic operations");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use CopyOnWriteArrayList")
    void testExercise2_CopyOnWriteKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(ConcurrentCollectionsExercise2.class);
        assertTrue(sourceCode.contains("CopyOnWriteArrayList"),
            "Exercise 2 must use CopyOnWriteArrayList");
    }
}
