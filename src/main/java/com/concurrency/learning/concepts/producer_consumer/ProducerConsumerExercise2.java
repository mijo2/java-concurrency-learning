package com.concurrency.learning.concepts.producer_consumer;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: MULTIPLE PRODUCERS AND CONSUMERS                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement multi-producer multi-consumer pattern                 ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Create BlockingQueue for communication                                    ║
 * ║  2. Create multiple producer threads                                          ║
 * ║  3. Create multiple consumer threads                                          ║
 * ║  4. Send one poison pill per consumer for graceful shutdown                  ║
 * ║                                                                               ║
 * ║  CHALLENGE: Ensure all consumers receive exactly one poison pill!            ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ProducerConsumerExercise2 {

    private final List<String> processedItems = Collections.synchronizedList(new ArrayList<>());
    private static final String POISON_PILL = "STOP";

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement multi-producer multi-consumer pattern
     * 
     * Steps:
     * 1. Create: BlockingQueue<String> queue = new LinkedBlockingQueue<>();
     * 2. Create numProducers producer threads, each producing itemsPerProducer items
     * 3. Create numConsumers consumer threads, each consuming until poison pill
     * 4. After all producers finish, send numConsumers poison pills
     * 5. Wait for all threads to complete
     */
    public void runMultiProducerConsumer(int numProducers, int numConsumers, int itemsPerProducer) 
            throws InterruptedException {
        processedItems.clear();
        
        // TODO: Create BlockingQueue<String>
        
        // TODO: Create and start producer threads
        
        // TODO: Create and start consumer threads
        
        // TODO: Wait for producers, then send poison pills, then wait for consumers
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Create LinkedBlockingQueue<String> for communication
     * 2. Create numProducers producer threads
     * 3. Create numConsumers consumer threads
     * 4. Send one POISON_PILL ("STOP") per consumer for graceful shutdown
     * 5. Uncomment the result code below
     */
    public ExerciseResponse execute() {
        int numProducers = 2;
        int numConsumers = 3;
        int itemsPerProducer = 10;
        int expectedItems = numProducers * itemsPerProducer;
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing runMultiProducerConsumer()
        // ─────────────────────────────────────────────────────────────────────
        // try {
        //     runMultiProducerConsumer(numProducers, numConsumers, itemsPerProducer);
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement runMultiProducerConsumer() with BlockingQueue, " +
            "multiple producer threads, multiple consumer threads, and poison pills for shutdown. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("numProducers", numProducers);
        result.put("numConsumers", numConsumers);
        result.put("itemsPerProducer", itemsPerProducer);
        result.put("totalExpected", expectedItems);
        result.put("totalProcessed", processedItems.size());
        
        boolean success = processedItems.size() == expectedItems;
        
        return new ExerciseResponse(
            "Producer/Consumer Exercise 2",
            "Implement multi-producer multi-consumer pattern",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Multi-producer/consumer works correctly!" 
                    : "Expected " + expectedItems + " items, got " + processedItems.size(),
            Arrays.asList("multiple producers", "multiple consumers", "poison pill", "graceful shutdown")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Use LinkedBlockingQueue<String> for unbounded queue",
            "HINT 2: Track producer threads in a List to join them later",
            "HINT 3: After all producers done, put POISON_PILL for each consumer",
            "HINT 4: Consumer: while (true) { String item = queue.take(); if (item.equals(POISON_PILL)) break; }"
        );
    }

    private String getCodeTemplate() {
        return """
            public void runMultiProducerConsumer(...) throws InterruptedException {
                BlockingQueue<String> queue = new LinkedBlockingQueue<>();
                List<Thread> producers = new ArrayList<>();
                List<Thread> consumers = new ArrayList<>();
                
                // Start producers
                for (int p = 0; p < numProducers; p++) {
                    int producerId = p;
                    Thread producer = new Thread(() -> {
                        for (int i = 0; i < itemsPerProducer; i++) {
                            queue.put("P" + producerId + "-Item" + i);
                        }
                    });
                    producers.add(producer);
                    producer.start();
                }
                
                // Start consumers
                for (int c = 0; c < numConsumers; c++) {
                    Thread consumer = new Thread(() -> {
                        while (true) {
                            String item = queue.take();
                            if (item.equals(POISON_PILL)) break;
                            processedItems.add(item);
                        }
                    });
                    consumers.add(consumer);
                    consumer.start();
                }
                
                // Wait for producers, then send poison pills
                for (Thread p : producers) p.join();
                for (int i = 0; i < numConsumers; i++) queue.put(POISON_PILL);
                for (Thread c : consumers) c.join();
            }
            """;
    }

    public List<String> getProcessedItems() { return processedItems; }
}
