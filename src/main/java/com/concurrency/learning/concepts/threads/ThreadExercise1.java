package com.concurrency.learning.concepts.threads;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                 EXERCISE 1: CREATE A THREAD BY EXTENDING THREAD              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Create a custom thread class that prints numbers 1 to 5          ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Complete the CounterThread inner class by extending Thread                ║
 * ║  2. Override the run() method to print numbers 1 to 5                         ║
 * ║  3. Create an instance and start the thread                                   ║
 * ║  4. Wait for the thread to complete using join()                              ║
 * ║                                                                               ║
 * ║  HINTS:                                                                       ║
 * ║  - Use 'extends Thread' to inherit from Thread class                          ║
 * ║  - Override run() method with @Override annotation                            ║
 * ║  - Use start() method to begin thread execution                               ║
 * ║  - Use join() to wait for thread completion                                   ║
 * ║                                                                               ║
 * ║  EXPECTED OUTPUT: Thread should print numbers 1-5 and complete successfully  ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadExercise1 {

    private List<Integer> printedNumbers = Collections.synchronizedList(new ArrayList<>());

    /**
     * TODO: Complete this inner class
     * 
     * TASK: Create a thread that counts from 1 to 5
     * 
     * STEP 1: Make this class extend Thread
     * STEP 2: Override the run() method
     * STEP 3: In run(), loop from 1 to 5 and add each number to printedNumbers
     */
    class CounterThread /* TODO: extends Thread */ {
        
        // TODO: Override run() method
        // Hint: Use printedNumbers.add(i) to record each number
        
    }

    /**
     * Executes the exercise.
     * 
     * TODO: Implement this method to:
     * 1. Create an instance of CounterThread
     * 2. Start the thread
     * 3. Join the thread (wait for completion)
     * 4. Return the result
     */
    public ExerciseResponse execute() {
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION STARTS HERE
        // ═══════════════════════════════════════════════════════════════════
        
        // TODO: Remove this exception and implement the exercise
        throw new NotImplementedException(
            "Exercise 1 not implemented. Create a CounterThread that extends Thread " +
            "and prints numbers 1 to 5. See the docstring above for hints."
        );
        
        // TEMPLATE CODE (uncomment and modify):
        // 
        // printedNumbers.clear();
        // 
        // CounterThread counterThread = new CounterThread();
        // counterThread.start();
        // counterThread.join();
        // 
        // Map<String, Object> result = new HashMap<>();
        // result.put("printedNumbers", new ArrayList<>(printedNumbers));
        // result.put("threadName", counterThread.getName());
        // result.put("finalState", counterThread.getState().toString());
        // 
        // boolean success = printedNumbers.equals(Arrays.asList(1, 2, 3, 4, 5));
        // 
        // return new ExerciseResponse(
        //     "Thread Exercise 1",
        //     "Create a thread by extending Thread class",
        //     "BEGINNER",
        //     getHints(),
        //     getCodeTemplate(),
        //     result,
        //     success,
        //     success ? "Excellent! You've created your first thread!" : "Numbers should be 1-5 in order",
        //     Arrays.asList("Thread", "extends Thread", "run()", "start()", "join()")
        // );
        
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION ENDS HERE
        // ═══════════════════════════════════════════════════════════════════
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: class CounterThread extends Thread { ... }",
            "HINT 2: @Override public void run() { for(int i = 1; i <= 5; i++) { ... } }",
            "HINT 3: Use printedNumbers.add(i) inside the loop",
            "HINT 4: CounterThread t = new CounterThread(); t.start(); t.join();"
        );
    }

    private String getCodeTemplate() {
        return """
            class CounterThread extends Thread {
                @Override
                public void run() {
                    for (int i = 1; i <= 5; i++) {
                        printedNumbers.add(i);
                        System.out.println("Count: " + i);
                    }
                }
            }
            
            // In execute():
            CounterThread counterThread = new CounterThread();
            counterThread.start();  // Don't call run() directly!
            counterThread.join();   // Wait for completion
            """;
    }

    // Getter for testing
    public List<Integer> getPrintedNumbers() {
        return printedNumbers;
    }
}
