package com.concurrency.learning.concepts.fork_join;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: RECURSIVEACTION FOR PARALLEL PROCESSING              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement parallel array transformation using RecursiveAction   ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Implement compute() in ParallelTransformTask                              ║
 * ║  2. If segment is small (<=THRESHOLD), transform directly                     ║
 * ║  3. Otherwise, split and use invokeAll() for parallel execution              ║
 * ║                                                                               ║
 * ║  KEY DIFFERENCE FROM RecursiveTask:                                           ║
 * ║  - RecursiveAction: No return value (void compute())                         ║
 * ║  - RecursiveTask<V>: Returns a value (V compute())                           ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ForkJoinExercise2 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class ParallelTransformTask extends RecursiveAction {
        private final int[] array;
        private final int start, end;
        private static final int THRESHOLD = 1000;

        public ParallelTransformTask(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        /**
         * TODO: Double each element in parallel
         * 
         * Algorithm:
         * if (end - start <= THRESHOLD) {
         *     // Base case: transform directly
         *     for (int i = start; i < end; i++) {
         *         array[i] = array[i] * 2;
         *     }
         * } else {
         *     // Split and execute in parallel
         *     int mid = (start + end) / 2;
         *     invokeAll(
         *         new ParallelTransformTask(array, start, mid),
         *         new ParallelTransformTask(array, mid, end)
         *     );
         * }
         */
        @Override
        protected void compute() {
            // TODO: Implement the algorithm above
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public void parallelTransform(int[] array) {
        ForkJoinPool pool = ForkJoinPool.commonPool();
        pool.invoke(new ParallelTransformTask(array, 0, array.length));
    }

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement compute() in ParallelTransformTask
     * 2. If segment <= THRESHOLD: double elements directly
     * 3. Otherwise: split and use invokeAll()
     * 4. Uncomment the code below
     */
    public ExerciseResponse execute() {
        // Create test array
        int[] array = new int[10000];
        int[] expected = new int[10000];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
            expected[i] = (i + 1) * 2;  // Should be doubled
        }
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing compute()
        // ─────────────────────────────────────────────────────────────────────
        // parallelTransform(array);
        // 
        // // Check a sample of elements
        // boolean allCorrect = true;
        // for (int i = 0; i < 100; i++) {
        //     if (array[i] != expected[i]) {
        //         allCorrect = false;
        //         break;
        //     }
        // }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement compute() in ParallelTransformTask. " +
            "If segment <= THRESHOLD, double elements directly. Otherwise split and invokeAll(). " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("arraySize", array.length);
        result.put("threshold", 1000);
        result.put("sampleBefore", Arrays.asList(1, 2, 3, 4, 5));
        result.put("sampleAfter", Arrays.asList(array[0], array[1], array[2], array[3], array[4]));
        result.put("elementsDoubled", allCorrect);
        
        boolean success = allCorrect;
        
        return new ExerciseResponse(
            "Fork/Join Exercise 2",
            "Implement parallel array transformation with RecursiveAction",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Parallel transformation works correctly!" 
                    : "Transformation incorrect. Elements should be doubled.",
            Arrays.asList("RecursiveAction", "invokeAll", "parallel transformation")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Base case check: if (end - start <= THRESHOLD)",
            "HINT 2: In base case, loop and double: array[i] = array[i] * 2",
            "HINT 3: To split: int mid = (start + end) / 2",
            "HINT 4: Use invokeAll(leftTask, rightTask) to execute both in parallel"
        );
    }

    private String getCodeTemplate() {
        return """
            @Override
            protected void compute() {
                if (end - start <= THRESHOLD) {
                    for (int i = start; i < end; i++) {
                        array[i] = array[i] * 2;
                    }
                } else {
                    int mid = (start + end) / 2;
                    invokeAll(
                        new ParallelTransformTask(array, start, mid),
                        new ParallelTransformTask(array, mid, end)
                    );
                }
            }
            """;
    }
}
