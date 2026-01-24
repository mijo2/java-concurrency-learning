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
 * ║  YOUR TASK:                                                                   ║
 * ║  1. Make SumCalculator implement Runnable (add "implements Runnable")         ║
 * ║  2. Add @Override annotation and implement run() method                       ║
 * ║  3. In run(), calculate sum of 1 to TARGET_NUMBER, store in calculatedSum    ║
 * ║  4. In execute(), create Thread with Runnable, call start() and join()       ║
 * ║  5. Uncomment the result/response code in execute()                          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadExercise2 {

    private volatile int calculatedSum = 0;
    private final int TARGET_NUMBER = 10;

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 1: Fix this class - add "implements Runnable" and implement run()
    // ═══════════════════════════════════════════════════════════════════════════

    class SumCalculator { // TODO: Add "implements Runnable" here
        // TODO: Override the run() method to calculate sum of 1 to TARGET_NUMBER and store in calculatedSum
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    public ExerciseResponse execute() {
        calculatedSum = 0;
        int expectedSum = TARGET_NUMBER * (TARGET_NUMBER + 1) / 2;
        
        // TODO: Create SumCalculator, wrap in new Thread(runnable), call .start() and .join()
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Add 'implements Runnable' to SumCalculator, implement run(), " +
            "then create Thread(runnable), start(), and join(). Finally, uncomment the result code."
        );
        
        // TODO: Uncomment the code below after implementing
        /*
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("targetNumber", TARGET_NUMBER);
            result.put("calculatedSum", calculatedSum);
            result.put("expectedSum", expectedSum);
            result.put("threadName", thread.getName());
            
            boolean success = calculatedSum == expectedSum;
            
            return new ExerciseResponse(
                "Thread Exercise 2",
                "Create a thread using Runnable interface",
                "BEGINNER",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Great job! Runnable is the preferred way to create threads!" 
                        : "Sum calculation is incorrect. Expected: " + expectedSum + ", Got: " + calculatedSum,
                Arrays.asList("Runnable", "implements Runnable", "run()", "Thread(Runnable)")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 2 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Change 'class SumCalculator' to 'class SumCalculator implements Runnable'",
            "HINT 2: Add '@Override public void run() { ... }' method inside SumCalculator",
            "HINT 3: Inside run(): int sum = 0; for (int i = 1; i <= TARGET_NUMBER; i++) sum += i;",
            "HINT 4: Store result: calculatedSum = sum;",
            "HINT 5: Create thread: Thread thread = new Thread(calculator, \"SumThread\");"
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

    public int getCalculatedSum() {
        return calculatedSum;
    }

    public int getTargetNumber() {
        return TARGET_NUMBER;
    }
}
