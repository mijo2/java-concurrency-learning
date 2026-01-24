package com.concurrency.learning.concepts.threads;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║              EXERCISE 3: THREAD LIFECYCLE STATES DEMONSTRATION               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Observe and capture different thread lifecycle states            ║
 * ║                                                                               ║
 * ║  THREAD STATES (Thread.State enum):                                          ║
 * ║  ┌────────────────┬───────────────────────────────────────────────────────┐ ║
 * ║  │ NEW            │ Thread created but not yet started                     │ ║
 * ║  │ RUNNABLE       │ Thread executing or ready to execute                   │ ║
 * ║  │ BLOCKED        │ Waiting to acquire a monitor lock                      │ ║
 * ║  │ WAITING        │ Waiting indefinitely (wait(), join())                  │ ║
 * ║  │ TIMED_WAITING  │ Waiting for specified time (sleep(), wait(timeout))   │ ║
 * ║  │ TERMINATED     │ Thread completed execution                             │ ║
 * ║  └────────────────┴───────────────────────────────────────────────────────┘ ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create a thread and capture its NEW state                                 ║
 * ║  2. Start the thread and observe RUNNABLE state                              ║
 * ║  3. Make the thread sleep to observe TIMED_WAITING state                     ║
 * ║  4. Wait for termination and observe TERMINATED state                        ║
 * ║                                                                               ║
 * ║  GOAL: Capture at least 3 different states in the statesObserved list        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadExercise3 {

    private List<Thread.State> statesObserved = Collections.synchronizedList(new ArrayList<>());

    /**
     * TODO: Implement this method to observe thread lifecycle states
     * 
     * REQUIREMENTS:
     * 1. Create a thread that sleeps for 100ms
     * 2. Capture the NEW state before starting
     * 3. Start the thread and capture RUNNABLE or TIMED_WAITING
     * 4. Capture TERMINATED after completion
     * 5. Store all observed states in statesObserved list
     * 
     * HELPFUL METHODS:
     * - thread.getState() - returns current Thread.State
     * - Thread.sleep(millis) - puts thread in TIMED_WAITING
     * - thread.join() - waits for thread to complete
     */
    public ExerciseResponse execute() {
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION STARTS HERE
        // ═══════════════════════════════════════════════════════════════════
        
        throw new NotImplementedException(
            "Exercise 3 not implemented. Create a thread and observe its lifecycle states: " +
            "NEW -> RUNNABLE/TIMED_WAITING -> TERMINATED. Store states in statesObserved list."
        );
        
        // TEMPLATE CODE (uncomment and modify):
        //
        // statesObserved.clear();
        //
        // Thread sleepyThread = new Thread(() -> {
        //     try {
        //         Thread.sleep(100);  // This will cause TIMED_WAITING state
        //     } catch (InterruptedException e) {
        //         Thread.currentThread().interrupt();
        //     }
        // }, "SleepyThread");
        //
        // // Capture NEW state (before start)
        // statesObserved.add(sleepyThread.getState());
        //
        // sleepyThread.start();
        //
        // // Give thread time to start and enter sleep
        // Thread.sleep(10);
        // statesObserved.add(sleepyThread.getState()); // Likely TIMED_WAITING
        //
        // sleepyThread.join();
        //
        // // Capture TERMINATED state (after completion)
        // statesObserved.add(sleepyThread.getState());
        //
        // Map<String, Object> result = new HashMap<>();
        // result.put("observedStates", statesObserved.stream().map(Enum::name).toList());
        // result.put("uniqueStatesCount", new HashSet<>(statesObserved).size());
        //
        // boolean hasNew = statesObserved.contains(Thread.State.NEW);
        // boolean hasTerminated = statesObserved.contains(Thread.State.TERMINATED);
        // boolean success = hasNew && hasTerminated && statesObserved.size() >= 3;
        //
        // return new ExerciseResponse(
        //     "Thread Exercise 3",
        //     "Observe thread lifecycle states",
        //     "INTERMEDIATE",
        //     getHints(),
        //     getCodeTemplate(),
        //     result,
        //     success,
        //     success ? "Excellent! You understand thread lifecycle states!" 
        //             : "Try to capture more states (NEW, TIMED_WAITING/RUNNABLE, TERMINATED)",
        //     Arrays.asList("Thread.State", "getState()", "NEW", "RUNNABLE", "TIMED_WAITING", "TERMINATED")
        // );
        
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION ENDS HERE
        // ═══════════════════════════════════════════════════════════════════
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Call getState() BEFORE calling start() to see NEW state",
            "HINT 2: Thread.sleep(100) puts a thread in TIMED_WAITING state",
            "HINT 3: After join() completes, thread is in TERMINATED state",
            "HINT 4: Add a small delay after start() to capture TIMED_WAITING"
        );
    }

    private String getCodeTemplate() {
        return """
            statesObserved.clear();
            
            Thread thread = new Thread(() -> {
                try {
                    Thread.sleep(100);  // Creates TIMED_WAITING state
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            
            statesObserved.add(thread.getState());  // NEW
            
            thread.start();
            Thread.sleep(10);  // Small delay to let thread enter sleep
            statesObserved.add(thread.getState());  // TIMED_WAITING or RUNNABLE
            
            thread.join();
            statesObserved.add(thread.getState());  // TERMINATED
            """;
    }

    // Getter for testing
    public List<Thread.State> getStatesObserved() {
        return statesObserved;
    }
}
