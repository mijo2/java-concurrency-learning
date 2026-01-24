package com.concurrency.learning.concepts.concurrent_collections;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/concurrent-collections")
@Tag(name = "06. Concurrent Collections", description = "Learn about thread-safe collection classes")
public class ConcurrentCollectionsController {

    @Autowired
    private ConcurrentCollectionsConceptExample conceptExample;

    @Autowired
    private ConcurrentCollectionsExercise1 exercise1;

    @Autowired
    private ConcurrentCollectionsExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Concurrent Collections",
               description = """
                   ## Concurrent Collections
                   
                   Thread-safe collections designed for concurrent access without external synchronization.
                   
                   ### Key Collections
                   - **ConcurrentHashMap** - Segmented locking, high concurrency
                   - **CopyOnWriteArrayList** - Safe iteration, write copies array
                   - **ConcurrentLinkedQueue** - Lock-free FIFO queue
                   - **ConcurrentSkipListMap** - Sorted concurrent map
                   
                   ### Code Example
                   ```java
                   // ConcurrentHashMap - preferred over synchronized HashMap
                   ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
                   
                   map.put("key", 1);
                   map.putIfAbsent("key", 2);  // Only if absent
                   
                   // Atomic compute operations
                   map.compute("key", (k, v) -> v == null ? 1 : v + 1);
                   map.computeIfAbsent("key", k -> expensiveCompute(k));
                   map.merge("key", 1, Integer::sum);  // Word count!
                   
                   // Safe iteration (snapshot)
                   map.forEach((k, v) -> System.out.println(k + ": " + v));
                   
                   // CopyOnWriteArrayList - for read-heavy, write-rare
                   CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
                   list.add("item");
                   
                   // Safe to iterate while modifying
                   for (String item : list) {
                       list.add("new");  // Won't throw ConcurrentModificationException
                   }
                   
                   // ConcurrentLinkedQueue - non-blocking queue
                   ConcurrentLinkedQueue<Task> queue = new ConcurrentLinkedQueue<>();
                   queue.offer(task);
                   Task t = queue.poll();  // Returns null if empty
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: ConcurrentHashMap",
               description = "Use ConcurrentHashMap for thread-safe word counting")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: CopyOnWriteArrayList",
               description = "Use CopyOnWriteArrayList for event listeners")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
