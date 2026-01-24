package com.concurrency.learning.concepts.producer_consumer;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/producer-consumer")
@Tag(name = "12. Producer/Consumer", description = "Learn classic producer-consumer patterns")
public class ProducerConsumerController {

    @Autowired
    private ProducerConsumerConceptExample conceptExample;

    @Autowired
    private ProducerConsumerExercise1 exercise1;

    @Autowired
    private ProducerConsumerExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Producer/Consumer Pattern",
               description = """
                   ## Producer/Consumer Pattern
                   
                   A classic pattern where producers add items to a shared buffer and consumers remove them.
                   
                   ### Key Components
                   - **Shared Buffer** - Usually a BlockingQueue
                   - **Producers** - Add items (block when full)
                   - **Consumers** - Remove items (block when empty)
                   - **Poison Pill** - Special item signaling shutdown
                   
                   ### Code Example
                   ```java
                   // Shared buffer
                   BlockingQueue<Task> queue = new ArrayBlockingQueue<>(100);
                   
                   // Poison pill for graceful shutdown
                   Task POISON = new Task("POISON");
                   
                   // Producer
                   class Producer implements Runnable {
                       public void run() {
                           try {
                               while (hasMoreWork()) {
                                   Task task = createTask();
                                   queue.put(task);  // Blocks if queue full
                               }
                               queue.put(POISON);  // Signal done
                           } catch (InterruptedException e) {
                               Thread.currentThread().interrupt();
                           }
                       }
                   }
                   
                   // Consumer
                   class Consumer implements Runnable {
                       public void run() {
                           try {
                               while (true) {
                                   Task task = queue.take();  // Blocks if empty
                                   if (task == POISON) {
                                       queue.put(POISON);  // Pass to next consumer
                                       break;
                                   }
                                   process(task);
                               }
                           } catch (InterruptedException e) {
                               Thread.currentThread().interrupt();
                           }
                       }
                   }
                   
                   // Start producers and consumers
                   ExecutorService executor = Executors.newFixedThreadPool(6);
                   executor.submit(new Producer());
                   executor.submit(new Producer());
                   for (int i = 0; i < 4; i++) {
                       executor.submit(new Consumer());
                   }
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: BlockingQueue Producer/Consumer",
               description = "Implement producer-consumer with BlockingQueue")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Multiple Producers/Consumers",
               description = "Implement with multiple producers and consumers")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
