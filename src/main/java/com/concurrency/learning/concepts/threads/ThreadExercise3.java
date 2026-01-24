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
 * ║  YOUR TASK:                                                                   ║
 * ║  1. Create a thread using lambda that sleeps for 100ms                       ║
 * ║  2. Capture NEW state (before start) using thread.getState()                 ║
 * ║  3. Call start(), wait briefly, capture TIMED_WAITING state                  ║
 * ║  4. Call join(), then capture TERMINATED state                               ║
 * ║  5. Uncomment the result/response code in execute()                          ║
 * ║                                                                               ║
 * ║  GOAL: Add at least 3 different states to statesObserved list               ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadExercise3 {

    private List<Thread.State> statesObserved = Collections.synchronizedList(new ArrayList<>());

    // ═══════════════════════════════════════════════════════════════════════════
    // IMPLEMENT THIS METHOD
    // ═══════════════════════════════════════════════════════════════════════════

    public void captureThreadStates() throws InterruptedException {
        statesObserved.clear();
        
        // TODO: Create a thread with lambda that sleeps for 100ms
        // TODO: Capture state using thread.getState() before start() - should be NEW
        // TODO: Call start(), sleep briefly, capture state - should be TIMED_WAITING  
        // TODO: Call join(), capture state - should be TERMINATED
        // TODO: Add each captured state to statesObserved list
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // COMPLETE THE EXECUTE METHOD
    // ═══════════════════════════════════════════════════════════════════════════

    public ExerciseResponse execute() {
        // TODO: Call captureThreadStates() after implementing it
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 3: Implement captureThreadStates() to create a thread, " +
            "capture states using getState() before start(), during sleep, and after join(). " +
            "Then uncomment the result code."
        );
        
        // TODO: Uncomment the code below after implementing captureThreadStates()
        /*
        try {
            if (statesObserved.isEmpty()) {
                throw new NotImplementedException(
                    "No states captured. Implement captureThreadStates() to observe thread lifecycle."
                );
            }
            
            Map<String, Object> result = new HashMap<>();
            result.put("observedStates", statesObserved.stream().map(Enum::name).toList());
            result.put("statesCount", statesObserved.size());
            result.put("uniqueStatesCount", new HashSet<>(statesObserved).size());
            
            boolean hasNew = statesObserved.contains(Thread.State.NEW);
            boolean hasTerminated = statesObserved.contains(Thread.State.TERMINATED);
            boolean hasMiddleState = statesObserved.contains(Thread.State.TIMED_WAITING) 
                                  || statesObserved.contains(Thread.State.RUNNABLE);
            boolean success = hasNew && hasTerminated && hasMiddleState && statesObserved.size() >= 3;
            
            return new ExerciseResponse(
                "Thread Exercise 3",
                "Observe thread lifecycle states",
                "INTERMEDIATE",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Excellent! You understand thread lifecycle states!" 
                        : "Capture at least 3 states: NEW, TIMED_WAITING, TERMINATED",
                Arrays.asList("Thread.State", "getState()", "NEW", "TIMED_WAITING", "TERMINATED")
            );
        } catch (NotImplementedException e) {
            throw e;
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 3 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Create thread: Thread thread = new Thread(() -> { Thread.sleep(100); });",
            "HINT 2: Before start(): statesObserved.add(thread.getState()); // captures NEW",
            "HINT 3: After start() and small sleep: statesObserved.add(thread.getState()); // TIMED_WAITING",
            "HINT 4: After join(): statesObserved.add(thread.getState()); // TERMINATED"
        );
    }

    private String getCodeTemplate() {
        return """
            public void captureThreadStates() throws InterruptedException {
                statesObserved.clear();
                
                Thread thread = new Thread(() -> {
                    try { Thread.sleep(100); } catch (InterruptedException e) { }
                });
                
                statesObserved.add(thread.getState());  // NEW
                thread.start();
                Thread.sleep(10);
                statesObserved.add(thread.getState());  // TIMED_WAITING
                thread.join();
                statesObserved.add(thread.getState());  // TERMINATED
            }
            
            // In execute():
            captureThreadStates();
            // Then uncomment the result code
            """;
    }

    public List<Thread.State> getStatesObserved() {
        return statesObserved;
    }
}
