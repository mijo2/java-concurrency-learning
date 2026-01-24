package com.concurrency.learning.concepts.fork_join;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                         FORK/JOIN FRAMEWORK                                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  Fork/Join is designed for divide-and-conquer parallelism:                  ║
 * ║  1. FORK: Split task into smaller subtasks                                  ║
 * ║  2. EXECUTE: Process subtasks in parallel                                    ║
 * ║  3. JOIN: Combine results from subtasks                                     ║
 * ║                                                                               ║
 * ║  COMPONENTS:                                                                  ║
 * ║  - ForkJoinPool: Thread pool optimized for fork/join                        ║
 * ║  - RecursiveTask<V>: Returns a result                                        ║
 * ║  - RecursiveAction: No result (void)                                         ║
 * ║                                                                               ║
 * ║  WORK STEALING:                                                               ║
 * ║  Idle threads steal tasks from busy threads' queues                         ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ForkJoinConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "Fork/Join implements divide-and-conquer parallelism",
            "RecursiveTask returns a value; RecursiveAction returns void",
            "fork() submits task for async execution",
            "join() waits for task completion and returns result",
            "Work stealing keeps all threads busy",
            "Best for CPU-bound recursive algorithms"
        );

        String codeExample = """
            // RECURSIVE TASK - Returns a result
            class SumTask extends RecursiveTask<Long> {
                private final int[] array;
                private final int start, end;
                private static final int THRESHOLD = 1000;
                
                SumTask(int[] array, int start, int end) {
                    this.array = array;
                    this.start = start;
                    this.end = end;
                }
                
                @Override
                protected Long compute() {
                    if (end - start <= THRESHOLD) {
                        // Base case: compute directly
                        long sum = 0;
                        for (int i = start; i < end; i++) {
                            sum += array[i];
                        }
                        return sum;
                    } else {
                        // Recursive case: split and fork
                        int mid = (start + end) / 2;
                        SumTask left = new SumTask(array, start, mid);
                        SumTask right = new SumTask(array, mid, end);
                        
                        left.fork();  // Execute left in parallel
                        Long rightResult = right.compute();  // Execute right in current thread
                        Long leftResult = left.join();  // Wait for left
                        
                        return leftResult + rightResult;
                    }
                }
            }
            
            // USAGE
            ForkJoinPool pool = ForkJoinPool.commonPool();
            int[] array = new int[10000];
            Long result = pool.invoke(new SumTask(array, 0, array.length));
            
            // RECURSIVE ACTION - No return value
            class IncrementTask extends RecursiveAction {
                private final int[] array;
                private final int start, end;
                private static final int THRESHOLD = 1000;
                
                @Override
                protected void compute() {
                    if (end - start <= THRESHOLD) {
                        for (int i = start; i < end; i++) {
                            array[i]++;
                        }
                    } else {
                        int mid = (start + end) / 2;
                        invokeAll(
                            new IncrementTask(array, start, mid),
                            new IncrementTask(array, mid, end)
                        );
                    }
                }
            }
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Setting threshold too low (overhead > benefit)",
            "Using fork() on both subtasks (should compute one locally)",
            "Blocking operations in Fork/Join tasks",
            "Not handling exceptions properly in tasks"
        );

        List<String> bestPractices = Arrays.asList(
            "Use compute() for one subtask, fork()+join() for other",
            "Set threshold based on profiling (typically 1000-10000 elements)",
            "Avoid blocking I/O in Fork/Join tasks",
            "Consider parallel streams for simple cases"
        );

        return new ConceptResponse(
            "Fork/Join Framework",
            "Parallel divide-and-conquer with work stealing",
            keyPoints,
            codeExample,
            "Fork/Join efficiently parallelizes recursive algorithms.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/fork-join/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        // Demo parallel sum
        int[] array = new int[100000];
        Arrays.fill(array, 1);
        
        long seqStart = System.currentTimeMillis();
        long seqSum = 0;
        for (int i : array) seqSum += i;
        long seqTime = System.currentTimeMillis() - seqStart;
        
        ForkJoinPool pool = ForkJoinPool.commonPool();
        long parStart = System.currentTimeMillis();
        Long parSum = pool.invoke(new SumTask(array, 0, array.length));
        long parTime = System.currentTimeMillis() - parStart;
        
        result.put("array_size", array.length);
        result.put("sequential_sum", seqSum);
        result.put("sequential_time_ms", seqTime);
        result.put("parallel_sum", parSum);
        result.put("parallel_time_ms", parTime);
        result.put("parallelism_level", pool.getParallelism());
        result.put("success", true);
        
        return result;
    }

    static class SumTask extends RecursiveTask<Long> {
        private final int[] array;
        private final int start, end;
        private static final int THRESHOLD = 5000;

        SumTask(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override
        protected Long compute() {
            if (end - start <= THRESHOLD) {
                long sum = 0;
                for (int i = start; i < end; i++) sum += array[i];
                return sum;
            }
            int mid = (start + end) / 2;
            SumTask left = new SumTask(array, start, mid);
            SumTask right = new SumTask(array, mid, end);
            left.fork();
            return right.compute() + left.join();
        }
    }
}
