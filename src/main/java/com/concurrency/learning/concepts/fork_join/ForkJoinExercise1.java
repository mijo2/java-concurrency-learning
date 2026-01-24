package com.concurrency.learning.concepts.fork_join;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: RECURSIVETASK FOR PARALLEL SUM                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement parallel array sum using RecursiveTask                ║
 * ║                                                                               ║
 * ║  YOUR TASK: Implement the compute() method in ParallelSumTask               ║
 * ║  1. If array segment is small (<= THRESHOLD), sum directly                  ║
 * ║  2. Otherwise, split into two subtasks                                       ║
 * ║  3. fork() one task, compute() the other, then join()                       ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ForkJoinExercise1 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class ParallelSumTask extends RecursiveTask<Long> {
        private final int[] array;
        private final int start, end;
        private static final int THRESHOLD = 1000;

        public ParallelSumTask(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        /**
         * TODO: Implement compute() for parallel sum
         * 
         * Algorithm:
         * if (end - start <= THRESHOLD) {
         *     // Base case: compute sum directly
         *     long sum = 0;
         *     for (int i = start; i < end; i++) sum += array[i];
         *     return sum;
         * } else {
         *     // Recursive case: split and fork
         *     int mid = (start + end) / 2;
         *     ParallelSumTask left = new ParallelSumTask(array, start, mid);
         *     ParallelSumTask right = new ParallelSumTask(array, mid, end);
         *     left.fork();  // Execute left in parallel
         *     long rightResult = right.compute();  // Compute right in current thread
         *     long leftResult = left.join();  // Wait for left
         *     return leftResult + rightResult;
         * }
         */
        @Override
        protected Long compute() {
            // TODO: Implement the algorithm above
            return 0L;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public long parallelSum(int[] array) {
        ForkJoinPool pool = ForkJoinPool.commonPool();
        return pool.invoke(new ParallelSumTask(array, 0, array.length));
    }

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement compute() in ParallelSumTask
     * 2. If segment <= THRESHOLD: sum directly
     * 3. Otherwise: split, fork, compute, join
     * 4. Uncomment the result code below
     */
    public ExerciseResponse execute() {
        // Create test array
        int[] array = new int[10000];
        long expectedSum = 0;
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
            expectedSum += array[i];
        }
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing compute()
        // ─────────────────────────────────────────────────────────────────────
        // long actualSum = parallelSum(array);
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Implement compute() in ParallelSumTask using divide-and-conquer. " +
            "If segment <= THRESHOLD, sum directly. Otherwise split, fork, compute, and join. " +
            "Then uncomment the result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("arraySize", array.length);
        result.put("expectedSum", expectedSum);
        result.put("actualSum", actualSum);
        result.put("threshold", 1000);
        
        boolean success = actualSum == expectedSum;
        
        return new ExerciseResponse(
            "Fork/Join Exercise 1",
            "Implement parallel sum with RecursiveTask",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Your parallel sum is correct!" 
                    : "Sum is incorrect. Expected: " + expectedSum + ", Got: " + actualSum,
            Arrays.asList("RecursiveTask", "compute", "fork", "join")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Base case: if (end - start <= THRESHOLD) compute sum in a loop",
            "HINT 2: int mid = (start + end) / 2; to find midpoint",
            "HINT 3: Create left and right subtasks for each half",
            "HINT 4: left.fork(); long rightResult = right.compute(); long leftResult = left.join();"
        );
    }

    private String getCodeTemplate() {
        return """
            @Override
            protected Long compute() {
                if (end - start <= THRESHOLD) {
                    long sum = 0;
                    for (int i = start; i < end; i++) sum += array[i];
                    return sum;
                }
                int mid = (start + end) / 2;
                ParallelSumTask left = new ParallelSumTask(array, start, mid);
                ParallelSumTask right = new ParallelSumTask(array, mid, end);
                left.fork();
                return right.compute() + left.join();
            }
            """;
    }
}
