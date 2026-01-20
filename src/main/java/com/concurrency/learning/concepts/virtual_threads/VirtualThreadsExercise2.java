package com.concurrency.learning.concepts.virtual_threads;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: VIRTUAL THREAD EXECUTOR                              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Use virtual thread executor for high-throughput I/O            ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use Executors.newVirtualThreadPerTaskExecutor()                         ║
 * ║  2. Submit multiple I/O-bound tasks                                          ║
 * ║  3. Use try-with-resources for automatic shutdown                           ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VirtualThreadsExercise2 {

    public List<String> processUrls(List<String> urls) {
        // TODO: Use virtual thread executor
        // List<Future<String>> futures = new ArrayList<>();
        // 
        // try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
        //     for (String url : urls) {
        //         futures.add(executor.submit(() -> fetchUrl(url)));
        //     }
        // }
        // 
        // return futures.stream()
        //     .map(f -> { try { return f.get(); } catch (Exception e) { return "Error"; } })
        //     .toList();
        
        throw new NotImplementedException("Implement using newVirtualThreadPerTaskExecutor()");
    }

    private String fetchUrl(String url) {
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        return "Content from " + url;
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Use Executors.newVirtualThreadPerTaskExecutor()."
        );
    }
}
