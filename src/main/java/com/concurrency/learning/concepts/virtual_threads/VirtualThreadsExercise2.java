package com.concurrency.learning.concepts.virtual_threads;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: VIRTUAL THREAD EXECUTOR                              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  ⚠️ REQUIRES JAVA 21+ - This exercise uses Virtual Thread Executor           ║
 * ║                                                                               ║
 * ║  OBJECTIVE: Use virtual thread executor for high-throughput I/O            ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Use Executors.newVirtualThreadPerTaskExecutor() (Java 21+)              ║
 * ║  2. Submit multiple I/O-bound tasks                                          ║
 * ║  3. Use try-with-resources for automatic shutdown                           ║
 * ║                                                                               ║
 * ║  NOTE: If using Java 17, use Executors.newCachedThreadPool() as fallback.   ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VirtualThreadsExercise2 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE (Requires Java 21+)
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Process URLs using virtual thread executor (Java 21+)
     * 
     * Steps:
     * 1. Create executor with Executors.newVirtualThreadPerTaskExecutor()
     *    (or newCachedThreadPool() for Java 17)
     * 2. Submit a Callable for each URL that calls fetchUrl()
     * 3. Collect all Future results
     * 4. Return list of results from Future.get()
     */
    public List<String> processUrls(List<String> urls) {
        List<String> results = new ArrayList<>();
        
        // TODO: Use ExecutorService to process URLs in parallel
        // Java 21+: Executors.newVirtualThreadPerTaskExecutor()
        // Java 17:  Executors.newCachedThreadPool()
        
        return results;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // Simulates fetching URL content
    private String fetchUrl(String url) {
        try { Thread.sleep(50); } catch (InterruptedException e) {}
        return "Content from " + url;
    }

    /**
     * TODO: Complete the execute method
     * 
     * For Java 21+:
     * 1. Use Executors.newVirtualThreadPerTaskExecutor()
     * 
     * For Java 17 (fallback):
     * 1. Use Executors.newCachedThreadPool()
     * 
     * 2. Submit Callables for each URL
     * 3. Collect Future results
     * 4. Shut down executor properly
     * 5. Uncomment the result code below
     */
    public ExerciseResponse execute() {
        List<String> urls = Arrays.asList(
            "http://example1.com",
            "http://example2.com",
            "http://example3.com",
            "http://example4.com",
            "http://example5.com"
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing processUrls()
        // ─────────────────────────────────────────────────────────────────────
        // List<String> results = processUrls(urls);
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement processUrls() - for Java 21+ use Executors.newVirtualThreadPerTaskExecutor(), " +
            "for Java 17 use Executors.newCachedThreadPool(). Submit Callables and collect results. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("urlCount", urls.size());
        result.put("resultsCount", results.size());
        result.put("results", results);
        result.put("note", "Java 21+ for virtual threads, Java 17 use cached pool");
        
        boolean success = results.size() == urls.size();
        
        return new ExerciseResponse(
            "Virtual Threads Exercise 2",
            "Use virtual thread executor (Java 21+) or cached pool (Java 17)",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "All URLs processed successfully!" 
                    : "Expected " + urls.size() + " results, got " + results.size(),
            Arrays.asList("newVirtualThreadPerTaskExecutor", "ExecutorService", "parallel I/O")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "JAVA 21+: try (var exec = Executors.newVirtualThreadPerTaskExecutor()) { ... }",
            "JAVA 17: ExecutorService exec = Executors.newCachedThreadPool();",
            "HINT: List<Future<String>> futures = new ArrayList<>();",
            "HINT: futures.add(executor.submit(() -> fetchUrl(url)));",
            "HINT: results.add(future.get());"
        );
    }

    private String getCodeTemplate() {
        return """
            // Java 21+ with Virtual Thread Executor:
            public List<String> processUrls(List<String> urls) {
                List<Future<String>> futures = new ArrayList<>();
                List<String> results = new ArrayList<>();
                
                try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                    for (String url : urls) {
                        futures.add(executor.submit(() -> fetchUrl(url)));
                    }
                    for (Future<String> f : futures) {
                        results.add(f.get());
                    }
                }
                return results;
            }
            
            // Java 17 fallback with Cached Thread Pool:
            public List<String> processUrls(List<String> urls) {
                List<Future<String>> futures = new ArrayList<>();
                List<String> results = new ArrayList<>();
                ExecutorService executor = Executors.newCachedThreadPool();
                
                try {
                    for (String url : urls) {
                        futures.add(executor.submit(() -> fetchUrl(url)));
                    }
                    for (Future<String> f : futures) {
                        results.add(f.get());
                    }
                } finally {
                    executor.shutdown();
                }
                return results;
            }
            """;
    }
}
