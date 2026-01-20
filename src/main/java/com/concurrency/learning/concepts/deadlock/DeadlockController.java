package com.concurrency.learning.concepts.deadlock;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deadlock")
@Tag(name = "13. Deadlock Avoidance", description = "Learn to detect and prevent deadlocks")
public class DeadlockController {

    @Autowired
    private DeadlockConceptExample conceptExample;

    @Autowired
    private DeadlockExercise1 exercise1;

    @Autowired
    private DeadlockExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Deadlock Detection & Prevention",
               description = """
                   ## Deadlock Detection & Prevention
                   
                   Deadlock occurs when threads wait for each other to release locks, creating a cycle.
                   
                   ### Four Conditions (ALL required)
                   1. **Mutual Exclusion** - Resources can't be shared
                   2. **Hold and Wait** - Hold one lock while waiting for another
                   3. **No Preemption** - Can't forcibly take locks
                   4. **Circular Wait** - Cycle of threads waiting
                   
                   ### Code Example
                   ```java
                   // DEADLOCK EXAMPLE - DON'T DO THIS
                   Object lock1 = new Object();
                   Object lock2 = new Object();
                   
                   // Thread 1
                   synchronized(lock1) {
                       Thread.sleep(100);
                       synchronized(lock2) { }  // Waits for Thread 2
                   }
                   
                   // Thread 2
                   synchronized(lock2) {
                       Thread.sleep(100);
                       synchronized(lock1) { }  // Waits for Thread 1
                   }
                   // DEADLOCK! Both waiting forever.
                   
                   // SOLUTION 1: Lock ordering (acquire in consistent order)
                   // Thread 1 & 2 both:
                   synchronized(lock1) {
                       synchronized(lock2) { }
                   }
                   
                   // SOLUTION 2: Try-lock with timeout
                   ReentrantLock lockA = new ReentrantLock();
                   ReentrantLock lockB = new ReentrantLock();
                   
                   if (lockA.tryLock(1, TimeUnit.SECONDS)) {
                       try {
                           if (lockB.tryLock(1, TimeUnit.SECONDS)) {
                               try {
                                   // Got both locks
                               } finally {
                                   lockB.unlock();
                               }
                           }
                       } finally {
                           lockA.unlock();
                       }
                   }
                   
                   // SOLUTION 3: Use a single coarse-grained lock
                   synchronized(singleLock) {
                       // Access all shared resources
                   }
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: Fix a Deadlock",
               description = "Identify and fix a deadlock condition")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Lock Ordering",
               description = "Implement consistent lock ordering to prevent deadlock")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
