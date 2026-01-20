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
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Add the 'volatile' keyword to the running flag                           ║
 * ║  2. Implement the stopWorker() method to set running = false                ║
 * ║  3. Implement the worker loop to check the running flag                      ║
 * ║  4. Test that the worker stops promptly when requested                       ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VolatileExercise1 {

    /**
     * TODO: Complete this class with volatile keyword
     */
    public class GracefulWorker {
        // TODO: Add 'volatile' keyword
        private boolean running = true;
        private int workDone = 0;

        // TODO: Implement - should set running to false
        public void stopWorker() {
            // running = false;
        }

        // TODO: Implement worker loop that checks 'running'
        public void doWork() {
            // while (running) {
            //     workDone++;
            //     // Simulate some work
            //     try { Thread.sleep(1); } catch (InterruptedException e) { break; }
            // }
        }

        public int getWorkDone() {
            return workDone;
        }

        public boolean isRunning() {
            return running;
        }
    }

    public ExerciseResponse execute() {
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION STARTS HERE
        // ═══════════════════════════════════════════════════════════════════
        
        throw new NotImplementedException(
            "Exercise 1 not implemented. Add 'volatile' to the running flag and " +
            "implement the stopWorker() and doWork() methods. See docstring for details."
        );
        
        // TEMPLATE CODE:
        //
        // GracefulWorker worker = new GracefulWorker();
        // 
        // Thread workerThread = new Thread(() -> worker.doWork(), "GracefulWorker");
        // workerThread.start();
        // 
        // Thread.sleep(50);  // Let worker run for a bit
        // 
        // worker.stopWorker();  // Request stop
        // 
        // workerThread.join(1000);  // Wait for worker to stop
        // 
        // Map<String, Object> result = new HashMap<>();
        // result.put("workDone", worker.getWorkDone());
        // result.put("isRunning", worker.isRunning());
        // result.put("threadState", workerThread.getState().toString());
        // 
        // boolean success = !worker.isRunning() && worker.getWorkDone() > 0;
        //
        // return new ExerciseResponse(...);
        
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION ENDS HERE
        // ═══════════════════════════════════════════════════════════════════
    }
}
