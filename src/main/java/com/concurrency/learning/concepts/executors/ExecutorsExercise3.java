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
 * ║  OBJECTIVE: Schedule delayed and periodic tasks                              ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Create ScheduledExecutorService using newScheduledThreadPool(2)          ║
 * ║  2. Schedule a delayed task using schedule()                                  ║
 * ║  3. Schedule a periodic task using scheduleAtFixedRate()                     ║
 * ║  4. Return the ScheduledFuture for the periodic task (for cancellation)      ║
 * ║                                                                               ║
 * ║  KEY METHODS:                                                                 ║
 * ║  - schedule(task, delay, unit) - one-time delayed execution                  ║
 * ║  - scheduleAtFixedRate(task, initialDelay, period, unit) - periodic          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ExecutorsExercise3 {

    private List<String> executionLog = Collections.synchronizedList(new ArrayList<>());

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create and return a ScheduledExecutorService
     * Use: Executors.newScheduledThreadPool(2)
     */
    public ScheduledExecutorService createScheduler() {
        // TODO: Return a ScheduledExecutorService
        return null;
    }

    /**
     * TODO: Schedule a one-time delayed task
     * 
     * @param scheduler The ScheduledExecutorService to use
     * @param taskName Name to log when task executes
     * @param delayMs Delay in milliseconds before execution
     */
    public void scheduleDelayedTask(ScheduledExecutorService scheduler, String taskName, long delayMs) {
        // TODO: Use scheduler.schedule(() -> { executionLog.add(taskName); }, delayMs, TimeUnit.MILLISECONDS)
    }

    /**
     * TODO: Schedule a periodic task
     * 
     * @param scheduler The ScheduledExecutorService
     * @param taskName Name to log on each execution
     * @param periodMs Period in milliseconds between executions
     * @return ScheduledFuture that can be used to cancel the task
     */
    public ScheduledFuture<?> schedulePeriodicTask(ScheduledExecutorService scheduler, String taskName, long periodMs) {
        // TODO: Use scheduleAtFixedRate and return the ScheduledFuture
        return null;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create scheduler and schedule tasks, then uncomment result code
     */
    public ExerciseResponse execute() {
        executionLog.clear();
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Create scheduler and schedule tasks
        // ─────────────────────────────────────────────────────────────────────
        // ScheduledExecutorService scheduler = createScheduler();
        // scheduleDelayedTask(scheduler, "DelayedTask", 50);
        // ScheduledFuture<?> periodicFuture = schedulePeriodicTask(scheduler, "PeriodicTask", 30);
        // Thread.sleep(200);
        // if (periodicFuture != null) periodicFuture.cancel(false);
        // Thread.sleep(50);
        // scheduler.shutdown();
        // scheduler.awaitTermination(1, TimeUnit.SECONDS);
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 3: Implement createScheduler(), scheduleDelayedTask(), and schedulePeriodicTask(), " +
            "then use them to schedule tasks. Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("executionLog", new ArrayList<>(executionLog));
            result.put("delayedTaskExecuted", executionLog.contains("DelayedTask"));
            result.put("periodicTaskExecutions", executionLog.stream().filter(s -> s.equals("PeriodicTask")).count());
            
            boolean delayedOk = executionLog.contains("DelayedTask");
            long periodicCount = executionLog.stream().filter(s -> s.equals("PeriodicTask")).count();
            boolean success = delayedOk && periodicCount >= 2;
            
            return new ExerciseResponse(
                "Executors Exercise 3",
                "Schedule delayed and periodic tasks using ScheduledExecutorService",
                "INTERMEDIATE",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Excellent! Both delayed and periodic tasks work correctly!" 
                        : "Tasks not scheduled correctly. Delayed: " + delayedOk + ", Periodic: " + periodicCount,
                Arrays.asList("ScheduledExecutorService", "schedule", "scheduleAtFixedRate", "ScheduledFuture")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 3 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: return Executors.newScheduledThreadPool(2);",
            "HINT 2: scheduler.schedule(() -> executionLog.add(taskName), delayMs, TimeUnit.MILLISECONDS);",
            "HINT 3: return scheduler.scheduleAtFixedRate(() -> executionLog.add(taskName), 0, periodMs, TimeUnit.MILLISECONDS);",
            "HINT 4: ScheduledFuture.cancel(false) stops future executions"
        );
    }

    private String getCodeTemplate() {
        return """
            public ScheduledExecutorService createScheduler() {
                return Executors.newScheduledThreadPool(2);
            }
            
            public void scheduleDelayedTask(ScheduledExecutorService scheduler, String taskName, long delayMs) {
                scheduler.schedule(() -> executionLog.add(taskName), delayMs, TimeUnit.MILLISECONDS);
            }
            
            public ScheduledFuture<?> schedulePeriodicTask(ScheduledExecutorService scheduler, String taskName, long periodMs) {
                return scheduler.scheduleAtFixedRate(() -> executionLog.add(taskName), 0, periodMs, TimeUnit.MILLISECONDS);
            }
            """;
    }

    public List<String> getExecutionLog() { return executionLog; }
}
