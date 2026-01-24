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
 * ║  OBJECTIVE: Create a custom thread class that adds numbers 1 to 5 to a list  ║
 * ║                                                                               ║
 * ║  YOUR TASK:                                                                   ║
 * ║  1. Make CounterThread extend Thread (add "extends Thread")                   ║
 * ║  2. Add @Override annotation and implement run() method                       ║
 * ║  3. In run(), loop from 1 to 5 and add each number to printedNumbers         ║
 * ║  4. In execute(), create thread, call start() and join()                     ║
 * ║  5. Uncomment the result/response code in execute()                          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadExercise1 {

    private List<Integer> printedNumbers = Collections.synchronizedList(new ArrayList<>());

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 1: Fix this class - add "extends Thread" and implement run()
    // ═══════════════════════════════════════════════════════════════════════════

    class CounterThread { // TODO: Add "extends Thread" here
        // TODO: Override the run() method and add numbers 1-5 to printedNumbers list
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    public ExerciseResponse execute() {
        printedNumbers.clear();
        
        // TODO: Create a CounterThread instance, call .start() and .join() methods
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Add 'extends Thread' to CounterThread, implement run(), " +
            "then create, start(), and join() the thread. Finally, uncomment the result code."
        );
        
        // TODO: Uncomment the code below after implementing
        /*
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("printedNumbers", new ArrayList<>(printedNumbers));
            result.put("threadName", counterThread.getName());
            result.put("finalState", counterThread.getState().toString());
            
            boolean success = printedNumbers.equals(Arrays.asList(1, 2, 3, 4, 5));
            
            return new ExerciseResponse(
                "Thread Exercise 1",
                "Create a thread by extending Thread class",
                "BEGINNER",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Excellent! You've created your first thread!" 
                        : "Numbers should be 1, 2, 3, 4, 5 in order. Got: " + printedNumbers,
                Arrays.asList("Thread", "extends Thread", "run()", "start()", "join()")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 1 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Change 'class CounterThread' to 'class CounterThread extends Thread'",
            "HINT 2: Add '@Override public void run() { ... }' method inside CounterThread",
            "HINT 3: Inside run(): for (int i = 1; i <= 5; i++) { printedNumbers.add(i); }",
            "HINT 4: In execute(): counterThread.start(); then counterThread.join();"
        );
    }

    private String getCodeTemplate() {
        return """
            class CounterThread extends Thread {
                @Override
                public void run() {
                    for (int i = 1; i <= 5; i++) {
                        printedNumbers.add(i);
                    }
                }
            }
            
            // In execute():
            CounterThread counterThread = new CounterThread();
            counterThread.start();
            counterThread.join();
            """;
    }

    public List<Integer> getPrintedNumbers() {
        return printedNumbers;
    }
}
