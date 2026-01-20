package com.concurrency.learning.concepts.virtual_threads;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VirtualThreadsExerciseTest extends BaseExerciseTest {

    @Autowired
    private VirtualThreadsExercise1 exercise1;

    @Autowired
    private VirtualThreadsExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use Thread.ofVirtual()")
    void testExercise1_VirtualThreadKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(VirtualThreadsExercise1.class);
        assertTrue(sourceCode.contains("Thread.ofVirtual()") || sourceCode.contains("ofVirtual()"),
            "Exercise 1 must use Thread.ofVirtual() to create virtual threads");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use newVirtualThreadPerTaskExecutor")
    void testExercise2_VirtualExecutorKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(VirtualThreadsExercise2.class);
        assertTrue(sourceCode.contains("newVirtualThreadPerTaskExecutor"),
            "Exercise 2 must use Executors.newVirtualThreadPerTaskExecutor()");
    }
}
