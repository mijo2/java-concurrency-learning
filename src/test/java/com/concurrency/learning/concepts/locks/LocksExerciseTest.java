package com.concurrency.learning.concepts.locks;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LocksExerciseTest extends BaseExerciseTest {

    @Autowired
    private LocksExercise1 exercise1;

    @Autowired
    private LocksExercise2 exercise2;

    @Autowired
    private LocksExercise3 exercise3;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use ReentrantLock")
    void testExercise1_ReentrantLockKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(LocksExercise1.class);
        assertTrue(sourceCode.contains("ReentrantLock"),
            "Exercise 1 must use ReentrantLock");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use tryLock with timeout")
    void testExercise1_TryLockKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(LocksExercise1.class);
        assertTrue(sourceCode.contains("tryLock("),
            "Exercise 1 must use tryLock() for timeout-based locking");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use ReadWriteLock")
    void testExercise2_ReadWriteLockKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(LocksExercise2.class);
        assertTrue(sourceCode.contains("ReadWriteLock") || sourceCode.contains("ReentrantReadWriteLock"),
            "Exercise 2 must use ReadWriteLock or ReentrantReadWriteLock");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should use readLock() and writeLock()")
    void testExercise2_LockMethods() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(LocksExercise2.class);
        assertTrue(sourceCode.contains("readLock()") && sourceCode.contains("writeLock()"),
            "Exercise 2 must use both readLock() and writeLock()");
    }

    @Test
    @Order(20)
    @DisplayName("Exercise 3: Should use StampedLock")
    void testExercise3_StampedLockKeyword() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(LocksExercise3.class);
        assertTrue(sourceCode.contains("StampedLock"),
            "Exercise 3 must use StampedLock");
    }

    @Test
    @Order(21)
    @DisplayName("Exercise 3: Should use tryOptimisticRead()")
    void testExercise3_OptimisticRead() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(LocksExercise3.class);
        assertTrue(sourceCode.contains("tryOptimisticRead()"),
            "Exercise 3 must use tryOptimisticRead() for optimistic locking");
    }

    @Test
    @Order(22)
    @DisplayName("Exercise 3: Should use validate()")
    void testExercise3_Validate() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(LocksExercise3.class);
        assertTrue(sourceCode.contains("validate("),
            "Exercise 3 must use validate() to check optimistic read");
    }
}
