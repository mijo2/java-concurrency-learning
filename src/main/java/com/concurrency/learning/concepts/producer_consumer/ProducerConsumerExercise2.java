package com.concurrency.learning.concepts.producer_consumer;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: MULTIPLE PRODUCERS AND CONSUMERS                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╗
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement multi-producer multi-consumer pattern                 ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create multiple producer threads                                         ║
 * ║  2. Create multiple consumer threads                                         ║
 * ║  3. Use ExecutorService for thread management                               ║
 * ║  4. Handle shutdown with multiple poison pills                              ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ProducerConsumerExercise2 {

    private final List<String> processedItems = Collections.synchronizedList(new ArrayList<>());

    public void runMultiProducerConsumer(int numProducers, int numConsumers, int itemsPerProducer) {
        // TODO: Implement with ExecutorService
        // BlockingQueue<String> queue = new ArrayBlockingQueue<>(100);
        // ExecutorService executor = Executors.newFixedThreadPool(numProducers + numConsumers);
        // 
        // Create producer tasks
        // Create consumer tasks
        // Send poison pills (one per consumer)
        // Shutdown executor
        
        throw new NotImplementedException("Implement multi-producer multi-consumer");
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Implement with multiple producers and consumers."
        );
    }

    public List<String> getProcessedItems() { return processedItems; }
}
