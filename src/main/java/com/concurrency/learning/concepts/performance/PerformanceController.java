package com.concurrency.learning.concepts.performance;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/performance")
@Tag(name = "15. Performance & Contention", description = "Learn about concurrent performance optimization")
public class PerformanceController {

    @Autowired
    private PerformanceConceptExample conceptExample;

    @Autowired
    private PerformanceExercise1 exercise1;

    @Autowired
    private PerformanceExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Performance & Contention",
               description = """
                   ## Performance & Contention
                   
                   Optimizing concurrent code requires reducing lock contention and choosing right data structures.
                   
                   ### Key Metrics
                   - **Throughput** - Operations per unit time
                   - **Latency** - Time for single operation
                   - **Contention** - Threads competing for locks
                   
                   ### Code Example
                   ```java
                   // PROBLEM: High contention - single lock
                   class HighContentionCounter {
                       private long count = 0;
                       public synchronized void increment() { count++; }
                   }
                   
                   // SOLUTION 1: Use atomic operations
                   class AtomicCounter {
                       private AtomicLong count = new AtomicLong();
                       public void increment() { count.incrementAndGet(); }
                   }
                   
                   // SOLUTION 2: Use LongAdder for high contention
                   class LowContentionCounter {
                       private LongAdder count = new LongAdder();
                       public void increment() { count.increment(); }
                       public long getCount() { return count.sum(); }
                   }
                   
                   // SOLUTION 3: Lock striping (like ConcurrentHashMap)
                   class StripedCounter {
                       private final AtomicLong[] counters = new AtomicLong[16];
                       
                       public void increment() {
                           int index = (int)(Thread.currentThread().getId() % 16);
                           counters[index].incrementAndGet();
                       }
                   }
                   
                   // Reduce lock scope
                   // BAD: Lock held too long
                   synchronized(lock) {
                       data = fetchFromDatabase();  // Slow I/O
                       process(data);
                   }
                   
                   // GOOD: Minimize critical section
                   Data data = fetchFromDatabase();  // Outside lock
                   synchronized(lock) {
                       process(data);  // Only synchronize what's needed
                   }
                   
                   // Use concurrent collections
                   // ConcurrentHashMap >> Collections.synchronizedMap
                   // CopyOnWriteArrayList (if reads >> writes)
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: Reduce Lock Contention",
               description = "Optimize a high-contention counter")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Choose Right Collection",
               description = "Select appropriate concurrent collection for scenario")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
