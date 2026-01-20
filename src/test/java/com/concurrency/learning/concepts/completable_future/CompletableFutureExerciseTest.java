package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CompletableFutureExerciseTest extends BaseExerciseTest {

    @Autowired
    private CompletableFutureExercise1 exercise1;

    @Autowired
    private CompletableFutureExercise2 exercise2;

    @Autowired
    private CompletableFutureExercise3 exercise3;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use supplyAsync")
    void testExercise1_SupplyAsyncKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(CompletableFutureExercise1.class);
        assertTrue(sourceCode.contains("supplyAsync"),
            "Exercise 1 must use CompletableFuture.supplyAsync()");
    }

    @Test
    @Order(2)
    @DisplayName("Exercise 1: Should use thenApply")
    void testExercise1_ThenApplyKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(CompletableFutureExercise1.class);
        assertTrue(sourceCode.contains("thenApply"),
            "Exercise 1 must use thenApply() for transformation");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use thenCombine")
    void testExercise2_ThenCombineKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(CompletableFutureExercise2.class);
        assertTrue(sourceCode.contains("thenCombine"),
            "Exercise 2 must use thenCombine() for combining futures");
    }

    @Test
    @Order(11)
    @DisplayName("Exercise 2: Should use thenCompose")
    void testExercise2_ThenComposeKeyword() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(CompletableFutureExercise2.class);
        assertTrue(sourceCode.contains("thenCompose"),
            "Exercise 2 must use thenCompose() for chaining");
    }

    @Test
    @Order(20)
    @DisplayName("Exercise 3: Should use exceptionally")
    void testExercise3_ExceptionallyKeyword() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(CompletableFutureExercise3.class);
        assertTrue(sourceCode.contains("exceptionally"),
            "Exercise 3 must use exceptionally() for error handling");
    }

    @Test
    @Order(21)
    @DisplayName("Exercise 3: Should use handle")
    void testExercise3_HandleKeyword() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(CompletableFutureExercise3.class);
        assertTrue(sourceCode.contains("handle("),
            "Exercise 3 must use handle() for result/error handling");
    }
}
