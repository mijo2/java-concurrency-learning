package com.concurrency.learning.concepts.executors;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 3: SCHEDULED EXECUTOR                                   ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Schedule periodic and delayed tasks                              ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use Executors.newScheduledThreadPool()                                   ║
 * ║  2. Schedule a one-time delayed task with schedule()                        ║
 * ║  3. Schedule a periodic task with scheduleAtFixedRate()                     ║
 * ║  4. Cancel the periodic task after some executions                          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ExecutorsExercise3 {

    private List<String> executionLog = Collections.synchronizedList(new ArrayList<>());

    public void runScheduledTasks() {
        // TODO: Create ScheduledExecutorService
        // ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
        
        // TODO: Schedule one-time task after 100ms
        // scheduler.schedule(() -> {
        //     executionLog.add("Delayed task executed");
        // }, 100, TimeUnit.MILLISECONDS);
        
        // TODO: Schedule periodic task every 50ms
        // ScheduledFuture<?> periodicTask = scheduler.scheduleAtFixedRate(() -> {
        //     executionLog.add("Periodic task executed");
        // }, 0, 50, TimeUnit.MILLISECONDS);
        
        // TODO: Cancel after 200ms
        // scheduler.schedule(() -> periodicTask.cancel(false), 200, TimeUnit.MILLISECONDS);
        
        throw new NotImplementedException("Implement using ScheduledExecutorService");
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 3 not implemented. Use ScheduledExecutorService for timed tasks."
        );
    }

    public List<String> getExecutionLog() { return executionLog; }
}
