package com.concurrency.learning.concepts.executors;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: CALLABLE AND FUTURE                                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Use Callable and Future to get results from async tasks         ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Create Callable<Long> tasks that compute factorials                      ║
 * ║  2. Submit tasks and collect Future<Long> objects                            ║
 * ║  3. Use Future.get() to retrieve results                                     ║
 * ║                                                                               ║
 * ║  KEY DIFFERENCE: Callable returns a value, Runnable does not!                ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ExecutorsExercise2 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Compute factorials using Callable and Future
     * 
     * Steps:
     * 1. Create ExecutorService with newFixedThreadPool(4)
     * 2. For each number, create a Callable<Long> that returns factorial(n)
     * 3. Submit each Callable and store the Future<Long>
     * 4. Use Future.get() to retrieve each result
     * 5. Store results in the map: number -> factorial
     * 6. Shutdown executor
     */
    public Map<Integer, Long> computeFactorials(List<Integer> numbers) throws Exception {
        Map<Integer, Long> results = new HashMap<>();
        
        // TODO: Create ExecutorService
        // TODO: Submit Callable<Long> for each number
        // TODO: Collect results using Future.get()
        // TODO: Shutdown executor
        
        return results;
    }

    // Helper method - you can use this
    private long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Call computeFactorials() then uncomment result code
     */
    public ExerciseResponse execute() {
        List<Integer> numbers = Arrays.asList(5, 6, 7, 8, 10);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Call computeFactorials() after implementing it
        // ─────────────────────────────────────────────────────────────────────
        // Map<Integer, Long> results = computeFactorials(numbers);
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement computeFactorials() using ExecutorService, " +
            "Callable<Long>, and Future.get(). Then uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("inputNumbers", numbers);
            resultMap.put("computedFactorials", results);
            
            boolean success = true;
            for (int n : numbers) {
                long expected = factorial(n);
                Long actual = results.get(n);
                if (actual == null || actual != expected) {
                    success = false;
                    break;
                }
            }
            
            return new ExerciseResponse(
                "Executors Exercise 2",
                "Compute factorials using Callable and Future",
                "INTERMEDIATE",
                getHints(),
                getCodeTemplate(),
                resultMap,
                success,
                success ? "Excellent! All factorials computed correctly with Callable/Future!" 
                        : "Some factorials are incorrect. Check your implementation.",
                Arrays.asList("Callable", "Future", "Future.get()", "submit")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 2 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: ExecutorService executor = Executors.newFixedThreadPool(4);",
            "HINT 2: Callable<Long> task = () -> factorial(n);",
            "HINT 3: Future<Long> future = executor.submit(task);",
            "HINT 4: Long result = future.get();  // blocks until result is ready"
        );
    }

    private String getCodeTemplate() {
        return """
            public Map<Integer, Long> computeFactorials(List<Integer> numbers) throws Exception {
                Map<Integer, Long> results = new HashMap<>();
                ExecutorService executor = Executors.newFixedThreadPool(4);
                Map<Integer, Future<Long>> futures = new HashMap<>();
                
                for (int n : numbers) {
                    Callable<Long> task = () -> factorial(n);
                    futures.put(n, executor.submit(task));
                }
                
                for (Map.Entry<Integer, Future<Long>> entry : futures.entrySet()) {
                    results.put(entry.getKey(), entry.getValue().get());
                }
                
                executor.shutdown();
                return results;
            }
            """;
    }
}
