package com.concurrency.learning.concepts.volatile_jmm;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/volatile")
@Tag(name = "03. Volatile & JMM", description = "Learn about volatile keyword and Java Memory Model visibility")
public class VolatileController {

    @Autowired
    private VolatileConceptExample conceptExample;

    @Autowired
    private VolatileExercise1 exercise1;

    @Autowired
    private VolatileExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Volatile & Java Memory Model",
               description = """
                   ## Volatile & Java Memory Model
                   
                   The Java Memory Model defines how threads interact through memory and when changes are visible.
                   
                   ### Key Concepts
                   - **Visibility** - Changes by one thread may not be visible to others without synchronization
                   - **volatile** - Guarantees visibility and prevents reordering
                   - **Happens-Before** - Ordering guarantee between operations
                   
                   ### Code Example
                   ```java
                   // Problem: Without volatile, loop may never exit
                   class UnsafeTask implements Runnable {
                       private boolean running = true;  // May be cached!
                       
                       public void run() {
                           while (running) {  // May read stale value
                               doWork();
                           }
                       }
                       
                       public void stop() {
                           running = false;  // Change may not be visible
                       }
                   }
                   
                   // Solution: Use volatile for visibility
                   class SafeTask implements Runnable {
                       private volatile boolean running = true;
                       
                       public void run() {
                           while (running) {  // Always reads latest value
                               doWork();
                           }
                       }
                       
                       public void stop() {
                           running = false;  // Immediately visible
                       }
                   }
                   
                   // Note: volatile does NOT make compound operations atomic
                   // count++ is NOT thread-safe even with volatile!
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: Stop Flag Pattern",
               description = "Use volatile for a thread-safe stop flag")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Double-Checked Locking",
               description = "Implement safe singleton with volatile")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
