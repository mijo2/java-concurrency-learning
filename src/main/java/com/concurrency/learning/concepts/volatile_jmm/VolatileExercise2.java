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
        public static LazySingleton getInstance() {
            // if (instance == null) {                    // First check
            //     synchronized (LazySingleton.class) {
            //         if (instance == null) {            // Second check
            //             instance = new LazySingleton();
            //         }
            //     }
            // }
            // return instance;
            
            return new LazySingleton();  // WRONG - creates new instance each time!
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

    public ExerciseResponse execute() {
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION STARTS HERE
        // ═══════════════════════════════════════════════════════════════════
        
        throw new NotImplementedException(
            "Exercise 2 not implemented. Implement double-checked locking pattern " +
            "with volatile to create a thread-safe lazy singleton."
        );
        
        // TEMPLATE CODE:
        //
        // LazySingleton.reset();
        // 
        // int numThreads = 10;
        // Set<LazySingleton> instances = ConcurrentHashMap.newKeySet();
        // CountDownLatch startLatch = new CountDownLatch(1);
        // CountDownLatch doneLatch = new CountDownLatch(numThreads);
        // 
        // for (int i = 0; i < numThreads; i++) {
        //     new Thread(() -> {
        //         try {
        //             startLatch.await();  // All threads start together
        //             LazySingleton singleton = LazySingleton.getInstance();
        //             instances.add(singleton);
        //         } catch (InterruptedException e) {
        //             Thread.currentThread().interrupt();
        //         } finally {
        //             doneLatch.countDown();
        //         }
        //     }, "SingletonThread-" + i).start();
        // }
        // 
        // startLatch.countDown();  // Release all threads
        // doneLatch.await();
        // 
        // Map<String, Object> result = new HashMap<>();
        // result.put("threadsUsed", numThreads);
        // result.put("uniqueInstances", instances.size());
        // result.put("creatorThread", instances.iterator().next().getCreatorThread());
        // 
        // boolean success = instances.size() == 1;  // Only one instance should exist
        // 
        // return new ExerciseResponse(...);
        
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION ENDS HERE
        // ═══════════════════════════════════════════════════════════════════
    }
}
