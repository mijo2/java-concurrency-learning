package com.concurrency.learning.concepts.executors;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/executors")
@Tag(name = "08. Executors & Thread Pools", description = "Learn about ExecutorService and thread pool patterns")
public class ExecutorsController {

    @Autowired
    private ExecutorsConceptExample conceptExample;

    @Autowired
    private ExecutorsExercise1 exercise1;

    @Autowired
    private ExecutorsExercise2 exercise2;

    @Autowired
    private ExecutorsExercise3 exercise3;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Executors & Thread Pools",
               description = """
                   ## Executors & Thread Pools
                   
                   ExecutorService manages thread pools for efficient task execution.
                   
                   ### Pool Types
                   - **newFixedThreadPool(n)** - Fixed number of threads
                   - **newCachedThreadPool()** - Grows as needed, reuses idle threads
                   - **newSingleThreadExecutor()** - Single worker thread
                   - **newScheduledThreadPool(n)** - Scheduled/periodic tasks
                   
                   ### Code Example
                   ```java
                   // Create a fixed thread pool
                   ExecutorService executor = Executors.newFixedThreadPool(4);
                   
                   // Submit Runnable (no return value)
                   executor.submit(() -> {
                       System.out.println("Task running on " + Thread.currentThread().getName());
                   });
                   
                   // Submit Callable (returns value)
                   Future<String> future = executor.submit(() -> {
                       return computeResult();
                   });
                   
                   // Get result (blocks until complete)
                   String result = future.get();
                   String result = future.get(5, TimeUnit.SECONDS);  // With timeout
                   
                   // Submit multiple tasks
                   List<Callable<Integer>> tasks = List.of(
                       () -> compute(1),
                       () -> compute(2),
                       () -> compute(3)
                   );
                   List<Future<Integer>> futures = executor.invokeAll(tasks);
                   Integer first = executor.invokeAny(tasks);  // First completed
                   
                   // ALWAYS shutdown when done
                   executor.shutdown();
                   executor.awaitTermination(60, TimeUnit.SECONDS);
                   
                   // Scheduled execution
                   ScheduledExecutorService scheduler = 
                       Executors.newScheduledThreadPool(2);
                   scheduler.schedule(task, 5, TimeUnit.SECONDS);  // Delay
                   scheduler.scheduleAtFixedRate(task, 0, 1, TimeUnit.SECONDS);  // Periodic
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: Fixed Thread Pool",
               description = "Create and use a fixed thread pool")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Callable and Future",
               description = "Use Callable tasks and handle Future results")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }

    @GetMapping("/exercise3")
    @Operation(summary = "Exercise 3: Scheduled Executor",
               description = "Schedule tasks for delayed and periodic execution")
    public ResponseEntity<ExerciseResponse> exercise3() {
        return ResponseEntity.ok(exercise3.execute());
    }
}
