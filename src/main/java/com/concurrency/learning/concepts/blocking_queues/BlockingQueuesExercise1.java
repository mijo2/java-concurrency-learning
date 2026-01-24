package com.concurrency.learning.concepts.blocking_queues;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: ARRAYBLOCKINGQUEUE TASK PROCESSOR                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a bounded task processor using ArrayBlockingQueue     ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Change LinkedList to ArrayBlockingQueue with capacity 10                  ║
 * ║  2. Implement submitTask() using put() (blocks if full)                      ║
 * ║  3. Implement processTask() using take() (blocks if empty)                   ║
 * ║                                                                               ║
 * ║  KEY METHODS:                                                                 ║
 * ║  - put() - blocks if queue is full                                           ║
 * ║  - take() - blocks if queue is empty                                         ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class BlockingQueuesExercise1 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete this task processor class
     * 
     * STEP 1: Change Queue<String> to BlockingQueue<String>
     * STEP 2: Change LinkedList to ArrayBlockingQueue with capacity 10
     * STEP 3: Implement submitTask() using put()
     * STEP 4: Implement processTask() using take()
     */
    public class TaskProcessor {
        // TODO: Change to ArrayBlockingQueue<>(10)
        private final Queue<String> taskQueue = new LinkedList<>();  // NOT a BlockingQueue!
        private final List<String> processedTasks = Collections.synchronizedList(new ArrayList<>());

        // TODO: Submit a task using put() - blocks if queue is full
        public void submitTask(String task) throws InterruptedException {
            // Your implementation here
        }

        // TODO: Process a task using take() - blocks if queue is empty
        // Remember to add the task to processedTasks after taking it
        public String processTask() throws InterruptedException {
            // Your implementation here
            return null;
        }

        public List<String> getProcessedTasks() { return processedTasks; }
        public int getQueueSize() { return taskQueue.size(); }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Change taskQueue from LinkedList to ArrayBlockingQueue with capacity 10
     * 2. Implement submitTask() using put() 
     * 3. Implement processTask() using take()
     * 4. Uncomment the thread code and result code below
     */
    public ExerciseResponse execute() {
        TaskProcessor processor = new TaskProcessor();
        int numTasks = 5;
        CountDownLatch producerDone = new CountDownLatch(1);
        CountDownLatch consumerDone = new CountDownLatch(1);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the thread code below after implementing TaskProcessor
        // ─────────────────────────────────────────────────────────────────────
        // Thread producer = new Thread(() -> {
        //     try {
        //         for (int i = 1; i <= numTasks; i++) {
        //             processor.submitTask("Task-" + i);
        //         }
        //         producerDone.countDown();
        //     } catch (InterruptedException e) {
        //         Thread.currentThread().interrupt();
        //     }
        // });
        // 
        // Thread consumer = new Thread(() -> {
        //     try {
        //         producerDone.await();
        //         for (int i = 0; i < numTasks; i++) {
        //             processor.processTask();
        //         }
        //         consumerDone.countDown();
        //     } catch (InterruptedException e) {
        //         Thread.currentThread().interrupt();
        //     }
        // });
        // 
        // producer.start();
        // consumer.start();
        // try { consumerDone.await(5, TimeUnit.SECONDS); } catch (InterruptedException e) {}
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Change Queue to BlockingQueue (ArrayBlockingQueue), " +
            "implement submitTask() with put() and processTask() with take(), " +
            "then uncomment the thread code and result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        List<String> processed = processor.getProcessedTasks();
        
        Map<String, Object> result = new HashMap<>();
        result.put("tasksSubmitted", numTasks);
        result.put("tasksProcessed", processed.size());
        result.put("processedTasks", processed);
        
        boolean success = processed.size() == numTasks;
        
        return new ExerciseResponse(
            "Blocking Queues Exercise 1",
            "Implement a bounded task processor using ArrayBlockingQueue",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Your BlockingQueue processor works correctly!" 
                    : "Not all tasks processed. Expected " + numTasks + ", got " + processed.size(),
            Arrays.asList("ArrayBlockingQueue", "put()", "take()", "blocking operations")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Change 'Queue<String>' to 'BlockingQueue<String>'",
            "HINT 2: Change 'new LinkedList<>()' to 'new ArrayBlockingQueue<>(10)'",
            "HINT 3: In submitTask(): taskQueue.put(task)",
            "HINT 4: In processTask(): String task = taskQueue.take(); processedTasks.add(task); return task;"
        );
    }

    private String getCodeTemplate() {
        return """
            public class TaskProcessor {
                private final BlockingQueue<String> taskQueue = new ArrayBlockingQueue<>(10);
                private final List<String> processedTasks = Collections.synchronizedList(new ArrayList<>());
                
                public void submitTask(String task) throws InterruptedException {
                    taskQueue.put(task);
                }
                
                public String processTask() throws InterruptedException {
                    String task = taskQueue.take();
                    processedTasks.add(task);
                    return task;
                }
            }
            """;
    }
}
