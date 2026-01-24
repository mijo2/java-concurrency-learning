package com.concurrency.learning.concepts.blocking_queues;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                           BLOCKING QUEUES                                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  BlockingQueue is a Queue that blocks when:                                  ║
 * ║  - take() is called on empty queue (waits for element)                      ║
 * ║  - put() is called on full queue (waits for space)                         ║
 * ║                                                                               ║
 * ║  IMPLEMENTATIONS:                                                             ║
 * ║  ┌──────────────────────────┬───────────────────────────────────────────────┐║
 * ║  │ ArrayBlockingQueue       │ Bounded, array-backed, FIFO                   │║
 * ║  │ LinkedBlockingQueue      │ Optionally bounded, linked nodes, FIFO        │║
 * ║  │ PriorityBlockingQueue    │ Unbounded, priority-ordered                   │║
 * ║  │ DelayQueue               │ Unbounded, elements available after delay     │║
 * ║  │ SynchronousQueue         │ Zero capacity, direct handoff                  │║
 * ║  │ LinkedTransferQueue      │ Transfer with optional blocking               │║
 * ║  └──────────────────────────┴───────────────────────────────────────────────┘║
 * ║                                                                               ║
 * ║  OPERATIONS:                                                                  ║
 * ║  ┌────────────┬────────────┬────────────┬────────────┬─────────────────────┐ ║
 * ║  │ Throws     │ Returns    │ Blocks     │ Times Out  │ Operation           │ ║
 * ║  ├────────────┼────────────┼────────────┼────────────┼─────────────────────┤ ║
 * ║  │ add(e)     │ offer(e)   │ put(e)     │ offer(e,t) │ Insert              │ ║
 * ║  │ remove()   │ poll()     │ take()     │ poll(t)    │ Remove              │ ║
 * ║  │ element()  │ peek()     │ N/A        │ N/A        │ Examine             │ ║
 * ║  └────────────┴────────────┴────────────┴────────────┴─────────────────────┘ ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class BlockingQueuesConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "BlockingQueue provides thread-safe queue operations with blocking",
            "put() blocks when queue is full; take() blocks when queue is empty",
            "ArrayBlockingQueue is bounded with fixed capacity",
            "LinkedBlockingQueue is optionally bounded (default: Integer.MAX_VALUE)",
            "PriorityBlockingQueue orders elements by priority, not FIFO",
            "SynchronousQueue has zero capacity - direct handoff between threads"
        );

        String codeExample = """
            // ARRAYBLOCKINGQUEUE - Bounded FIFO queue
            BlockingQueue<String> boundedQueue = new ArrayBlockingQueue<>(100);
            
            // Producer - blocks if queue is full
            boundedQueue.put("message");
            
            // Consumer - blocks if queue is empty
            String message = boundedQueue.take();
            
            // Non-blocking alternatives
            boolean added = boundedQueue.offer("msg");     // Returns false if full
            String msg = boundedQueue.poll();              // Returns null if empty
            
            // Timed operations
            added = boundedQueue.offer("msg", 1, TimeUnit.SECONDS);
            msg = boundedQueue.poll(1, TimeUnit.SECONDS);
            
            // PRIORITYBLOCKINGQUEUE - Priority ordering
            PriorityBlockingQueue<Task> priorityQueue = new PriorityBlockingQueue<>();
            priorityQueue.put(new Task("Low", 3));
            priorityQueue.put(new Task("High", 1));
            priorityQueue.take();  // Returns "High" (priority 1 is higher)
            
            // DELAYQUEUE - Delayed elements
            DelayQueue<DelayedTask> delayQueue = new DelayQueue<>();
            delayQueue.put(new DelayedTask("Task", 5, TimeUnit.SECONDS));
            delayQueue.take();  // Blocks until delay expires
            
            // SYNCHRONOUSQUEUE - Direct handoff
            SynchronousQueue<String> syncQueue = new SynchronousQueue<>();
            // put() blocks until another thread calls take()
            // Zero internal capacity - direct producer-consumer handoff
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Using add() instead of put() - add() throws exception when full",
            "Forgetting to interrupt waiting threads on shutdown",
            "PriorityBlockingQueue is unbounded - can cause OOM",
            "Not handling InterruptedException properly"
        );

        List<String> bestPractices = Arrays.asList(
            "Use bounded queues to prevent memory issues",
            "Use poll(timeout) instead of take() for interruptible waiting",
            "Consider LinkedBlockingQueue for unbounded producer-consumer",
            "Use poison pill pattern for clean shutdown"
        );

        return new ConceptResponse(
            "Blocking Queues",
            "Thread-safe queues with blocking operations for producer-consumer patterns",
            keyPoints,
            codeExample,
            "BlockingQueue implementations are the backbone of producer-consumer patterns.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/blocking-queues/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            // Demo ArrayBlockingQueue
            BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
            List<String> log = Collections.synchronizedList(new ArrayList<>());
            
            // Producer thread
            Thread producer = new Thread(() -> {
                for (int i = 1; i <= 10; i++) {
                    try {
                        queue.put(i);
                        log.add("Produced: " + i + " (queue size: " + queue.size() + ")");
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            }, "Producer");
            
            // Consumer thread (slower than producer)
            Thread consumer = new Thread(() -> {
                for (int i = 0; i < 10; i++) {
                    try {
                        Integer item = queue.take();
                        log.add("Consumed: " + item + " (queue size: " + queue.size() + ")");
                        Thread.sleep(100);  // Slower than producer
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            }, "Consumer");
            
            producer.start();
            consumer.start();
            producer.join();
            consumer.join();
            
            result.put("arrayBlockingQueue_capacity", 5);
            result.put("arrayBlockingQueue_log", log);
            result.put("lesson", "Producer blocks when queue is full (5 items)");
            
            result.put("success", true);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
}
