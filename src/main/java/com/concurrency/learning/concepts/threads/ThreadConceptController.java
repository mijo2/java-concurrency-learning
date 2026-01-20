package com.concurrency.learning.concepts.threads;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/threads")
@Tag(name = "01. Threads & Thread Lifecycle", description = "Learn about Java threads and their lifecycle states")
public class ThreadConceptController {

    @Autowired
    private ThreadConceptExample conceptExample;

    @Autowired
    private ThreadExercise1 exercise1;

    @Autowired
    private ThreadExercise2 exercise2;

    @Autowired
    private ThreadExercise3 exercise3;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Threads & Thread Lifecycle",
               description = """
                   ## Threads & Thread Lifecycle
                   
                   A Thread is the smallest unit of execution within a process.
                   
                   ### Thread Lifecycle States
                   - **NEW** → Thread created but not started
                   - **RUNNABLE** → Thread is executing or ready to execute
                   - **BLOCKED** → Waiting to acquire a monitor lock
                   - **WAITING** → Waiting indefinitely for another thread
                   - **TIMED_WAITING** → Waiting for a specified time
                   - **TERMINATED** → Thread has completed execution
                   
                   ### Code Example
                   ```java
                   // Method 1: Extending Thread class
                   class MyThread extends Thread {
                       @Override
                       public void run() {
                           System.out.println("Thread running: " + getName());
                       }
                   }
                   
                   // Method 2: Implementing Runnable (PREFERRED)
                   Thread t2 = new Thread(() -> {
                       System.out.println("Runnable running");
                   });
                   
                   // Start threads (NOT run()!)
                   MyThread t1 = new MyThread();
                   t1.start();
                   t2.start();
                   
                   // Wait for completion
                   t1.join();
                   t2.join();
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: Create a Thread by Extending Thread Class",
               description = "Practice creating a thread by extending the Thread class")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Create a Thread using Runnable Interface",
               description = "Practice creating a thread by implementing the Runnable interface")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }

    @GetMapping("/exercise3")
    @Operation(summary = "Exercise 3: Thread Lifecycle States",
               description = "Practice observing and managing thread lifecycle states")
    public ResponseEntity<ExerciseResponse> exercise3() {
        return ResponseEntity.ok(exercise3.execute());
    }
}
