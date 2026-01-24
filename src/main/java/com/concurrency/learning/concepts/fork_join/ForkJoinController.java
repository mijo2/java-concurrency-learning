package com.concurrency.learning.concepts.fork_join;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fork-join")
@Tag(name = "10. Fork/Join", description = "Learn about parallel divide-and-conquer")
public class ForkJoinController {

    @Autowired
    private ForkJoinConceptExample conceptExample;

    @Autowired
    private ForkJoinExercise1 exercise1;

    @Autowired
    private ForkJoinExercise2 exercise2;

    @GetMapping("/concept")
    @Operation(summary = "Learn: Fork/Join Framework",
               description = """
                   ## Fork/Join Framework
                   
                   Fork/Join implements efficient parallel divide-and-conquer algorithms using work-stealing.
                   
                   ### Key Classes
                   - **ForkJoinPool** - Executor for ForkJoinTasks
                   - **RecursiveTask<V>** - Returns a result
                   - **RecursiveAction** - No result (void)
                   
                   ### Code Example
                   ```java
                   // RecursiveTask - returns a value
                   class SumTask extends RecursiveTask<Long> {
                       private final long[] array;
                       private final int start, end;
                       private static final int THRESHOLD = 1000;
                       
                       SumTask(long[] array, int start, int end) {
                           this.array = array;
                           this.start = start;
                           this.end = end;
                       }
                       
                       @Override
                       protected Long compute() {
                           if (end - start <= THRESHOLD) {
                               // Base case: compute directly
                               long sum = 0;
                               for (int i = start; i < end; i++) {
                                   sum += array[i];
                               }
                               return sum;
                           }
                           
                           // Recursive case: fork subtasks
                           int mid = (start + end) / 2;
                           SumTask left = new SumTask(array, start, mid);
                           SumTask right = new SumTask(array, mid, end);
                           
                           left.fork();           // Execute async
                           Long rightResult = right.compute();  // Compute in current
                           Long leftResult = left.join();       // Wait for fork
                           
                           return leftResult + rightResult;
                       }
                   }
                   
                   // Usage
                   ForkJoinPool pool = ForkJoinPool.commonPool();
                   long sum = pool.invoke(new SumTask(array, 0, array.length));
                   
                   // Or use parallel streams (built on Fork/Join)
                   long sum = Arrays.stream(array).parallel().sum();
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: RecursiveTask for Sum",
               description = "Implement parallel array sum using RecursiveTask")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: RecursiveAction for Processing",
               description = "Implement parallel array processing using RecursiveAction")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }
}
