package com.concurrency.learning.concepts.executors;

import com.concurrency.learning.BaseExerciseTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ExecutorsExerciseTest extends BaseExerciseTest {

    @Autowired
    private ExecutorsExercise1 exercise1;

    @Autowired
    private ExecutorsExercise2 exercise2;

    @Autowired
    private ExecutorsExercise3 exercise3;

    @Test
    @Order(1)
    @DisplayName("Exercise 1: Should use newFixedThreadPool")
    void testExercise1_FixedThreadPoolKeyword() {
        skipIfNotImplemented(() -> exercise1.execute());
        
        String sourceCode = readSourceCode(ExecutorsExercise1.class);
        assertTrue(sourceCode.contains("newFixedThreadPool"),
            "Exercise 1 must use Executors.newFixedThreadPool()");
    }

    @Test
    @Order(10)
    @DisplayName("Exercise 2: Should use Callable and Future")
    void testExercise2_CallableFutureKeywords() {
        skipIfNotImplemented(() -> exercise2.execute());
        
        String sourceCode = readSourceCode(ExecutorsExercise2.class);
        assertTrue(sourceCode.contains("Callable") && sourceCode.contains("Future"),
            "Exercise 2 must use Callable and Future");
    }

    @Test
    @Order(20)
    @DisplayName("Exercise 3: Should use ScheduledExecutorService")
    void testExercise3_ScheduledExecutorKeyword() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(ExecutorsExercise3.class);
        assertTrue(sourceCode.contains("ScheduledExecutorService") || 
                   sourceCode.contains("newScheduledThreadPool"),
            "Exercise 3 must use ScheduledExecutorService");
    }

    @Test
    @Order(21)
    @DisplayName("Exercise 3: Should use scheduleAtFixedRate")
    void testExercise3_ScheduleMethod() {
        skipIfNotImplemented(() -> exercise3.execute());
        
        String sourceCode = readSourceCode(ExecutorsExercise3.class);
        assertTrue(sourceCode.contains("scheduleAtFixedRate") || 
                   sourceCode.contains("scheduleWithFixedDelay"),
            "Exercise 3 must use scheduling methods");
    }
}
