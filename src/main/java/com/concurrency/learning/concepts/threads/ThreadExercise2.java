package com.concurrency.learning.concepts.threads;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║              EXERCISE 2: CREATE A THREAD USING RUNNABLE INTERFACE            ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Create a thread using the Runnable interface                      ║
 * ║                                                                               ║
 * ║  WHY RUNNABLE IS BETTER:                                                      ║
 * ║  - Java doesn't support multiple inheritance                                   ║
 * ║  - Implementing Runnable allows extending other classes                       ║
 * ║  - Better separation of concerns (task vs thread)                             ║
 * ║  - Can use with thread pools (ExecutorService)                                ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create a class that implements Runnable                                   ║
 * ║  2. Implement the run() method to calculate sum of 1 to N                     ║
 * ║  3. Create a Thread with the Runnable and start it                            ║
 * ║  4. Wait for completion and retrieve the result                               ║
 * ║                                                                               ║
 * ║  HINTS:                                                                       ║
 * ║  - Use 'implements Runnable' interface                                         ║
 * ║  - Implement the single run() method                                          ║
 * ║  - Pass Runnable to Thread constructor: new Thread(runnable)                  ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadExercise2 {

    private volatile int calculatedSum = 0;
    private final int TARGET_NUMBER = 10;

    /**
     * TODO: Complete this inner class
     * 
     * TASK: Create a Runnable that calculates sum of 1 to TARGET_NUMBER
     * 
     * STEP 1: Make this class implement Runnable
     * STEP 2: Implement the run() method
     * STEP 3: Calculate sum of 1 to TARGET_NUMBER using a loop
     * STEP 4: Store result in calculatedSum
     */
    class SumCalculator /* TODO: implements Runnable */ {
        
        // TODO: Implement run() method
        // Formula: sum = 1 + 2 + 3 + ... + TARGET_NUMBER
        // Store in: calculatedSum
        
    }

    /**
     * Executes the exercise.
     * 
     * TODO: Implement this method to:
     * 1. Create an instance of SumCalculator
     * 2. Create a Thread with the SumCalculator
     * 3. Start and join the thread
     * 4. Verify the calculated sum
     */
    public ExerciseResponse execute() {
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION STARTS HERE
        // ═══════════════════════════════════════════════════════════════════
        
        throw new NotImplementedException(
            "Exercise 2 not implemented. Create a SumCalculator that implements Runnable " +
            "and calculates the sum of 1 to " + TARGET_NUMBER + ". See docstring for hints."
        );
        
        // TEMPLATE CODE (uncomment and modify):
        //
        // calculatedSum = 0;
        // int expectedSum = TARGET_NUMBER * (TARGET_NUMBER + 1) / 2; // Gauss formula
        //
        // SumCalculator calculator = new SumCalculator();
        // Thread thread = new Thread(calculator, "SumCalculatorThread");
        // thread.start();
        // thread.join();
        //
        // Map<String, Object> result = new HashMap<>();
        // result.put("targetNumber", TARGET_NUMBER);
        // result.put("calculatedSum", calculatedSum);
        // result.put("expectedSum", expectedSum);
        // result.put("threadName", thread.getName());
        //
        // boolean success = calculatedSum == expectedSum;
        //
        // return new ExerciseResponse(
        //     "Thread Exercise 2",
        //     "Create a thread using Runnable interface",
        //     "BEGINNER",
        //     getHints(),
        //     getCodeTemplate(),
        //     result,
        //     success,
        //     success ? "Great job! Runnable is the preferred way to create threads!" 
        //             : "Sum calculation is incorrect. Expected: " + expectedSum,
        //     Arrays.asList("Runnable", "implements Runnable", "run()", "Thread(Runnable)")
        // );
        
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION ENDS HERE
        // ═══════════════════════════════════════════════════════════════════
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: class SumCalculator implements Runnable { ... }",
            "HINT 2: @Override public void run() { int sum = 0; for(...) { sum += i; } calculatedSum = sum; }",
            "HINT 3: Thread t = new Thread(new SumCalculator(), \"SumThread\");",
            "HINT 4: Expected sum of 1 to 10 = 55 (use: n*(n+1)/2)"
        );
    }

    private String getCodeTemplate() {
        return """
            class SumCalculator implements Runnable {
                @Override
                public void run() {
                    int sum = 0;
                    for (int i = 1; i <= TARGET_NUMBER; i++) {
                        sum += i;
                    }
                    calculatedSum = sum;
                }
            }
            
            // In execute():
            SumCalculator calculator = new SumCalculator();
            Thread thread = new Thread(calculator, "SumCalculatorThread");
            thread.start();
            thread.join();
            """;
    }

    // Getters for testing
    public int getCalculatedSum() {
        return calculatedSum;
    }

    public int getTargetNumber() {
        return TARGET_NUMBER;
    }
}
