package com.concurrency.learning.concepts.locks;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/locks")
@Tag(name = "04. Locks", description = "Learn about ReentrantLock, ReadWriteLock, and StampedLock")
public class LocksController {

    @Autowired
    private LocksConceptExample conceptExample;

    @Autowired
    private LocksExercise1 exercise1;

    @Autowired
    private LocksExercise2 exercise2;

    @Autowired
    private LocksExercise3 exercise3;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Explicit Locks",
               description = """
                   ## Explicit Locks (java.util.concurrent.locks)
                   
                   Explicit locks provide more flexibility than synchronized blocks.
                   
                   ### Lock Types
                   - **ReentrantLock** - Same semantics as synchronized, with more features
                   - **ReadWriteLock** - Separate read/write locks for better concurrency
                   - **StampedLock** - Optimistic reading for even better performance
                   
                   ### Code Example
                   ```java
                   // ReentrantLock with try-finally
                   ReentrantLock lock = new ReentrantLock();
                   
                   lock.lock();
                   try {
                       // Critical section
                       updateSharedData();
                   } finally {
                       lock.unlock();  // ALWAYS unlock in finally!
                   }
                   
                   // Try-lock with timeout
                   if (lock.tryLock(1, TimeUnit.SECONDS)) {
                       try {
                           // Got the lock
                       } finally {
                           lock.unlock();
                       }
                   } else {
                       // Couldn't acquire lock
                   }
                   
                   // ReadWriteLock for read-heavy workloads
                   ReadWriteLock rwLock = new ReentrantReadWriteLock();
                   
                   // Multiple readers allowed
                   rwLock.readLock().lock();
                   try {
                       return data.get(key);
                   } finally {
                       rwLock.readLock().unlock();
                   }
                   
                   // Only one writer, blocks all readers
                   rwLock.writeLock().lock();
                   try {
                       data.put(key, value);
                   } finally {
                       rwLock.writeLock().unlock();
                   }
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: ReentrantLock with Try-Lock",
               description = "Practice using ReentrantLock with timeout")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: ReadWriteLock",
               description = "Implement a cache with ReadWriteLock")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }

    @GetMapping("/exercise3")
    @Operation(summary = "Exercise 3: StampedLock Optimistic Reading",
               description = "Practice optimistic locking with StampedLock")
    public ResponseEntity<ExerciseResponse> exercise3() {
        return ResponseEntity.ok(exercise3.execute());
    }
}
