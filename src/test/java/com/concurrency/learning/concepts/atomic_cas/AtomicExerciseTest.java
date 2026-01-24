package com.concurrency.learning.concepts.atomic_cas;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AtomicExerciseTest extends BaseExerciseTest {

    @Autowired
    private AtomicExercise1 exercise1;

    @Autowired
    private AtomicExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use AtomicInteger")
    void testExercise1_AtomicIntegerKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(AtomicExercise1.class);
        assertTrue(sourceCode.contains("AtomicInteger"),
            "Exercise 1 must use AtomicInteger for thread-safe counting");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use incrementAndGet or similar atomic method")
    void testExercise1_AtomicMethod() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(AtomicExercise1.class);
        assertTrue(sourceCode.contains("incrementAndGet") || 
                   sourceCode.contains("getAndIncrement") ||
                   sourceCode.contains("addAndGet"),
            "Exercise 1 must use atomic increment method");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use AtomicReference")
    void testExercise2_AtomicReferenceKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(AtomicExercise2.class);
        assertTrue(sourceCode.contains("AtomicReference"),
            "Exercise 2 must use AtomicReference for lock-free stack");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should use compareAndSet for CAS")
    void testExercise2_CompareAndSet() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(AtomicExercise2.class);
        assertTrue(sourceCode.contains("compareAndSet("),
            "Exercise 2 must use compareAndSet() for CAS operations");
    }
}
