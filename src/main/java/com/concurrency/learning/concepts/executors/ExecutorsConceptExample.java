package com.concurrency.learning.concepts.executors;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    EXECUTORS & THREAD POOLS                                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  ExecutorService provides a higher-level abstraction for managing threads.  ║
 * ║  Instead of creating threads manually, submit tasks to a thread pool.       ║
 * ║                                                                               ║
 * ║  EXECUTOR TYPES:                                                              ║
 * ║  ┌────────────────────────────┬─────────────────────────────────────────────┐║
 * ║  │ newFixedThreadPool(n)      │ Fixed number of threads                     │║
 * ║  │ newCachedThreadPool()      │ Creates threads as needed, reuses idle      │║
 * ║  │ newSingleThreadExecutor()  │ Single thread, tasks queued                 │║
 * ║  │ newScheduledThreadPool(n)  │ Scheduled/periodic task execution          │║
 * ║  │ newWorkStealingPool()      │ Fork/join based, work stealing             │║
 * ║  └────────────────────────────┴─────────────────────────────────────────────┘║
 * ║                                                                               ║
 * ║  TASK TYPES:                                                                  ║
 * ║  - Runnable: No return value                                                  ║
 * ║  - Callable<T>: Returns result of type T                                     ║
 * ║                                                                               ║
 * ║  FUTURE<T>: Handle to pending result, can block or check completion          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ExecutorsConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "ExecutorService manages thread lifecycle and task submission",
            "Thread pools reuse threads, avoiding creation overhead",
            "Callable returns a result; Runnable does not",
            "Future represents pending computation result",
            "Always shutdown() executor to release resources",
            "Use invokeAll() for batch task submission"
        );

        String codeExample = """
            // FIXED THREAD POOL
            ExecutorService executor = Executors.newFixedThreadPool(4);
            
            // Submit Runnable (no return value)
            executor.submit(() -> System.out.println("Task executed"));
            
            // Submit Callable (returns result)
            Future<Integer> future = executor.submit(() -> {
                Thread.sleep(1000);
                return 42;
            });
            
            // Get result (blocks until complete)
            Integer result = future.get();
            
            // Get with timeout
            Integer result = future.get(5, TimeUnit.SECONDS);
            
            // Check status
            boolean isDone = future.isDone();
            boolean isCancelled = future.isCancelled();
            
            // Cancel task
            future.cancel(true);  // true = interrupt if running
            
            // BATCH SUBMISSION
            List<Callable<String>> tasks = List.of(
                () -> "Task 1",
                () -> "Task 2",
                () -> "Task 3"
            );
            
            // Execute all and wait
            List<Future<String>> futures = executor.invokeAll(tasks);
            
            // Execute any (first to complete)
            String firstResult = executor.invokeAny(tasks);
            
            // SCHEDULED EXECUTOR
            ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
            
            // Run after delay
            scheduler.schedule(() -> doTask(), 5, TimeUnit.SECONDS);
            
            // Run periodically (fixed rate)
            scheduler.scheduleAtFixedRate(() -> doTask(), 
                0, 1, TimeUnit.SECONDS);  // initial delay, period
            
            // SHUTDOWN
            executor.shutdown();  // Graceful shutdown
            executor.awaitTermination(10, TimeUnit.SECONDS);
            
            // Or force shutdown
            executor.shutdownNow();  // Attempts to stop running tasks
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Forgetting to shutdown executor (resource leak)",
            "Using unbounded thread pools (CachedThreadPool) with unbounded task queue",
            "Not handling RejectedExecutionException",
            "Blocking indefinitely on Future.get() without timeout"
        );

        List<String> bestPractices = Arrays.asList(
            "Always shutdown executors in finally block or use try-with-resources",
            "Size thread pools based on task type (CPU-bound vs I/O-bound)",
            "Use get(timeout) instead of get() to avoid indefinite blocking",
            "Consider CompletableFuture for complex async workflows"
        );

        return new ConceptResponse(
            "Executors & Thread Pools",
            "Managing threads efficiently with ExecutorService",
            keyPoints,
            codeExample,
            "ExecutorService decouples task submission from thread management.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/executors/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        try {
            // Submit multiple Callable tasks
            List<Callable<String>> tasks = Arrays.asList(
                () -> { Thread.sleep(100); return "Task-1 completed"; },
                () -> { Thread.sleep(50); return "Task-2 completed"; },
                () -> { Thread.sleep(150); return "Task-3 completed"; }
            );
            
            long startTime = System.currentTimeMillis();
            List<Future<String>> futures = executor.invokeAll(tasks);
            
            List<String> results = new ArrayList<>();
            for (Future<String> future : futures) {
                results.add(future.get());
            }
            long duration = System.currentTimeMillis() - startTime;
            
            result.put("tasks_submitted", 3);
            result.put("results", results);
            result.put("parallel_execution_time_ms", duration);
            result.put("lesson", "3 tasks (100+50+150=300ms) completed in ~150ms due to parallel execution");
            result.put("success", true);
            
        } catch (InterruptedException | ExecutionException e) {
            result.put("error", e.getMessage());
            result.put("success", false);
        } finally {
            executor.shutdown();
        }
        
        return result;
    }
}
