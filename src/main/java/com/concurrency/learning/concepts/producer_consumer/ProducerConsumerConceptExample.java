package com.concurrency.learning.concepts.producer_consumer;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                       PRODUCER/CONSUMER PATTERN                              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  Producer/Consumer decouples data production from consumption:              ║
 * ║  - Producers add items to a shared buffer                                    ║
 * ║  - Consumers take items from the buffer                                      ║
 * ║  - Buffer manages synchronization and flow control                          ║
 * ║                                                                               ║
 * ║  ┌──────────┐     ┌──────────────┐     ┌──────────┐                        ║
 * ║  │ PRODUCER │ ──► │    BUFFER    │ ──► │ CONSUMER │                        ║
 * ║  │          │     │ (BlockingQ)  │     │          │                        ║
 * ║  └──────────┘     └──────────────┘     └──────────┘                        ║
 * ║       put()           wait/notify          take()                           ║
 * ║                                                                               ║
 * ║  IMPLEMENTATIONS:                                                             ║
 * ║  - wait/notify with synchronized (low-level)                                 ║
 * ║  - BlockingQueue (recommended)                                               ║
 * ║  - TransferQueue (direct handoff)                                            ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ProducerConsumerConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "Decouples producers from consumers for better scalability",
            "Buffer handles synchronization and backpressure",
            "BlockingQueue is the modern, preferred implementation",
            "Bounded queues provide natural flow control",
            "Poison pill pattern for graceful shutdown",
            "Can have multiple producers and/or consumers"
        );

        String codeExample = """
            // BLOCKINGQUEUE IMPLEMENTATION (Recommended)
            BlockingQueue<String> queue = new ArrayBlockingQueue<>(100);
            
            // PRODUCER
            Runnable producer = () -> {
                while (running) {
                    String item = produceItem();
                    queue.put(item);  // Blocks if full
                }
                queue.put(POISON_PILL);  // Signal shutdown
            };
            
            // CONSUMER
            Runnable consumer = () -> {
                while (true) {
                    String item = queue.take();  // Blocks if empty
                    if (item == POISON_PILL) break;
                    processItem(item);
                }
            };
            
            // MULTIPLE CONSUMERS
            ExecutorService executor = Executors.newFixedThreadPool(4);
            executor.submit(producer);
            for (int i = 0; i < 3; i++) {
                executor.submit(consumer);
            }
            
            // TRADITIONAL wait/notify (low-level, not recommended)
            class Buffer {
                private Queue<String> queue = new LinkedList<>();
                private int capacity;
                
                public synchronized void put(String item) throws InterruptedException {
                    while (queue.size() == capacity) {
                        wait();  // Wait until space available
                    }
                    queue.add(item);
                    notifyAll();  // Wake waiting consumers
                }
                
                public synchronized String take() throws InterruptedException {
                    while (queue.isEmpty()) {
                        wait();  // Wait until item available
                    }
                    String item = queue.poll();
                    notifyAll();  // Wake waiting producers
                    return item;
                }
            }
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Unbounded queue leading to memory exhaustion",
            "Not handling shutdown gracefully (threads hang)",
            "Using if instead of while with wait()",
            "notify() instead of notifyAll() with multiple consumers"
        );

        List<String> bestPractices = Arrays.asList(
            "Use BlockingQueue instead of wait/notify",
            "Use bounded queues for backpressure",
            "Use poison pill pattern for clean shutdown",
            "Consider LinkedTransferQueue for direct handoff scenarios"
        );

        return new ConceptResponse(
            "Producer/Consumer Pattern",
            "Decoupling production and consumption of data",
            keyPoints,
            codeExample,
            "Producer/Consumer enables asynchronous processing with flow control.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/producer-consumer/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
            List<String> log = Collections.synchronizedList(new ArrayList<>());
            int itemsToProduce = 10;
            CountDownLatch done = new CountDownLatch(2);
            
            // Producer
            Thread producer = new Thread(() -> {
                for (int i = 1; i <= itemsToProduce; i++) {
                    try {
                        queue.put(i);
                        log.add("Produced: " + i + " (queue size: " + queue.size() + ")");
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        break;
                    }
                }
                try { queue.put(-1); } catch (InterruptedException e) {} // Poison pill
                done.countDown();
            }, "Producer");
            
            // Consumer
            Thread consumer = new Thread(() -> {
                while (true) {
                    try {
                        Integer item = queue.take();
                        if (item == -1) break;  // Poison pill
                        log.add("Consumed: " + item);
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        break;
                    }
                }
                done.countDown();
            }, "Consumer");
            
            producer.start();
            consumer.start();
            done.await();
            
            result.put("items_produced", itemsToProduce);
            result.put("execution_log", log);
            result.put("lesson", "Producer blocks when queue is full (5 items)");
            result.put("success", true);
            
        } catch (InterruptedException e) {
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
}
