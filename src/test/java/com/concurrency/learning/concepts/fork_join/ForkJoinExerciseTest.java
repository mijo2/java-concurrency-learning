package com.concurrency.learning.concepts.fork_join;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ForkJoinExerciseTest extends BaseExerciseTest {

    @Autowired
    private ForkJoinExercise1 exercise1;

    @Autowired
    private ForkJoinExercise2 exercise2;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should extend RecursiveTask")
    void testExercise1_RecursiveTaskKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ForkJoinExercise1.class);
        assertTrue(sourceCode.contains("RecursiveTask"),
            "Exercise 1 must extend RecursiveTask");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use fork() and join()")
    void testExercise1_ForkJoinMethods() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ForkJoinExercise1.class);
        assertTrue(sourceCode.contains(".fork()") && sourceCode.contains(".join()"),
            "Exercise 1 must use fork() and join() methods");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should extend RecursiveAction")
    void testExercise2_RecursiveActionKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(ForkJoinExercise2.class);
        assertTrue(sourceCode.contains("RecursiveAction"),
            "Exercise 2 must extend RecursiveAction");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should use invokeAll")
    void testExercise2_InvokeAllMethod() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(ForkJoinExercise2.class);
        assertTrue(sourceCode.contains("invokeAll"),
            "Exercise 2 should use invokeAll() for parallel subtasks");
    }
}
