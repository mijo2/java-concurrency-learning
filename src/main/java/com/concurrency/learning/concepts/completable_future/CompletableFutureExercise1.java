package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: BASIC ASYNC OPERATIONS                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Create and transform CompletableFutures                         ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use supplyAsync() to fetch user data asynchronously                     ║
 * ║  2. Use thenApply() to transform the data                                   ║
 * ║  3. Use join() to get the final result                                      ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class CompletableFutureExercise1 {

    public String fetchAndTransformUser(int userId) {
        // TODO: Create async pipeline
        // return CompletableFuture
        //     .supplyAsync(() -> fetchUser(userId))
        //     .thenApply(user -> user.toUpperCase())
        //     .thenApply(user -> "User: " + user)
        //     .join();
        
        throw new NotImplementedException("Implement using CompletableFuture.supplyAsync()");
    }

    private String fetchUser(int userId) {
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        return "user_" + userId;
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Use CompletableFuture.supplyAsync() and thenApply()."
        );
    }
}
