package com.concurrency.learning.concepts.volatile_jmm;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: VOLATILE STOP FLAG PATTERN                           ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a graceful shutdown using volatile flag                ║
 * ║                                                                               ║
 * ║  SCENARIO:                                                                    ║
 * ║  You have a worker thread that processes tasks continuously. You need       ║
 * ║  to be able to gracefully stop it from another thread.                       ║
 * ║                                                                               ║
 * ║  WITHOUT VOLATILE:                                                            ║
 * ║  The worker thread might cache the flag value and never see updates!        ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for TODO sections in GracefulWorker class):                 ║
 * ║  1. Add 'volatile' keyword to the running flag                               ║
 * ║  2. Implement stopWorker() to set running = false                            ║
 * ║  3. Implement doWork() with a while(running) loop                            ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VolatileExercise1 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class GracefulWorker {
        // TODO: Add 'volatile' keyword to this field
        private boolean running = true;
        private int workDone = 0;

        /**
         * TODO: Implement this method
         * Set running = false to signal the worker to stop
         */
        public void stopWorker() {
            // TODO: Set running to false
        }

        /**
         * TODO: Implement this method
         * Use a while(running) loop that:
         * - increments workDone
         * - sleeps for 1ms (to avoid busy spinning)
         */
        public void doWork() {
            // TODO: Implement while(running) loop
            // Inside the loop: workDone++ and Thread.sleep(1)
        }

        public int getWorkDone() {
            return workDone;
        }

        public boolean isRunning() {
            return running;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create thread to run worker, then stop it gracefully
     * 
     * 1. Create a thread that calls worker.doWork()
     * 2. Start the thread
     * 3. Sleep briefly (let worker run)
     * 4. Call worker.stopWorker() to signal stop
     * 5. Join the thread to wait for completion
     * 6. Uncomment the result code
     */
    public ExerciseResponse execute() {
        GracefulWorker worker = new GracefulWorker();
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Create thread, start, sleep, stop, and join
        // ─────────────────────────────────────────────────────────────────────
        // Thread workerThread = new Thread(() -> worker.doWork(), "GracefulWorker");
        // workerThread.start();
        // Thread.sleep(50);  // Let worker run for a bit
        // worker.stopWorker();  // Request stop
        // workerThread.join(1000);  // Wait for worker to stop
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 1: Add 'volatile' to running flag, implement stopWorker() and doWork(), " +
            "then create a thread to run the worker and stop it gracefully. Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            boolean stoppedGracefully = !workerThread.isAlive();
            
            Map<String, Object> result = new HashMap<>();
            result.put("workDone", worker.getWorkDone());
            result.put("isRunning", worker.isRunning());
            result.put("stoppedGracefully", stoppedGracefully);
            result.put("threadState", workerThread.getState().toString());
            
            boolean success = stoppedGracefully && worker.getWorkDone() > 0 && !worker.isRunning();
            
            return new ExerciseResponse(
                "Volatile Exercise 1",
                "Implement graceful shutdown using volatile flag",
                "BEGINNER",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Excellent! The worker stops gracefully with volatile flag!" 
                        : "Worker should stop gracefully. Make sure 'running' is volatile.",
                Arrays.asList("volatile", "visibility", "stop flag", "graceful shutdown")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 1 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Change 'private boolean running' to 'private volatile boolean running'",
            "HINT 2: In stopWorker(): running = false;",
            "HINT 3: In doWork(): while (running) { workDone++; Thread.sleep(1); }",
            "HINT 4: Handle InterruptedException in doWork() with try-catch"
        );
    }

    private String getCodeTemplate() {
        return """
            public class GracefulWorker {
                private volatile boolean running = true;  // Add volatile!
                private int workDone = 0;
                
                public void stopWorker() {
                    running = false;
                }
                
                public void doWork() {
                    while (running) {
                        workDone++;
                        try { Thread.sleep(1); } catch (InterruptedException e) { break; }
                    }
                }
            }
            """;
    }
}
