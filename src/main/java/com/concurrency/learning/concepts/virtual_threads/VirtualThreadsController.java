package com.concurrency.learning.concepts.virtual_threads;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/virtual-threads")
@Tag(name = "11. Virtual Threads", description = "Learn about Project Loom lightweight threads")
public class VirtualThreadsController {

    @Autowired
    private VirtualThreadsConceptExample conceptExample;

    @Autowired
    private VirtualThreadsExercise1 exercise1;

    @Autowired
    private VirtualThreadsExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Virtual Threads (Project Loom)",
               description = """
                   ## Virtual Threads (Java 21+)
                   
                   Virtual threads are lightweight threads managed by the JVM, not the OS.
                   
                   ### Key Benefits
                   - **Millions of threads** - Very low memory overhead (~KB vs MB)
                   - **Simple programming model** - Write sync code, get async performance
                   - **Automatic scaling** - JVM manages carrier threads
                   
                   ### Code Example
                   ```java
                   // Create a virtual thread
                   Thread vThread = Thread.ofVirtual().start(() -> {
                       System.out.println("Running in virtual thread!");
                       Thread.sleep(1000);  // Unmounts, doesn't block OS thread
                   });
                   
                   // Named virtual thread
                   Thread.ofVirtual()
                       .name("my-virtual-thread")
                       .start(() -> doWork());
                   
                   // Virtual thread executor - preferred for I/O tasks
                   try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                       // Submit 10,000 tasks - each gets its own virtual thread!
                       for (int i = 0; i < 10_000; i++) {
                           executor.submit(() -> {
                               // Blocking I/O is fine - virtual thread unmounts
                               String result = httpClient.get(url);
                               return process(result);
                           });
                       }
                   }  // Automatically waits for all tasks
                   
                   // Check if running on virtual thread
                   if (Thread.currentThread().isVirtual()) {
                       System.out.println("I'm virtual!");
                   }
                   
                   // Factory for creating virtual threads
                   ThreadFactory factory = Thread.ofVirtual()
                       .name("worker-", 0)  // worker-0, worker-1, ...
                       .factory();
                   ```
                   
                   ### When to Use
                   - I/O-bound tasks (HTTP, DB, file)
                   - High-concurrency servers
                   - NOT for CPU-bound tasks (use platform threads)
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: Create Virtual Threads",
               description = "Create and run virtual threads")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Virtual Thread Executor",
               description = "Use virtual thread executor for concurrent I/O")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
