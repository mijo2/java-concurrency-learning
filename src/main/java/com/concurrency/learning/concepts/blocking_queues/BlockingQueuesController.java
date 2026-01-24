package com.concurrency.learning.concepts.blocking_queues;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/blocking-queues")
@Tag(name = "07. Blocking Queues", description = "Learn about BlockingQueue implementations")
public class BlockingQueuesController {

    @Autowired
    private BlockingQueuesConceptExample conceptExample;

    @Autowired
    private BlockingQueuesExercise1 exercise1;

    @Autowired
    private BlockingQueuesExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Blocking Queues",
               description = """
                   ## Blocking Queues
                   
                   BlockingQueue provides thread-safe queues that block on put() when full and take() when empty.
                   
                   ### Implementations
                   - **ArrayBlockingQueue** - Bounded, array-backed
                   - **LinkedBlockingQueue** - Optionally bounded, linked nodes
                   - **PriorityBlockingQueue** - Unbounded, priority ordering
                   - **SynchronousQueue** - Zero capacity, direct handoff
                   
                   ### Code Example
                   ```java
                   // ArrayBlockingQueue - bounded queue
                   BlockingQueue<Task> queue = new ArrayBlockingQueue<>(100);
                   
                   // Blocking operations
                   queue.put(task);    // Blocks if full
                   Task t = queue.take();  // Blocks if empty
                   
                   // Non-blocking with timeout
                   boolean added = queue.offer(task, 1, TimeUnit.SECONDS);
                   Task t = queue.poll(1, TimeUnit.SECONDS);
                   
                   // Producer-Consumer pattern
                   // Producer thread
                   new Thread(() -> {
                       while (running) {
                           Task task = produceTask();
                           queue.put(task);  // Blocks when queue full
                       }
                   }).start();
                   
                   // Consumer thread
                   new Thread(() -> {
                       while (running) {
                           Task task = queue.take();  // Blocks when empty
                           processTask(task);
                       }
                   }).start();
                   
                   // PriorityBlockingQueue - tasks with priority
                   BlockingQueue<PriorityTask> pq = new PriorityBlockingQueue<>();
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: ArrayBlockingQueue Task Processor",
               description = "Implement a bounded task queue processor")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: PriorityBlockingQueue",
               description = "Implement a priority-based job scheduler")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
