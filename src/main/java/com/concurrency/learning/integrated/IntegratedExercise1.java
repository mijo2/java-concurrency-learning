package com.concurrency.learning.integrated;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             INTEGRATED EXERCISE 1: CONCURRENT WEB CRAWLER                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  CONCEPTS REQUIRED:                                                           ║
 * ║  - Thread Pools (ExecutorService)                                            ║
 * ║  - Blocking Queues (for URL queue)                                           ║
 * ║  - Concurrent Collections (for visited URLs)                                 ║
 * ║  - CompletableFuture (for async fetching)                                   ║
 * ║                                                                               ║
 * ║  OBJECTIVE: Build a concurrent URL crawler that:                            ║
 * ║  1. Uses a BlockingQueue to store URLs to visit                             ║
 * ║  2. Uses ConcurrentHashSet to track visited URLs                            ║
 * ║  3. Uses ExecutorService to process URLs in parallel                        ║
 * ║  4. Extracts and queues new URLs from each page                             ║
 * ║  5. Respects a maximum depth limit                                           ║
 * ║                                                                               ║
 * ║  RESTRICTIONS:                                                                ║
 * ║  - Maximum 10 concurrent fetches                                             ║
 * ║  - Maximum depth of 3 levels                                                  ║
 * ║  - Maximum 100 URLs total                                                     ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class IntegratedExercise1 {

    public static class CrawlTask {
        public final String url;
        public final int depth;

        public CrawlTask(String url, int depth) {
            this.url = url;
            this.depth = depth;
        }
    }

    /**
     * TODO: Implement the web crawler
     * 
     * Components needed:
     * 1. BlockingQueue<CrawlTask> urlQueue - URLs to crawl
     * 2. Set<String> visitedUrls - ConcurrentHashMap.newKeySet() for thread safety
     * 3. ExecutorService - Fixed thread pool with 10 threads
     * 4. ConcurrentHashMap<String, List<String>> results - crawl results
     */
    public class WebCrawler {
        // private final BlockingQueue<CrawlTask> urlQueue = new LinkedBlockingQueue<>();
        // private final Set<String> visitedUrls = ConcurrentHashMap.newKeySet();
        // private final ConcurrentHashMap<String, List<String>> results = new ConcurrentHashMap<>();
        // private final ExecutorService executor = Executors.newFixedThreadPool(10);
        // private final int maxDepth = 3;
        // private final int maxUrls = 100;

        public void crawl(String startUrl) {
            // TODO: Implement
            // 1. Add startUrl to queue with depth 0
            // 2. Submit worker tasks to executor
            // 3. Each worker takes URL from queue, fetches, extracts links
            // 4. Add new URLs to queue if not visited and under depth limit
            // 5. Shutdown when queue is empty and no active tasks
            
            throw new NotImplementedException(
                "Implement concurrent web crawler using ExecutorService, BlockingQueue, and ConcurrentHashMap"
            );
        }

        public void shutdown() {
            // executor.shutdown();
        }

        // Simulates fetching a URL and returning child links
        private List<String> fetchAndExtract(String url) {
            try { Thread.sleep(100); } catch (InterruptedException e) {}
            // Simulate found links
            return List.of(url + "/page1", url + "/page2");
        }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Integrated Exercise 1 not implemented. Build a concurrent web crawler " +
            "using ExecutorService, BlockingQueue, and ConcurrentHashMap."
        );
    }
}
