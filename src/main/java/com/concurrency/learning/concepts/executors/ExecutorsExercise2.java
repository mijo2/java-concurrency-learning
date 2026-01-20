package com.concurrency.learning.concepts.executors;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: CALLABLE AND FUTURE                                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Use Callable and Future to get results from async tasks         ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create Callable<Integer> tasks that compute factorials                  ║
 * ║  2. Submit tasks and collect Future<Integer> objects                        ║
 * ║  3. Use Future.get() to retrieve results                                    ║
 * ║  4. Handle TimeoutException for tasks that take too long                    ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ExecutorsExercise2 {

    public Map<Integer, Long> computeFactorials(List<Integer> numbers) {
        // TODO: Create executor and submit Callable tasks
        // ExecutorService executor = Executors.newFixedThreadPool(4);
        // Map<Integer, Future<Long>> futures = new HashMap<>();
        
        // for (Integer n : numbers) {
        //     Callable<Long> task = () -> factorial(n);
        //     futures.put(n, executor.submit(task));
        // }
        
        // TODO: Collect results from futures
        // Map<Integer, Long> results = new HashMap<>();
        // for (Map.Entry<Integer, Future<Long>> entry : futures.entrySet()) {
        //     results.put(entry.getKey(), entry.getValue().get(1, TimeUnit.SECONDS));
        // }
        
        throw new NotImplementedException("Implement using Callable and Future");
    }

    private long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Use Callable<T> and Future<T> for computation results."
        );
    }
}
