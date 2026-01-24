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
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create an ArrayBlockingQueue with fixed capacity                         ║
 * ║  2. Implement submitTask() using put() (blocks if full)                     ║
 * ║  3. Implement processTask() using take() (blocks if empty)                  ║
 * ║  4. Handle shutdown gracefully with poison pill pattern                     ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class BlockingQueuesExercise1 {

    public class TaskProcessor {
        // TODO: Use ArrayBlockingQueue
        // private final BlockingQueue<String> taskQueue = new ArrayBlockingQueue<>(10);
        private final Queue<String> taskQueue = new LinkedList<>();
        private final List<String> processedTasks = Collections.synchronizedList(new ArrayList<>());

        public void submitTask(String task) throws InterruptedException {
            // taskQueue.put(task);  // Blocks if queue is full
            throw new NotImplementedException("Implement using BlockingQueue.put()");
        }

        public String processTask() throws InterruptedException {
            // String task = taskQueue.take();  // Blocks if queue is empty
            // processedTasks.add(task);
            // return task;
            throw new NotImplementedException("Implement using BlockingQueue.take()");
        }

        public List<String> getProcessedTasks() { return processedTasks; }
        public int getQueueSize() { return taskQueue.size(); }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Create a TaskProcessor using ArrayBlockingQueue."
        );
    }
}
