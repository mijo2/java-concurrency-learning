package com.concurrency.learning.integrated;

import com.concurrency.learning.model.ExerciseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Integrated Exercises - Multi-concept problems that combine various concurrency patterns.
 */
@RestController
@RequestMapping("/api/integrated")
@Tag(name = "16. Integrated Exercises", description = "Complex multi-concept concurrency problems")
public class IntegratedExerciseController {

    @Autowired
    private IntegratedExercise1 exercise1;

    @Autowired
    private IntegratedExercise2 exercise2;

    @Autowired
    private IntegratedExercise3 exercise3;

    @GetMapping("/exercise1")
    @Operation(summary = "Integrated Exercise 1: Web Crawler",
               description = """
                   ## Web Crawler
                   
                   Build a concurrent web crawler combining multiple concepts.
                   
                   ### Concepts Used
                   - ExecutorService (thread pool)
                   - BlockingQueue (URL frontier)
                   - ConcurrentHashMap (visited URLs)
                   - AtomicInteger (statistics)
                   
                   ### Architecture
                   ```
                   [Seed URLs] --> [URL Frontier Queue]
                                         |
                        +----------------+----------------+
                        |                |                |
                   [Worker 1]       [Worker 2]       [Worker N]
                        |                |                |
                   [Fetch URL]     [Fetch URL]     [Fetch URL]
                        |                |                |
                   [Parse Links]   [Parse Links]   [Parse Links]
                        |                |                |
                        +----------------+----------------+
                                         |
                             [Add to Visited Set]
                             [Queue new URLs]
                   ```
                   """)
    public ResponseEntity<ExerciseResponse> exercise1() {
        return ResponseEntity.ok(exercise1.execute());
    }

    @GetMapping("/exercise2")
    @Operation(summary = "Integrated Exercise 2: Stock Trading System",
               description = """
                   ## Stock Trading System
                   
                   Implement a trading system with order matching.
                   
                   ### Concepts Used
                   - Producer/Consumer pattern
                   - ReentrantReadWriteLock (order book)
                   - AtomicLong (order IDs, statistics)
                   - ConcurrentHashMap (positions)
                   
                   ### Architecture
                   ```
                   [Order Producers] --> [Order Queue] --> [Matching Engine]
                                                                  |
                                              +-------------------+-------------------+
                                              |                                       |
                                       [Buy Order Book]                      [Sell Order Book]
                                              |                                       |
                                              +-------------------+-------------------+
                                                                  |
                                                           [Execute Trade]
                                                                  |
                                              [Update Positions] [Record Transaction]
                   ```
                   """)
    public ResponseEntity<ExerciseResponse> exercise2() {
        return ResponseEntity.ok(exercise2.execute());
    }

    @GetMapping("/exercise3")
    @Operation(summary = "Integrated Exercise 3: Async Data Pipeline",
               description = """
                   ## Async Data Pipeline
                   
                   Build an async ETL pipeline for data processing.
                   
                   ### Concepts Used
                   - CompletableFuture (async orchestration)
                   - Fork/Join (parallel processing)
                   - Virtual Threads (I/O operations)
                   - Concurrent collections (results aggregation)
                   
                   ### Pipeline Stages
                   ```
                   [Data Sources] --async--> [Extract Stage]
                                                   |
                                             CompletableFuture
                                                   |
                                            [Transform Stage]
                                                   |
                                   +---------------+---------------+
                                   |               |               |
                               [Fork 1]       [Fork 2]       [Fork N]
                                   |               |               |
                                   +---------------+---------------+
                                                   |
                                              [Join Results]
                                                   |
                                             [Load Stage]
                                                   |
                                            [Virtual Threads]
                                                   |
                                            [Write to Sinks]
                   ```
                   """)
    public ResponseEntity<ExerciseResponse> exercise3() {
        return ResponseEntity.ok(exercise3.execute());
    }
}
