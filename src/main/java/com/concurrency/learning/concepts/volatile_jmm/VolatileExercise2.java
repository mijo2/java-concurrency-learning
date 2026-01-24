package com.concurrency.learning.concepts.volatile_jmm;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ConcurrentHashMap;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: DOUBLE-CHECKED LOCKING SINGLETON                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement thread-safe lazy singleton with volatile              ║
 * ║                                                                               ║
 * ║  WHY VOLATILE IS NEEDED:                                                      ║
 * ║  Without volatile, JVM can reorder instructions:                             ║
 * ║  1. Allocate memory                                                           ║
 * ║  2. Assign reference to instance (instance != null now!)                     ║
 * ║  3. Call constructor (object not fully initialized!)                         ║
 * ║                                                                               ║
 * ║  Another thread might see non-null instance before construction completes!  ║
 * ║                                                                               ║
 * ║  PATTERN:                                                                     ║
 * ║  ┌─────────────────────────────────────────────────────────────────────────┐ ║
 * ║  │  if (instance == null) {           // First check (no lock)            │ ║
 * ║  │      synchronized(lock) {                                               │ ║
 * ║  │          if (instance == null) {   // Second check (with lock)         │ ║
 * ║  │              instance = new Singleton();                                │ ║
 * ║  │          }                                                               │ ║
 * ║  │      }                                                                   │ ║
 * ║  │  }                                                                       │ ║
 * ║  │  return instance;                                                        │ ║
 * ║  └─────────────────────────────────────────────────────────────────────────┘ ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Mark the instance field as volatile                                      ║
 * ║  2. Implement getInstance() with double-checked locking                     ║
 * ║  3. Verify only one instance is created across multiple threads             ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class VolatileExercise2 {

    /**
     * TODO: Complete this singleton class
     */
    public static class LazySingleton {
        // TODO: Add 'volatile' keyword
        private static LazySingleton instance;
        
        private final long creationTime;
        private final String creatorThread;

        private LazySingleton() {
            this.creationTime = System.nanoTime();
            this.creatorThread = Thread.currentThread().getName();
            // Simulate expensive initialization
            try { Thread.sleep(10); } catch (InterruptedException e) {}
        }

        // TODO: Implement double-checked locking
        // HINTS:
        // - First check: if (instance == null) without lock
        // - Then synchronized block on LazySingleton.class
        // - Second check: if (instance == null) inside synchronized
        // - Create instance inside the double-checked block
        public static LazySingleton getInstance() {
            throw new UnsupportedOperationException("Implement double-checked locking pattern");
        }

        public long getCreationTime() {
            return creationTime;
        }

        public String getCreatorThread() {
            return creatorThread;
        }

        // Reset for testing
        public static void reset() {
            instance = null;
        }
    }

    /**
     * TODO: Complete the execute method
     * 
     * 1. Add 'volatile' keyword to the instance field in LazySingleton
     * 2. Implement getInstance() with double-checked locking
     * 3. Uncomment the thread creation and result code below
     */
    public ExerciseResponse execute() {
        LazySingleton.reset();
        int numThreads = 10;
        Set<Long> creationTimes = ConcurrentHashMap.newKeySet();
        Set<String> creatorThreads = ConcurrentHashMap.newKeySet();
        CountDownLatch latch = new CountDownLatch(numThreads);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the thread code below after implementing LazySingleton
        // ─────────────────────────────────────────────────────────────────────
        // for (int i = 0; i < numThreads; i++) {
        //     new Thread(() -> {
        //         LazySingleton instance = LazySingleton.getInstance();
        //         creationTimes.add(instance.getCreationTime());
        //         creatorThreads.add(instance.getCreatorThread());
        //         latch.countDown();
        //     }, "Thread-" + i).start();
        // }
        // 
        // try { latch.await(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Add 'volatile' to the instance field, implement getInstance() with double-checked locking, " +
            "then uncomment the thread code and result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("threadsUsed", numThreads);
        result.put("uniqueInstances", creationTimes.size());
        result.put("creatorThreads", creatorThreads);
        
        boolean success = creationTimes.size() == 1;
        
        return new ExerciseResponse(
            "Volatile Exercise 2",
            "Implement double-checked locking singleton with volatile",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Only one instance created across all threads!" 
                    : "Multiple instances created! Ensure volatile is used and double-check is correct.",
            Arrays.asList("volatile", "double-checked locking", "singleton", "thread safety")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Add 'volatile' to the instance field: private static volatile LazySingleton instance",
            "HINT 2: First check: if (instance == null) { synchronized block }",
            "HINT 3: Inside synchronized: if (instance == null) { instance = new LazySingleton(); }",
            "HINT 4: synchronized(LazySingleton.class) for class-level locking"
        );
    }

    private String getCodeTemplate() {
        return """
            public static LazySingleton getInstance() {
                if (instance == null) {                    // First check (no lock)
                    synchronized (LazySingleton.class) {
                        if (instance == null) {            // Second check (with lock)
                            instance = new LazySingleton();
                        }
                    }
                }
                return instance;
            }
            """;
    }
}
