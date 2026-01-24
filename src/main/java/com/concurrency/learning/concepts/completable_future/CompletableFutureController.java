package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.model.ConceptResponse;
import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/completable-future")
@Tag(name = "09. CompletableFuture", description = "Learn about async programming pipelines")
public class CompletableFutureController {

    @Autowired
    private CompletableFutureConceptExample conceptExample;

    @Autowired
    private CompletableFutureExercise1 exercise1;

    @Autowired
    private CompletableFutureExercise2 exercise2;

    @Autowired
    private CompletableFutureExercise3 exercise3;

    @GetMapping("/concept")
    @Operation(summary = "Learn: CompletableFuture Pipelines",
               description = """
                   ## CompletableFuture Pipelines
                   
                   CompletableFuture enables non-blocking async programming with fluent API.
                   
                   ### Key Methods
                   - **supplyAsync** - Run async task with return value
                   - **thenApply** - Transform result
                   - **thenCompose** - Chain async operations
                   - **thenCombine** - Combine two futures
                   
                   ### Code Example
                   ```java
                   // Basic async computation
                   CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                       return fetchData();
                   });
                   
                   // Chain transformations (non-blocking)
                   CompletableFuture<Integer> pipeline = 
                       CompletableFuture.supplyAsync(() -> "Hello")
                           .thenApply(s -> s + " World")      // Transform
                           .thenApply(String::length);         // Transform again
                   
                   // Compose with another async operation
                   CompletableFuture<User> userFuture = 
                       CompletableFuture.supplyAsync(() -> getUserId())
                           .thenCompose(id -> fetchUserAsync(id));
                   
                   // Combine two independent futures
                   CompletableFuture<String> combined = 
                       userFuture.thenCombine(orderFuture, 
                           (user, order) -> user.getName() + ": " + order.getTotal());
                   
                   // Run multiple in parallel, wait for all
                   CompletableFuture<Void> all = CompletableFuture.allOf(
                       fetchUser(), fetchOrders(), fetchPreferences());
                   
                   // First completed wins
                   CompletableFuture<String> any = CompletableFuture.anyOf(
                       server1.fetch(), server2.fetch(), server3.fetch());
                   
                   // Error handling
                   future.exceptionally(ex -> "Default")
                         .handle((result, ex) -> ex != null ? "Error" : result);
                   ```
                   """)
    public ResponseEntity<ConceptResponse> learnConcept() {
        return ResponseEntity.ok(conceptExample.demonstrate());
    }

    @GetMapping("/exercise1")
    @Operation(summary = "Exercise 1: Basic Async Operations",
               description = "Create and chain CompletableFuture operations")
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Exercise 2: Chaining and Combining",
               description = "Use thenCompose and thenCombine for complex flows")
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }

    @GetMapping("/exercise3")
    @Operation(summary = "Exercise 3: Error Handling",
               description = "Handle exceptions in async pipelines")
    public ResponseEntity<ExerciseResponse> exercise3() {
        return ResponseEntity.ok(exercise3.execute());
    }
}
