package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: CHAINING AND COMBINING                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Combine multiple async operations                                ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Use thenCombine() to combine two independent async operations           ║
 * ║  2. Use thenCompose() for dependent/chained operations                       ║
 * ║                                                                               ║
 * ║  KEY DIFFERENCE:                                                              ║
 * ║  - thenCombine(): Two INDEPENDENT operations, combine when both complete    ║
 * ║  - thenCompose(): DEPENDENT operation, second needs result of first         ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class CompletableFutureExercise2 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Fetch user and order in parallel, then combine
     * 
     * Steps:
     * 1. Create userFuture = CompletableFuture.supplyAsync(() -> fetchUser(userId))
     * 2. Create orderFuture = CompletableFuture.supplyAsync(() -> fetchOrder(orderId))
     * 3. Use userFuture.thenCombine(orderFuture, (user, order) -> user + " placed " + order)
     * 4. Use join() to get result
     */
    public String combineUserAndOrder(int userId, int orderId) {
        // TODO: Implement using thenCombine()
        return null;
    }

    /**
     * TODO: Fetch user, then use result to fetch their orders
     * 
     * Steps:
     * 1. supplyAsync(() -> fetchUser(userId))
     * 2. .thenCompose(user -> supplyAsync(() -> fetchOrdersForUser(user)))
     * 3. .join()
     */
    public String chainedFetch(int userId) {
        // TODO: Implement using thenCompose()
        return null;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // Helper methods - you can use these
    private String fetchUser(int id) { return "User-" + id; }
    private String fetchOrder(int id) { return "Order-" + id; }
    private String fetchOrdersForUser(String user) { return user + "'s orders"; }

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement combineUserAndOrder() using thenCombine()
     * 2. Implement chainedFetch() using thenCompose()
     * 3. Uncomment the code below
     */
    public ExerciseResponse execute() {
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing both methods
        // ─────────────────────────────────────────────────────────────────────
        // String combinedResult = combineUserAndOrder(1, 100);
        // String chainedResult = chainedFetch(1);
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement combineUserAndOrder() using thenCombine() for independent futures, " +
            "and chainedFetch() using thenCompose() for dependent futures. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("combineResult", combinedResult);
        result.put("chainedResult", chainedResult);
        
        boolean combineOk = combinedResult != null && 
                           combinedResult.contains("User-1") && 
                           combinedResult.contains("Order-100");
        boolean chainOk = chainedResult != null && 
                         chainedResult.contains("User-1") && 
                         chainedResult.contains("orders");
        boolean success = combineOk && chainOk;
        
        return new ExerciseResponse(
            "CompletableFuture Exercise 2",
            "Combine multiple async operations with thenCombine and thenCompose",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! You understand both thenCombine() and thenCompose()!" 
                    : "Check your implementations. Combined: " + combinedResult + ", Chained: " + chainedResult,
            Arrays.asList("thenCombine", "thenCompose", "async combination", "async chaining")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1 (combine): var userFuture = CompletableFuture.supplyAsync(() -> fetchUser(userId));",
            "HINT 2 (combine): userFuture.thenCombine(orderFuture, (user, order) -> user + \" placed \" + order).join()",
            "HINT 3 (chained): supplyAsync(() -> fetchUser(userId)).thenCompose(user -> supplyAsync(() -> fetchOrdersForUser(user))).join()"
        );
    }

    private String getCodeTemplate() {
        return """
            public String combineUserAndOrder(int userId, int orderId) {
                var userFuture = CompletableFuture.supplyAsync(() -> fetchUser(userId));
                var orderFuture = CompletableFuture.supplyAsync(() -> fetchOrder(orderId));
                return userFuture.thenCombine(orderFuture, (user, order) -> user + " placed " + order).join();
            }
            
            public String chainedFetch(int userId) {
                return CompletableFuture
                    .supplyAsync(() -> fetchUser(userId))
                    .thenCompose(user -> CompletableFuture.supplyAsync(() -> fetchOrdersForUser(user)))
                    .join();
            }
            """;
    }
}
