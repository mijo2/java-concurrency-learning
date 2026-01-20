package com.concurrency.learning.concepts.atomic_cas;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/atomic")
@Tag(name = "05. Atomic & CAS", description = "Learn about atomic variables and Compare-And-Swap operations")
public class AtomicController {

    @Autowired
    private AtomicConceptExample conceptExample;

    @Autowired
    private AtomicExercise1 exercise1;

    @Autowired
    private AtomicExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Atomic Variables & CAS",
               description = """
                   ## Atomic Variables & Compare-And-Swap (CAS)
                   
                   Atomic classes provide lock-free thread-safe operations using CPU-level CAS instructions.
                   
                   ### Key Classes
                   - **AtomicInteger/Long/Boolean** - Atomic primitives
                   - **AtomicReference** - Atomic object references
                   - **LongAdder/LongAccumulator** - High-contention counters
                   
                   ### Code Example
                   ```java
                   // AtomicInteger - thread-safe counter
                   AtomicInteger counter = new AtomicInteger(0);
                   
                   counter.incrementAndGet();     // Returns new value
                   counter.getAndIncrement();     // Returns old value
                   counter.addAndGet(5);          // Add and return new
                   counter.compareAndSet(5, 10);  // CAS operation
                   
                   // Compare-And-Swap explained:
                   // compareAndSet(expected, newValue)
                   // If current == expected, set to newValue and return true
                   // Otherwise, return false (another thread modified it)
                   
                   int expected, newValue;
                   do {
                       expected = counter.get();
                       newValue = expected * 2;
                   } while (!counter.compareAndSet(expected, newValue));
                   
                   // AtomicReference for objects
                   AtomicReference<Node> head = new AtomicReference<>();
                   
                   Node newHead = new Node(data);
                   Node oldHead;
                   do {
                       oldHead = head.get();
                       newHead.next = oldHead;
                   } while (!head.compareAndSet(oldHead, newHead));
                   
                   // LongAdder - better for high contention
                   LongAdder adder = new LongAdder();
                   adder.increment();
                   long sum = adder.sum();
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: AtomicInteger Counter",
               description = "Implement a thread-safe counter with AtomicInteger")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: CAS-based Stack",
               description = "Implement a lock-free stack using CAS")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
