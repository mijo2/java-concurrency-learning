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

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Process images in parallel using a fixed thread pool
     * 
     * Steps:
     * 1. Create: ExecutorService executor = Executors.newFixedThreadPool(4);
     * 2. For each image: executor.submit(() -> { processedImages.add(name + "-processed"); });
     * 3. Call: executor.shutdown();
     * 4. Call: executor.awaitTermination(10, TimeUnit.SECONDS);
     * 5. Return processedImages
     */
    public List<String> processImages(List<String> imageNames) throws InterruptedException {
        processedImages.clear();
        
        // TODO: Create ExecutorService with newFixedThreadPool(4)
        // TODO: Submit a task for each image that adds to processedImages
        // TODO: Shutdown and await termination
        
        return processedImages;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Call processImages() then uncomment the result code
     */
    public ExerciseResponse execute() {
        List<String> images = Arrays.asList("img1.jpg", "img2.jpg", "img3.jpg", "img4.jpg", "img5.jpg");
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Call processImages() after implementing it
        // ─────────────────────────────────────────────────────────────────────
        // List<String> result = processImages(images);
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 1: Implement processImages() using Executors.newFixedThreadPool(4), " +
            "submit tasks for each image, call shutdown() and awaitTermination(). " +
            "Then uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing processImages()
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("inputImages", images.size());
            resultMap.put("processedImages", result.size());
            resultMap.put("processed", result);
            
            boolean success = result.size() == images.size();
            
            return new ExerciseResponse(
                "Executors Exercise 1",
                "Process images using fixed thread pool",
                "BEGINNER",
                getHints(),
                getCodeTemplate(),
                resultMap,
                success,
                success ? "Great! All images processed in parallel!" 
                        : "Not all images were processed. Expected: " + images.size() + ", Got: " + result.size(),
                Arrays.asList("ExecutorService", "newFixedThreadPool", "submit", "shutdown")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 1 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: ExecutorService executor = Executors.newFixedThreadPool(4);",
            "HINT 2: for (String img : images) { executor.submit(() -> processedImages.add(img + \"-done\")); }",
            "HINT 3: executor.shutdown(); executor.awaitTermination(10, TimeUnit.SECONDS);",
            "HINT 4: Always shutdown executor to release resources"
        );
    }

    private String getCodeTemplate() {
        return """
            public List<String> processImages(List<String> imageNames) throws InterruptedException {
                processedImages.clear();
                ExecutorService executor = Executors.newFixedThreadPool(4);
                
                for (String imageName : imageNames) {
                    executor.submit(() -> {
                        // Simulate processing
                        processedImages.add(imageName + "-processed");
                    });
                }
                
                executor.shutdown();
                executor.awaitTermination(10, TimeUnit.SECONDS);
                return processedImages;
            }
            """;
    }

    public List<String> getProcessedImages() { return processedImages; }
}
