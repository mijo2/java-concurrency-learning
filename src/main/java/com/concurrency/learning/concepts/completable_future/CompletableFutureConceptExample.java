package com.concurrency.learning.concepts.completable_future;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    COMPLETABLEFUTURE PIPELINES                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  CompletableFuture is Java's promise/future implementation for async        ║
 * ║  programming. It supports chaining, combining, and error handling.          ║
 * ║                                                                               ║
 * ║  CREATION:                                                                    ║
 * ║  - supplyAsync(Supplier): Async with return value                           ║
 * ║  - runAsync(Runnable): Async without return value                           ║
 * ║                                                                               ║
 * ║  TRANSFORMATION (returns CompletableFuture):                                 ║
 * ║  - thenApply(Function): Transform result                                     ║
 * ║  - thenCompose(Function): Flat-map to another CompletableFuture             ║
 * ║  - thenCombine(CF, BiFunction): Combine two futures                         ║
 * ║                                                                               ║
 * ║  CONSUMPTION:                                                                 ║
 * ║  - thenAccept(Consumer): Consume result                                      ║
 * ║  - thenRun(Runnable): Run after completion                                  ║
 * ║                                                                               ║
 * ║  ERROR HANDLING:                                                              ║
 * ║  - exceptionally(Function): Handle exceptions                               ║
 * ║  - handle(BiFunction): Handle both result and exception                     ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class CompletableFutureConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "CompletableFuture enables non-blocking async programming",
            "supplyAsync() runs task in ForkJoinPool.commonPool() by default",
            "thenApply() transforms the result (like map)",
            "thenCompose() chains futures (like flatMap)",
            "thenCombine() combines two independent futures",
            "exceptionally() provides fallback for errors"
        );

        String codeExample = """
            // CREATION
            CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                return fetchDataFromAPI();
            });
            
            // TRANSFORMATION CHAIN
            CompletableFuture<Integer> result = future
                .thenApply(data -> parseData(data))     // Transform
                .thenApply(parsed -> process(parsed));  // Transform again
            
            // COMPOSITION (flatMap)
            CompletableFuture<User> userFuture = getUserId()
                .thenCompose(id -> fetchUser(id));  // Returns CompletableFuture
            
            // COMBINING TWO FUTURES
            CompletableFuture<String> combined = 
                CompletableFuture.supplyAsync(() -> "Hello")
                .thenCombine(
                    CompletableFuture.supplyAsync(() -> "World"),
                    (s1, s2) -> s1 + " " + s2
                );
            
            // WAITING FOR MULTIPLE
            CompletableFuture<Void> allOf = CompletableFuture.allOf(f1, f2, f3);
            CompletableFuture<Object> anyOf = CompletableFuture.anyOf(f1, f2, f3);
            
            // ERROR HANDLING
            future
                .thenApply(this::riskyOperation)
                .exceptionally(ex -> {
                    log.error("Failed", ex);
                    return defaultValue;
                });
            
            // HANDLE BOTH SUCCESS AND FAILURE
            future.handle((result, exception) -> {
                if (exception != null) {
                    return handleError(exception);
                }
                return processResult(result);
            });
            
            // GET RESULT (blocking)
            String value = future.get();                    // Blocks
            String value = future.get(5, TimeUnit.SECONDS); // With timeout
            String value = future.join();                   // Unchecked exception
            
            // ASYNC VARIANTS (run in different thread)
            future.thenApplyAsync(this::transform);
            future.thenApplyAsync(this::transform, customExecutor);
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Blocking with get() defeats the purpose of async",
            "Not handling exceptions (silently swallowed)",
            "Using thenApply when thenCompose is needed (nested futures)",
            "Forgetting that Async variants use different threads"
        );

        List<String> bestPractices = Arrays.asList(
            "Use thenCompose for chaining async operations",
            "Always handle exceptions with exceptionally or handle",
            "Use custom executor for blocking operations",
            "Avoid get() in production code - use callbacks instead"
        );

        return new ConceptResponse(
            "CompletableFuture Pipelines",
            "Building async workflows with CompletableFuture",
            keyPoints,
            codeExample,
            "CompletableFuture enables reactive-style async programming in Java.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/completable-future/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            // Demo: Async pipeline
            long startTime = System.currentTimeMillis();
            
            CompletableFuture<String> pipeline = CompletableFuture
                .supplyAsync(() -> {
                    sleep(100);
                    return "Data fetched";
                })
                .thenApply(data -> {
                    sleep(50);
                    return data + " -> Processed";
                })
                .thenApply(data -> {
                    return data + " -> Formatted";
                });
            
            String pipelineResult = pipeline.join();
            long pipelineTime = System.currentTimeMillis() - startTime;
            
            result.put("pipeline_result", pipelineResult);
            result.put("pipeline_time_ms", pipelineTime);
            
            // Demo: Combining futures
            startTime = System.currentTimeMillis();
            
            CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
                sleep(100);
                return "Result-1";
            });
            
            CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
                sleep(100);
                return "Result-2";
            });
            
            String combined = future1.thenCombine(future2, (r1, r2) -> r1 + " + " + r2).join();
            long combineTime = System.currentTimeMillis() - startTime;
            
            result.put("combined_result", combined);
            result.put("combine_time_ms", combineTime);
            result.put("lesson", "Two 100ms tasks completed in ~100ms (parallel), not 200ms");
            
            result.put("success", true);
            
        } catch (Exception e) {
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
    
    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
