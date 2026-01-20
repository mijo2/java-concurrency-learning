package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 3: ERROR HANDLING                                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Handle errors in async pipelines                                ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use exceptionally() to provide fallback values                          ║
 * ║  2. Use handle() for both success and error cases                           ║
 * ║  3. Recover from failures gracefully                                        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class CompletableFutureExercise3 {

    public String fetchWithFallback(int id) {
        // TODO: Implement with exceptionally() for error recovery
        // return CompletableFuture
        //     .supplyAsync(() -> riskyFetch(id))
        //     .exceptionally(ex -> "default-value")
        //     .join();
        
        throw new NotImplementedException("Implement using exceptionally()");
    }

    public String fetchWithHandle(int id) {
        // TODO: Implement with handle() for both cases
        // return CompletableFuture
        //     .supplyAsync(() -> riskyFetch(id))
        //     .handle((result, exception) -> {
        //         if (exception != null) {
        //             return "Error: " + exception.getMessage();
        //         }
        //         return "Success: " + result;
        //     })
        //     .join();
        
        throw new NotImplementedException("Implement using handle()");
    }

    private String riskyFetch(int id) {
        if (id < 0) throw new RuntimeException("Invalid ID");
        return "Data-" + id;
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 3 not implemented. Use exceptionally() and handle() for error recovery."
        );
    }
}
