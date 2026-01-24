package com.concurrency.learning.concepts.executors;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: FIXED THREAD POOL                                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Process image files in parallel using a fixed thread pool       ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create ExecutorService with Executors.newFixedThreadPool(4)             ║
 * ║  2. Submit multiple image processing tasks                                   ║
 * ║  3. Wait for all tasks to complete                                           ║
 * ║  4. Shutdown the executor properly                                           ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ExecutorsExercise1 {

    private List<String> processedImages = Collections.synchronizedList(new ArrayList<>());

    public List<String> processImages(List<String> imageNames) {
        // TODO: Create fixed thread pool
        // ExecutorService executor = Executors.newFixedThreadPool(4);
        
        // TODO: Submit tasks for each image
        // for (String imageName : imageNames) {
        //     executor.submit(() -> {
        //         // Simulate image processing
        //         Thread.sleep(100);
        //         processedImages.add(imageName + " - processed");
        //     });
        // }
        
        // TODO: Shutdown and wait for completion
        // executor.shutdown();
        // executor.awaitTermination(10, TimeUnit.SECONDS);
        
        throw new NotImplementedException("Implement image processing with ExecutorService");
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Use Executors.newFixedThreadPool() for parallel image processing."
        );
    }

    public List<String> getProcessedImages() { return processedImages; }
}
