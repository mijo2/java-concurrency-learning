package com.concurrency.learning.concepts.deadlock;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DeadlockExerciseTest extends BaseExerciseTest {

    @Autowired
    private DeadlockExercise1 exercise1;

    @Autowired
    private DeadlockExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use lock ordering")
    void testExercise1_LockOrdering() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(DeadlockExercise1.class);
        assertTrue(sourceCode.contains("getId()") || sourceCode.contains("compareTo"),
            "Exercise 1 should implement lock ordering based on ID");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use tryLock")
    void testExercise2_TryLockKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(DeadlockExercise2.class);
        assertTrue(sourceCode.contains("tryLock("),
            "Exercise 2 must use tryLock() with timeout");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should use ReentrantLock")
    void testExercise2_ReentrantLockKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(DeadlockExercise2.class);
        assertTrue(sourceCode.contains("ReentrantLock"),
            "Exercise 2 must use ReentrantLock");
    }
}
