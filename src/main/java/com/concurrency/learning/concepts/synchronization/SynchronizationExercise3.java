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

    /**
     * TODO: Complete this message queue implementation
     * 
     * REQUIREMENTS:
     * 1. Implement put() - wait if full, add message, notify
     * 2. Implement take() - wait if empty, remove message, notify
     * 3. Use while loops for wait conditions
     */
    public class MessageQueue {
        private final Queue<String> queue = new LinkedList<>();
        private final int capacity;

        public MessageQueue(int capacity) {
            this.capacity = capacity;
        }

        // TODO: Implement synchronized put with wait/notify
        public void put(String message) throws InterruptedException {
            // synchronized(this) {
            //     while (queue.size() == capacity) {
            //         wait();  // Wait until space available
            //     }
            //     queue.add(message);
            //     notify();  // Notify waiting consumers
            // }
            queue.add(message);  // UNSAFE - needs synchronization!
        }

        // TODO: Implement synchronized take with wait/notify
        public String take() throws InterruptedException {
            // synchronized(this) {
            //     while (queue.isEmpty()) {
            //         wait();  // Wait until message available
            //     }
            //     String message = queue.poll();
            //     notify();  // Notify waiting producers
            //     return message;
            // }
            return queue.poll();  // UNSAFE - needs synchronization!
        }

        public synchronized int size() {
            return queue.size();
        }
    }

    public ExerciseResponse execute() {
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION STARTS HERE
        // ═══════════════════════════════════════════════════════════════════
        
        throw new NotImplementedException(
            "Exercise 3 not implemented. Implement the MessageQueue with wait/notify " +
            "for thread-safe put and take operations. See docstring for details."
        );
        
        // TEMPLATE CODE:
        // 
        // MessageQueue queue = new MessageQueue(5);
        // List<String> produced = Collections.synchronizedList(new ArrayList<>());
        // List<String> consumed = Collections.synchronizedList(new ArrayList<>());
        // 
        // Thread producer = new Thread(() -> {
        //     for (int i = 0; i < 10; i++) {
        //         String msg = "Message-" + i;
        //         queue.put(msg);
        //         produced.add(msg);
        //     }
        // }, "Producer");
        // 
        // Thread consumer = new Thread(() -> {
        //     for (int i = 0; i < 10; i++) {
        //         String msg = queue.take();
        //         consumed.add(msg);
        //     }
        // }, "Consumer");
        // 
        // producer.start();
        // consumer.start();
        // producer.join();
        // consumer.join();
        // 
        // boolean success = produced.size() == 10 && consumed.size() == 10;
        // 
        // return new ExerciseResponse(...);
        
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION ENDS HERE
        // ═══════════════════════════════════════════════════════════════════
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Use 'while (condition) { wait(); }' NOT 'if'",
            "HINT 2: queue.size() == capacity means full, queue.isEmpty() means empty",
            "HINT 3: Call notify() after adding/removing to wake waiting threads",
            "HINT 4: Both put() and take() must be synchronized on same object"
        );
    }
}
