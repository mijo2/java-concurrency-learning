package com.concurrency.learning.concepts.volatile_jmm;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VolatileExerciseTest extends BaseExerciseTest {

    @Autowired
    private VolatileExercise1 exercise1;

    @Autowired
    private VolatileExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use 'volatile' keyword")
    void testExercise1_KeywordVerification() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(VolatileExercise1.class);
        assertTrue(sourceCode.contains("volatile"),
            "Exercise 1 must use 'volatile' keyword for visibility guarantee");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Graceful shutdown should work")
    void testExercise1_FunctionalCorrectness() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        var response = exercise1.execute();
        assertTrue(response.success(),
            "Exercise 1: Worker should stop gracefully. Feedback: " + response.feedback());
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use volatile for singleton")
    void testExercise2_VolatileKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(VolatileExercise2.class);
        assertTrue(sourceCode.contains("volatile") && sourceCode.contains("static"),
            "Exercise 2 must use 'volatile static' for singleton instance");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should use double-checked locking")
    void testExercise2_DoubleCheckedLocking() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(VolatileExercise2.class);
        assertTrue(sourceCode.contains("synchronized") && sourceCode.contains("if (instance == null)"),
            "Exercise 2 must implement double-checked locking pattern");
    }

    @Test
    @Order(12)
    @DisplayName("Exercise 2: Singleton should create only one instance")
    void testExercise2_FunctionalCorrectness() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        var response = exercise2.execute();
        assertTrue(response.success(),
            "Exercise 2: Only one singleton instance should be created. Feedback: " + response.feedback());
    }
}
