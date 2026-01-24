package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: CHAINING AND COMBINING                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Combine multiple async operations                                ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use thenCombine() to combine two independent async operations           ║
 * ║  2. Use thenCompose() for dependent operations                              ║
 * ║  3. Use allOf() to wait for multiple futures                                ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class CompletableFutureExercise2 {

    public String combineUserAndOrder(int userId, int orderId) {
        // TODO: Fetch user and order in parallel, then combine
        // CompletableFuture<String> userFuture = CompletableFuture.supplyAsync(() -> fetchUser(userId));
        // CompletableFuture<String> orderFuture = CompletableFuture.supplyAsync(() -> fetchOrder(orderId));
        // 
        // return userFuture
        //     .thenCombine(orderFuture, (user, order) -> user + " ordered " + order)
        //     .join();
        
        throw new NotImplementedException("Implement using thenCombine()");
    }

    public String chainedFetch(int userId) {
        // TODO: Fetch user, then use result to fetch their orders
        // return CompletableFuture
        //     .supplyAsync(() -> fetchUser(userId))
        //     .thenCompose(user -> CompletableFuture.supplyAsync(() -> fetchOrdersForUser(user)))
        //     .join();
        
        throw new NotImplementedException("Implement using thenCompose()");
    }

    private String fetchUser(int id) { return "User-" + id; }
    private String fetchOrder(int id) { return "Order-" + id; }
    private String fetchOrdersForUser(String user) { return user + "'s orders"; }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Use thenCombine() and thenCompose()."
        );
    }
}
