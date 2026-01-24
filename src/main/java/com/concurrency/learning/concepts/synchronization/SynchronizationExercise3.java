package com.concurrency.learning.concepts.synchronization;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 3: WAIT/NOTIFY - THREAD COORDINATION                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a simple message queue using wait() and notify()       ║
 * ║                                                                               ║
 * ║  WAIT/NOTIFY PROTOCOL:                                                        ║
 * ║  ┌─────────────────────────────────────────────────────────────────────────┐ ║
 * ║  │  wait()    - Releases lock, thread enters WAITING state                 │ ║
 * ║  │  notify()  - Wakes up ONE waiting thread                                │ ║
 * ║  │  notifyAll() - Wakes up ALL waiting threads                             │ ║
 * ║  └─────────────────────────────────────────────────────────────────────────┘ ║
 * ║                                                                               ║
 * ║  CRITICAL RULES:                                                              ║
 * ║  1. Must be called within synchronized block/method                          ║
 * ║  2. Always use 'while' loop, not 'if' (spurious wakeups)                    ║
 * ║  3. Call on the object that is the lock                                      ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Implement MessageQueue with put() and take() methods                     ║
 * ║  2. put() should wait if queue is full, then notify after adding            ║
 * ║  3. take() should wait if queue is empty, then notify after removing        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class SynchronizationExercise3 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class MessageQueue {
        private final Queue<String> queue = new LinkedList<>();
        private final int capacity;

        public MessageQueue(int capacity) {
            this.capacity = capacity;
        }

        /**
         * TODO: Implement put with wait/notify
         * 
         * Steps:
         * 1. synchronized(this) block
         * 2. while (queue.size() == capacity) { wait(); }
         * 3. queue.add(message);
         * 4. notify();
         */
        public void put(String message) throws InterruptedException {
            // TODO: Add synchronized block with wait/notify
            queue.add(message);  // Currently NOT thread-safe!
        }

        /**
         * TODO: Implement take with wait/notify
         * 
         * Steps:
         * 1. synchronized(this) block
         * 2. while (queue.isEmpty()) { wait(); }
         * 3. String msg = queue.poll();
         * 4. notify();
         * 5. return msg;
         */
        public String take() throws InterruptedException {
            // TODO: Add synchronized block with wait/notify
            return queue.poll();  // Currently NOT thread-safe!
        }

        public synchronized int size() {
            return queue.size();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create producer and consumer threads, then uncomment result code
     */
    public ExerciseResponse execute() {
        MessageQueue queue = new MessageQueue(5);
        List<String> produced = Collections.synchronizedList(new ArrayList<>());
        List<String> consumed = Collections.synchronizedList(new ArrayList<>());
        int messageCount = 10;
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Create and run producer and consumer threads
        // ─────────────────────────────────────────────────────────────────────
        // Thread producer = new Thread(() -> {
        //     try {
        //         for (int i = 0; i < messageCount; i++) {
        //             String msg = "Message-" + i;
        //             queue.put(msg);
        //             produced.add(msg);
        //         }
        //     } catch (InterruptedException e) {
        //         Thread.currentThread().interrupt();
        //     }
        // }, "Producer");
        // 
        // Thread consumer = new Thread(() -> {
        //     try {
        //         for (int i = 0; i < messageCount; i++) {
        //             String msg = queue.take();
        //             if (msg != null) consumed.add(msg);
        //         }
        //     } catch (InterruptedException e) {
        //         Thread.currentThread().interrupt();
        //     }
        // }, "Consumer");
        // 
        // producer.start();
        // consumer.start();
        // producer.join(2000);
        // consumer.join(2000);
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 3: Implement put() and take() with synchronized(this), wait(), and notify(), " +
            "then create producer and consumer threads. Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("produced", produced.size());
            result.put("consumed", consumed.size());
            result.put("queueSize", queue.size());
            
            boolean success = produced.size() == messageCount && consumed.size() == messageCount;
            
            return new ExerciseResponse(
                "Synchronization Exercise 3",
                "Implement message queue with wait/notify",
                "ADVANCED",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Excellent! Your message queue works with wait/notify!" 
                        : "Not all messages processed. Implement wait/notify correctly.",
                Arrays.asList("wait()", "notify()", "while loop", "producer-consumer")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 3 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: In put(): synchronized(this) { while(queue.size() == capacity) wait(); queue.add(msg); notify(); }",
            "HINT 2: In take(): synchronized(this) { while(queue.isEmpty()) wait(); String msg = queue.poll(); notify(); return msg; }",
            "HINT 3: Always use 'while' not 'if' for wait conditions (spurious wakeups)",
            "HINT 4: notify() wakes up one waiting thread; notifyAll() wakes all"
        );
    }

    private String getCodeTemplate() {
        return """
            public void put(String message) throws InterruptedException {
                synchronized(this) {
                    while (queue.size() == capacity) {
                        wait();
                    }
                    queue.add(message);
                    notify();
                }
            }
            
            public String take() throws InterruptedException {
                synchronized(this) {
                    while (queue.isEmpty()) {
                        wait();
                    }
                    String msg = queue.poll();
                    notify();
                    return msg;
                }
            }
            """;
    }
}
