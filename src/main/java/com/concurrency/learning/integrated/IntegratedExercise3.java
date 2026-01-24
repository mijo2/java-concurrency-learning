package com.concurrency.learning.integrated;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             INTEGRATED EXERCISE 3: ASYNC DATA PIPELINE                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  CONCEPTS REQUIRED:                                                           ║
 * ║  - CompletableFuture (async operations and chaining)                         ║
 * ║  - Parallel Streams (parallel processing)                                    ║
 * ║  - Concurrent Collections (result aggregation)                               ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Implement fetchFromSources() using CompletableFuture                     ║
 * ║  2. Implement transformParallel() using parallel streams                     ║
 * ║  3. Implement aggregate() using ConcurrentHashMap                            ║
 * ║  4. Chain them together in runPipeline()                                      ║
 * ║                                                                               ║
 * ║  PIPELINE: [Fetch] → [Transform] → [Aggregate]                               ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class IntegratedExercise3 {

    public record DataItem(String id, String source, Map<String, Object> data) {}

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class AsyncDataPipeline {

        /**
         * TODO: Fetch data from multiple sources using CompletableFuture
         * 
         * Steps:
         * 1. Create a list of CompletableFutures, one per source
         * 2. Use supplyAsync(() -> fetchData(url))
         * 3. Use CompletableFuture.allOf() to wait for all
         * 4. Collect results into a list
         */
        public List<DataItem> fetchFromSources(List<String> sourceUrls) {
            // TODO: Use CompletableFuture to fetch from all sources in parallel
            return new ArrayList<>();
        }

        /**
         * TODO: Transform data in parallel using parallel streams
         * 
         * Use items.parallelStream() to process in parallel
         * Transform: add "transformed" to the data map
         */
        public List<DataItem> transformParallel(List<DataItem> items) {
            // TODO: Use parallelStream() to transform items
            return items;
        }

        /**
         * TODO: Aggregate items by source into ConcurrentHashMap
         * 
         * Group items by their source field
         * Use ConcurrentHashMap and computeIfAbsent
         */
        public Map<String, List<DataItem>> aggregate(List<DataItem> items) {
            // TODO: Group items by source using ConcurrentHashMap
            return new ConcurrentHashMap<>();
        }

        /**
         * TODO: Run the complete pipeline
         * 
         * Chain: fetchFromSources → transformParallel → aggregate
         */
        public Map<String, List<DataItem>> runPipeline(List<String> sources) {
            // TODO: Chain the pipeline stages together
            return Collections.emptyMap();
        }

        // Helper: Simulates fetching data from a URL
        private DataItem fetchData(String url) {
            try { Thread.sleep(20); } catch (InterruptedException e) {}
            return new DataItem(
                UUID.randomUUID().toString(), 
                url, 
                new HashMap<>(Map.of("raw", "data from " + url))
            );
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement fetchFromSources() using CompletableFuture.supplyAsync()
     * 2. Implement transformParallel() using parallelStream()
     * 3. Implement aggregate() using ConcurrentHashMap.computeIfAbsent()
     * 4. Implement runPipeline() to chain all stages
     * 5. Uncomment the code below
     */
    public ExerciseResponse execute() {
        AsyncDataPipeline pipeline = new AsyncDataPipeline();
        List<String> sources = Arrays.asList(
            "http://source1.com",
            "http://source2.com",
            "http://source3.com",
            "http://source1.com"  // Duplicate source
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing pipeline stages
        // ─────────────────────────────────────────────────────────────────────
        // Map<String, List<DataItem>> results = pipeline.runPipeline(sources);
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Integrated Exercise 3: Implement fetchFromSources() with CompletableFuture, " +
            "transformParallel() with parallelStream(), aggregate() with ConcurrentHashMap, " +
            "and runPipeline() to chain them. Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("sourceCount", sources.size());
        result.put("uniqueSources", results.size());
        result.put("totalItems", results.values().stream().mapToInt(List::size).sum());
        
        boolean success = results.size() >= 2 && 
                         results.values().stream().mapToInt(List::size).sum() >= sources.size();
        
        return new ExerciseResponse(
            "Integrated Exercise 3",
            "Build an async data pipeline with CompletableFuture",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Data pipeline is working correctly!" 
                    : "Pipeline incomplete. Check all stages are implemented.",
            Arrays.asList("CompletableFuture", "parallelStream", "ConcurrentHashMap", "pipeline")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: List<CompletableFuture<DataItem>> futures = urls.stream().map(url -> CompletableFuture.supplyAsync(() -> fetchData(url))).toList();",
            "HINT 2: CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();",
            "HINT 3: items.parallelStream().map(item -> transform(item)).toList();",
            "HINT 4: map.computeIfAbsent(item.source(), k -> new CopyOnWriteArrayList<>()).add(item);"
        );
    }

    private String getCodeTemplate() {
        return """
            public List<DataItem> fetchFromSources(List<String> urls) {
                List<CompletableFuture<DataItem>> futures = urls.stream()
                    .map(url -> CompletableFuture.supplyAsync(() -> fetchData(url)))
                    .toList();
                
                CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();
                
                return futures.stream().map(CompletableFuture::join).toList();
            }
            
            public List<DataItem> transformParallel(List<DataItem> items) {
                return items.parallelStream()
                    .map(item -> new DataItem(item.id(), item.source(), 
                        new HashMap<>(item.data()) {{ put("transformed", true); }}))
                    .toList();
            }
            
            public Map<String, List<DataItem>> aggregate(List<DataItem> items) {
                ConcurrentHashMap<String, List<DataItem>> map = new ConcurrentHashMap<>();
                items.forEach(item -> 
                    map.computeIfAbsent(item.source(), k -> new CopyOnWriteArrayList<>()).add(item)
                );
                return map;
            }
            
            public Map<String, List<DataItem>> runPipeline(List<String> sources) {
                List<DataItem> fetched = fetchFromSources(sources);
                List<DataItem> transformed = transformParallel(fetched);
                return aggregate(transformed);
            }
            """;
    }
}
