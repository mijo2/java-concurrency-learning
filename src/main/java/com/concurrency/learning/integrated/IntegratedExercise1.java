package com.concurrency.learning.integrated;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             INTEGRATED EXERCISE 1: CONCURRENT WEB CRAWLER                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  CONCEPTS REQUIRED:                                                           ║
 * ║  - Thread Pools (ExecutorService)                                            ║
 * ║  - Blocking Queues (for URL queue)                                           ║
 * ║  - Concurrent Collections (for visited URLs)                                 ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Create BlockingQueue to store URLs to visit                               ║
 * ║  2. Create ConcurrentHashMap.newKeySet() for visited URLs                    ║
 * ║  3. Create ExecutorService with 4 threads                                     ║
 * ║  4. Implement crawl() to process URLs from queue                              ║
 * ║  5. Track results in ConcurrentHashMap                                        ║
 * ║                                                                               ║
 * ║  CONSTRAINTS:                                                                  ║
 * ║  - Maximum depth of 2 levels                                                   ║
 * ║  - Maximum 50 URLs total                                                       ║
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

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement the web crawler
     * 
     * Add these fields:
     * - BlockingQueue<CrawlTask> urlQueue = new LinkedBlockingQueue<>()
     * - Set<String> visitedUrls = ConcurrentHashMap.newKeySet()
     * - ConcurrentHashMap<String, List<String>> results = new ConcurrentHashMap<>()
     * - AtomicInteger crawledCount = new AtomicInteger(0)
     * - int maxDepth = 2
     * - int maxUrls = 50
     */
    public class WebCrawler {
        // TODO: Add the fields described above
        
        private final ConcurrentHashMap<String, List<String>> results = new ConcurrentHashMap<>();
        private final AtomicInteger crawledCount = new AtomicInteger(0);

        /**
         * TODO: Implement the crawl method
         * 
         * Algorithm:
         * 1. Add startUrl to urlQueue with depth 0
         * 2. Mark startUrl as visited
         * 3. Create worker threads that:
         *    - Poll from queue with timeout
         *    - Check depth and urlCount limits
         *    - Call fetchAndExtract(url)
         *    - Add new URLs to queue if not visited
         *    - Store results
         * 4. Wait for completion
         */
        public void crawl(String startUrl) {
            // TODO: Implement concurrent crawling
        }

        public ConcurrentHashMap<String, List<String>> getResults() {
            return results;
        }

        public int getCrawledCount() {
            return crawledCount.get();
        }

        // Simulates fetching a URL and returning child links
        private List<String> fetchAndExtract(String url) {
            try { Thread.sleep(10); } catch (InterruptedException e) {}
            crawledCount.incrementAndGet();
            List<String> links = List.of(url + "/link1", url + "/link2");
            results.put(url, links);
            return links;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Add BlockingQueue<CrawlTask> and Set<String> (ConcurrentHashMap.newKeySet()) to WebCrawler
     * 2. Create ExecutorService with fixed thread pool
     * 3. Implement crawl() to submit worker tasks
     * 4. Workers poll from queue, fetch URLs, add new links
     * 5. Uncomment the code below
     */
    public ExerciseResponse execute() {
        WebCrawler crawler = new WebCrawler();
        String startUrl = "http://example.com";
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing crawl()
        // ─────────────────────────────────────────────────────────────────────
        // crawler.crawl(startUrl);
        // try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Integrated Exercise 1: Implement crawl() with BlockingQueue for URLs, " +
            "ConcurrentHashMap.newKeySet() for visited URLs, ExecutorService for workers. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("startUrl", startUrl);
        result.put("urlsCrawled", crawler.getCrawledCount());
        result.put("resultsCount", crawler.getResults().size());
        
        boolean success = crawler.getCrawledCount() > 0 && crawler.getResults().size() > 0;
        
        return new ExerciseResponse(
            "Integrated Exercise 1",
            "Build a concurrent web crawler",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Web crawler is working!" 
                    : "Crawler not functioning. Check implementation.",
            Arrays.asList("ExecutorService", "BlockingQueue", "ConcurrentHashMap", "web crawler")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: BlockingQueue<CrawlTask> urlQueue = new LinkedBlockingQueue<>();",
            "HINT 2: Set<String> visitedUrls = ConcurrentHashMap.newKeySet();",
            "HINT 3: ExecutorService executor = Executors.newFixedThreadPool(4);",
            "HINT 4: Use urlQueue.offer(task) and urlQueue.poll(100, TimeUnit.MILLISECONDS)",
            "HINT 5: Check if (visitedUrls.add(url)) to atomically check and add"
        );
    }

    private String getCodeTemplate() {
        return """
            public void crawl(String startUrl) {
                BlockingQueue<CrawlTask> urlQueue = new LinkedBlockingQueue<>();
                Set<String> visitedUrls = ConcurrentHashMap.newKeySet();
                ExecutorService executor = Executors.newFixedThreadPool(4);
                
                visitedUrls.add(startUrl);
                urlQueue.offer(new CrawlTask(startUrl, 0));
                
                for (int i = 0; i < 4; i++) {
                    executor.submit(() -> {
                        while (true) {
                            try {
                                CrawlTask task = urlQueue.poll(200, TimeUnit.MILLISECONDS);
                                if (task == null) break;
                                if (task.depth >= 2 || crawledCount.get() >= 50) continue;
                                
                                List<String> links = fetchAndExtract(task.url);
                                for (String link : links) {
                                    if (visitedUrls.add(link)) {
                                        urlQueue.offer(new CrawlTask(link, task.depth + 1));
                                    }
                                }
                            } catch (InterruptedException e) { break; }
                        }
                    });
                }
                
                executor.shutdown();
                try { executor.awaitTermination(5, TimeUnit.SECONDS); }
                catch (InterruptedException e) {}
            }
            """;
    }
}
