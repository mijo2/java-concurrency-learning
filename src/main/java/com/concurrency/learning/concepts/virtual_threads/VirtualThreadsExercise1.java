package com.concurrency.learning.concepts.virtual_threads;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: CREATE VIRTUAL THREADS                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Create and run virtual threads                                   ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use Thread.ofVirtual() to create virtual threads                        ║
 * ║  2. Create multiple virtual threads for concurrent tasks                    ║
 * ║  3. Verify they are virtual with isVirtual()                               ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VirtualThreadsExercise1 {

    private List<String> results = Collections.synchronizedList(new ArrayList<>());

    public void runVirtualTasks(int taskCount) throws InterruptedException {
        // TODO: Create virtual threads using Thread.ofVirtual()
        // List<Thread> threads = new ArrayList<>();
        // 
        // for (int i = 0; i < taskCount; i++) {
        //     final int taskId = i;
        //     Thread vThread = Thread.ofVirtual()
        //         .name("virtual-task-" + i)
        //         .start(() -> {
        //             results.add("Task " + taskId + " completed on " + Thread.currentThread().getName());
        //         });
        //     threads.add(vThread);
        // }
        // 
        // for (Thread t : threads) {
        //     t.join();
        // }
        
        throw new NotImplementedException("Implement using Thread.ofVirtual()");
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Use Thread.ofVirtual() to create virtual threads."
        );
    }

    public List<String> getResults() { return results; }
}
