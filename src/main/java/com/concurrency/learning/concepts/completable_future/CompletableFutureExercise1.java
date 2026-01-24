package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: BASIC ASYNC OPERATIONS                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Create and transform CompletableFutures                         ║
 * ║                                                                               ║
 * ║  YOUR TASK: Implement fetchAndTransformUser() method                         ║
 * ║  1. Use supplyAsync() to call fetchUser() asynchronously                    ║
 * ║  2. Use thenApply() to transform to uppercase                               ║
 * ║  3. Use thenApply() again to add "User: " prefix                            ║
 * ║  4. Use join() to get the final result                                      ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class CompletableFutureExercise1 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create an async pipeline to fetch and transform user
     * 
     * Steps:
     * 1. CompletableFuture.supplyAsync(() -> fetchUser(userId))
     * 2. .thenApply(user -> user.toUpperCase())
     * 3. .thenApply(user -> "User: " + user)
     * 4. .join()
     */
    public String fetchAndTransformUser(int userId) {
        // TODO: Return result of async pipeline
        // Use: CompletableFuture.supplyAsync(...).thenApply(...).join()
        return null;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    private String fetchUser(int userId) {
        try { Thread.sleep(50); } catch (InterruptedException e) {}
        return "user_" + userId;
    }

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement fetchAndTransformUser() using CompletableFuture
     * 2. Use supplyAsync() -> thenApply() -> thenApply() -> join()
     * 3. Uncomment the code below
     */
    public ExerciseResponse execute() {
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing fetchAndTransformUser()
        // ─────────────────────────────────────────────────────────────────────
        // String result = fetchAndTransformUser(42);
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Implement fetchAndTransformUser() using " +
            "supplyAsync() -> thenApply() -> thenApply() -> join(). " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("userId", 42);
        resultMap.put("result", result);
        
        boolean hasUpperCase = result.contains("USER_42");
        boolean hasPrefix = result.startsWith("User:");
        boolean success = hasUpperCase && hasPrefix;
        
        return new ExerciseResponse(
            "CompletableFuture Exercise 1",
            "Create async pipeline with supplyAsync and thenApply",
            "BEGINNER",
            getHints(),
            getCodeTemplate(),
            resultMap,
            success,
            success ? "Excellent! You've created an async pipeline!" 
                    : "Result should be 'User: USER_42'. Got: " + result,
            Arrays.asList("supplyAsync", "thenApply", "join", "async pipeline")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Start with CompletableFuture.supplyAsync(() -> fetchUser(userId))",
            "HINT 2: Chain .thenApply(user -> user.toUpperCase())",
            "HINT 3: Chain .thenApply(user -> \"User: \" + user)",
            "HINT 4: End with .join() to get the result"
        );
    }

    private String getCodeTemplate() {
        return """
            public String fetchAndTransformUser(int userId) {
                return CompletableFuture
                    .supplyAsync(() -> fetchUser(userId))
                    .thenApply(user -> user.toUpperCase())
                    .thenApply(user -> "User: " + user)
                    .join();
            }
            """;
    }
}
