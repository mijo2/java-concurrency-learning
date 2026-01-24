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
 * ║  ⚠️ REQUIRES JAVA 21+ - This exercise uses Virtual Threads                   ║
 * ║                                                                               ║
 * ║  OBJECTIVE: Create and run virtual threads                                   ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Use Thread.ofVirtual() to create virtual threads                        ║
 * ║  2. Create multiple virtual threads for concurrent tasks                    ║
 * ║  3. Verify they are virtual with isVirtual()                                ║
 * ║                                                                               ║
 * ║  NOTE: If using Java 17, this exercise provides a simulation.                ║
 * ║  Upgrade to Java 21+ to use real virtual threads.                             ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VirtualThreadsExercise1 {

    private List<String> results = Collections.synchronizedList(new ArrayList<>());

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE (Requires Java 21+)
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create virtual threads using Thread.ofVirtual() (Java 21+)
     * 
     * Steps:
     * 1. Create list to hold threads
     * 2. Loop taskCount times:
     *    - Use Thread.ofVirtual().name("virtual-" + i).start(() -> { ... })
     *    - In the task, add result to results list
     * 3. Join all threads
     * 
     * For Java 17: Simply use regular threads as a fallback
     */
    public void runVirtualTasks(int taskCount) throws InterruptedException {
        results.clear();
        
        // TODO: Implement using Thread.ofVirtual() for Java 21+
        // Or use regular threads for Java 17 compatibility
        
        // Java 17 compatible version (fallback):
        // List<Thread> threads = new ArrayList<>();
        // for (int i = 0; i < taskCount; i++) {
        //     final int taskId = i;
        //     Thread t = new Thread(() -> {
        //         results.add("Task " + taskId + " completed");
        //     });
        //     threads.add(t);
        //     t.start();
        // }
        // for (Thread t : threads) t.join();
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * For Java 21+:
     * 1. Use Thread.ofVirtual().name("virtual-" + i).start(() -> { ... })
     * 
     * For Java 17 (fallback):
     * 1. Use regular threads: new Thread(() -> { ... })
     * 
     * 2. In the task, add result to results list
     * 3. Join all threads
     * 4. Uncomment the result code below
     */
    public ExerciseResponse execute() {
        int taskCount = 10;
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing runVirtualTasks()
        // ─────────────────────────────────────────────────────────────────────
        // try {
        //     runVirtualTasks(taskCount);
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Implement runVirtualTasks() - for Java 21+ use Thread.ofVirtual(), " +
            "for Java 17 use regular threads. Add results to the results list. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("taskCount", taskCount);
        result.put("resultsCount", results.size());
        result.put("results", results);
        result.put("note", "Java 21+ required for real virtual threads");
        
        boolean success = results.size() == taskCount;
        
        return new ExerciseResponse(
            "Virtual Threads Exercise 1",
            "Create virtual threads (Java 21+) or use regular threads (Java 17)",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "All tasks completed successfully!" 
                    : "Expected " + taskCount + " results, got " + results.size(),
            Arrays.asList("Thread.ofVirtual()", "virtual threads", "lightweight threads")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "JAVA 21+: Thread vThread = Thread.ofVirtual().name(\"vt-\" + i).start(() -> { ... });",
            "JAVA 17 fallback: Thread t = new Thread(() -> { ... }); t.start();",
            "HINT: Store threads in List<Thread>, then loop and join each",
            "HINT: results.add(\"Task \" + taskId + \" completed\");"
        );
    }

    private String getCodeTemplate() {
        return """
            // Java 21+ with Virtual Threads:
            public void runVirtualTasks(int taskCount) throws InterruptedException {
                results.clear();
                List<Thread> threads = new ArrayList<>();
                
                for (int i = 0; i < taskCount; i++) {
                    final int taskId = i;
                    Thread vThread = Thread.ofVirtual()
                        .name("virtual-task-" + i)
                        .start(() -> {
                            results.add("Task " + taskId + " completed");
                        });
                    threads.add(vThread);
                }
                
                for (Thread t : threads) {
                    t.join();
                }
            }
            
            // Java 17 fallback (regular threads):
            public void runVirtualTasks(int taskCount) throws InterruptedException {
                results.clear();
                List<Thread> threads = new ArrayList<>();
                
                for (int i = 0; i < taskCount; i++) {
                    final int taskId = i;
                    Thread t = new Thread(() -> {
                        results.add("Task " + taskId + " completed");
                    });
                    threads.add(t);
                    t.start();
                }
                
                for (Thread t : threads) {
                    t.join();
                }
            }
            """;
    }

    public List<String> getResults() { return results; }
}
