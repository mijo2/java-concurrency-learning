package com.concurrency.learning.concepts.producer_consumer;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: BLOCKINGQUEUE PRODUCER/CONSUMER                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement producer/consumer using BlockingQueue                 ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Create an ArrayBlockingQueue with capacity 10                            ║
 * ║  2. Create producer Runnable that puts items                                  ║
 * ║  3. Create consumer Runnable that takes items                                 ║
 * ║  4. Use poison pill (-1) for shutdown signal                                 ║
 * ║                                                                               ║
 * ║  KEY CONCEPT: BlockingQueue handles all synchronization automatically!       ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ProducerConsumerExercise1 {

    private int itemsProduced = 0;
    private int itemsConsumed = 0;

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement producer/consumer pattern using BlockingQueue
     * 
     * Steps:
     * 1. Create: BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
     * 2. Create producer thread that:
     *    - Loops itemCount times
     *    - Calls queue.put(item) for each item
     *    - Puts -1 (poison pill) at the end
     *    - Increments itemsProduced for each item
     * 3. Create consumer thread that:
     *    - Loops taking items with queue.take()
     *    - Breaks when item == -1 (poison pill)
     *    - Increments itemsConsumed for each valid item
     * 4. Start both threads and join() them
     */
    public void runProducerConsumer(int itemCount) throws InterruptedException {
        itemsProduced = 0;
        itemsConsumed = 0;
        
        // TODO: Create ArrayBlockingQueue<Integer> with capacity 10
        
        // TODO: Create and start producer thread
        
        // TODO: Create and start consumer thread
        
        // TODO: Join both threads
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Create ArrayBlockingQueue<Integer> with capacity 10
     * 2. Create producer thread that puts items and poison pill (-1)
     * 3. Create consumer thread that takes items until poison pill
     * 4. Join both threads
     * 5. Uncomment the result code below
     */
    public ExerciseResponse execute() {
        int itemCount = 20;
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing runProducerConsumer()
        // ─────────────────────────────────────────────────────────────────────
        // try {
        //     runProducerConsumer(itemCount);
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Implement runProducerConsumer() with BlockingQueue, " +
            "producer puts items and poison pill (-1), consumer takes until poison pill. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("itemsRequested", itemCount);
        result.put("itemsProduced", itemsProduced);
        result.put("itemsConsumed", itemsConsumed);
        
        boolean success = itemsProduced == itemCount && itemsConsumed == itemCount;
        
        return new ExerciseResponse(
            "Producer/Consumer Exercise 1",
            "Implement producer/consumer pattern with BlockingQueue",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Producer/consumer works correctly!" 
                    : "Mismatch: produced=" + itemsProduced + ", consumed=" + itemsConsumed,
            Arrays.asList("BlockingQueue", "put", "take", "poison pill")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);",
            "HINT 2: Producer: for (...) { queue.put(i); itemsProduced++; } queue.put(-1);",
            "HINT 3: Consumer: while (true) { int item = queue.take(); if (item == -1) break; itemsConsumed++; }",
            "HINT 4: Start threads with .start() and wait with .join()"
        );
    }

    private String getCodeTemplate() {
        return """
            public void runProducerConsumer(int itemCount) throws InterruptedException {
                BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
                
                Thread producer = new Thread(() -> {
                    try {
                        for (int i = 0; i < itemCount; i++) {
                            queue.put(i);
                            itemsProduced++;
                        }
                        queue.put(-1);  // poison pill
                    } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                });
                
                Thread consumer = new Thread(() -> {
                    try {
                        while (true) {
                            int item = queue.take();
                            if (item == -1) break;
                            itemsConsumed++;
                        }
                    } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                });
                
                producer.start();
                consumer.start();
                producer.join();
                consumer.join();
            }
            """;
    }

    public int getItemsProduced() { return itemsProduced; }
    public int getItemsConsumed() { return itemsConsumed; }
}
