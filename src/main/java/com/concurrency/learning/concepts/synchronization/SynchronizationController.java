package com.concurrency.learning.concepts.synchronization;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/synchronization")
@Tag(name = "02. Synchronization & Monitors", description = "Learn about Java synchronization primitives and monitor pattern")
public class SynchronizationController {

    @Autowired
    private SynchronizationConceptExample conceptExample;

    @Autowired
    private SynchronizationExercise1 exercise1;

    @Autowired
    private SynchronizationExercise2 exercise2;

    @Autowired
    private SynchronizationExercise3 exercise3;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Synchronization & Monitors",
               description = """
                   ## Synchronization & Monitors
                   
                   Synchronization prevents race conditions by ensuring only one thread accesses critical sections at a time.
                   
                   ### Key Concepts
                   - **Monitor** - Every Java object has an intrinsic lock (monitor)
                   - **synchronized** - Keyword to acquire object's monitor
                   - **wait()/notify()** - Inter-thread communication
                   
                   ### Code Example
                   ```java
                   // Synchronized method
                   class Counter {
                       private int count = 0;
                       
                       public synchronized void increment() {
                           count++;  // Thread-safe
                       }
                       
                       public synchronized int getCount() {
                           return count;
                       }
                   }
                   
                   // Synchronized block (finer control)
                   class BetterCounter {
                       private int count = 0;
                       private final Object lock = new Object();
                       
                       public void increment() {
                           synchronized(lock) {
                               count++;
                           }
                       }
                   }
                   
                   // Wait/Notify pattern
                   synchronized(sharedObject) {
                       while (!condition) {
                           sharedObject.wait();  // Releases lock
                       }
                       // Do work
                       sharedObject.notifyAll();  // Wake waiting threads
                   }
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: Synchronized Methods",
               description = "Practice using synchronized methods to protect shared state")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Synchronized Blocks",
               description = "Practice using synchronized blocks for fine-grained locking")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }

    @GetMapping("/exercise3")
    @Operation(summary = "Exercise 3: Wait/Notify Mechanism",
               description = "Practice using wait() and notify() for thread coordination")
    public ResponseEntity<ExerciseResponse> exercise3() {
        return ResponseEntity.ok(exercise3.execute());
    }
}
