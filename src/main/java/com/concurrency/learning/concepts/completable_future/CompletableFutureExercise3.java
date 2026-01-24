package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 3: ERROR HANDLING                                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Handle errors in async pipelines                                ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Use exceptionally() to provide fallback values on error                  ║
 * ║  2. Use handle() to process both success and error cases                    ║
 * ║                                                                               ║
 * ║  KEY DIFFERENCE:                                                              ║
 * ║  - exceptionally(): Only called on error, provides fallback                  ║
 * ║  - handle(): Called always, receives (result, exception), one will be null  ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class CompletableFutureExercise3 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement with exceptionally() for error recovery
     * 
     * Steps:
     * 1. supplyAsync(() -> riskyFetch(id))
     * 2. .exceptionally(ex -> "Fallback-" + id)  // Called only if error occurs
     * 3. .join()
     */
    public String fetchWithFallback(int id) {
        // TODO: Use exceptionally() for error recovery
        return null;
    }

    /**
     * TODO: Implement with handle() for both success and error cases
     * 
     * Steps:
     * 1. supplyAsync(() -> riskyFetch(id))
     * 2. .handle((result, ex) -> {
     *        if (ex != null) return "Error: " + ex.getMessage();
     *        return "Success: " + result;
     *    })
     * 3. .join()
     */
    public String fetchWithHandle(int id) {
        // TODO: Use handle() for success and error cases
        return null;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // Helper method - throws exception for negative IDs
    private String riskyFetch(int id) {
        if (id < 0) throw new RuntimeException("Invalid ID: " + id);
        return "Data-" + id;
    }

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement fetchWithFallback() using exceptionally()
     * 2. Implement fetchWithHandle() using handle()
     * 3. Uncomment the code below
     */
    public ExerciseResponse execute() {
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing fetchWithFallback() and fetchWithHandle()
        // ─────────────────────────────────────────────────────────────────────
        // String validFallback = fetchWithFallback(1);
        // String validHandle = fetchWithHandle(1);
        // String errorFallback = fetchWithFallback(-1);
        // String errorHandle = fetchWithHandle(-1);
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 3: Implement fetchWithFallback() using exceptionally() for error recovery, " +
            "and fetchWithHandle() using handle() for both success and error cases. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("validFallback", validFallback);
        result.put("validHandle", validHandle);
        result.put("errorFallback", errorFallback);
        result.put("errorHandle", errorHandle);
        
        boolean fallbackOk = validFallback != null && validFallback.contains("Data-1") &&
                            errorFallback != null && errorFallback.contains("Fallback");
        boolean handleOk = validHandle != null && validHandle.contains("Success") &&
                          errorHandle != null && errorHandle.contains("Error");
        boolean success = fallbackOk && handleOk;
        
        return new ExerciseResponse(
            "CompletableFuture Exercise 3",
            "Handle errors with exceptionally() and handle()",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! You understand async error handling!" 
                    : "Check error handling. Valid should return data, invalid should return fallback/error.",
            Arrays.asList("exceptionally", "handle", "error recovery", "fallback values")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: .exceptionally(ex -> \"Fallback-\" + id) - only called on error",
            "HINT 2: .handle((result, ex) -> { ... }) - always called",
            "HINT 3: In handle(), check: if (ex != null) to detect errors",
            "HINT 4: In handle(), result is the value when no error; ex is the exception when error"
        );
    }

    private String getCodeTemplate() {
        return """
            public String fetchWithFallback(int id) {
                return CompletableFuture
                    .supplyAsync(() -> riskyFetch(id))
                    .exceptionally(ex -> "Fallback-" + id)
                    .join();
            }
            
            public String fetchWithHandle(int id) {
                return CompletableFuture
                    .supplyAsync(() -> riskyFetch(id))
                    .handle((result, ex) -> {
                        if (ex != null) return "Error: " + ex.getCause().getMessage();
                        return "Success: " + result;
                    })
                    .join();
            }
            """;
    }
}
