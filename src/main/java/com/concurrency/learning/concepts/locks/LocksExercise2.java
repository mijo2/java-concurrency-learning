package com.concurrency.learning.concepts.locks;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: READWRITELOCK - CONCURRENT CACHE                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a thread-safe cache using ReadWriteLock               ║
 * ║                                                                               ║
 * ║  WHY READWRITELOCK?                                                           ║
 * ║  - Caches are read-heavy: many reads, few writes                             ║
 * ║  - Multiple readers can access simultaneously                                 ║
 * ║  - Writers get exclusive access                                              ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create a ReentrantReadWriteLock                                          ║
 * ║  2. Use readLock() for get operations                                        ║
 * ║  3. Use writeLock() for put and remove operations                           ║
 * ║  4. Always unlock in finally blocks                                          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class LocksExercise2 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class ThreadSafeCache<K, V> {
        private final Map<K, V> cache = new HashMap<>();
        // TODO: Uncomment this line:
        private final ReadWriteLock rwLock = new ReentrantReadWriteLock();

        /**
         * TODO: Implement using readLock
         * 1. rwLock.readLock().lock()
         * 2. try { return cache.get(key); }
         * 3. finally { rwLock.readLock().unlock(); }
         */
        public V get(K key) {
            // TODO: Acquire read lock, get from cache, unlock in finally
            return cache.get(key);  // NOT thread-safe without lock!
        }

        /**
         * TODO: Implement using writeLock
         * 1. rwLock.writeLock().lock()
         * 2. try { cache.put(key, value); }
         * 3. finally { rwLock.writeLock().unlock(); }
         */
        public void put(K key, V value) {
            // TODO: Acquire write lock, put in cache, unlock in finally
            cache.put(key, value);  // NOT thread-safe without lock!
        }

        /**
         * TODO: Implement using writeLock
         */
        public V remove(K key) {
            // TODO: Acquire write lock, remove from cache, unlock in finally
            return cache.remove(key);  // NOT thread-safe without lock!
        }

        public int size() {
            rwLock.readLock().lock();
            try {
                return cache.size();
            } finally {
                rwLock.readLock().unlock();
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create reader and writer threads, then uncomment result code
     */
    public ExerciseResponse execute() {
        ThreadSafeCache<String, Integer> cache = new ThreadSafeCache<>();
        int numWriters = 2;
        int numReaders = 4;
        int operationsPerThread = 100;
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Create writer and reader threads
        // ─────────────────────────────────────────────────────────────────────
        // List<Thread> threads = new ArrayList<>();
        // 
        // // Writers
        // for (int i = 0; i < numWriters; i++) {
        //     final int writerId = i;
        //     threads.add(new Thread(() -> {
        //         for (int j = 0; j < operationsPerThread; j++) {
        //             cache.put("key-" + writerId + "-" + j, j);
        //         }
        //     }, "Writer-" + i));
        // }
        // 
        // // Readers
        // for (int i = 0; i < numReaders; i++) {
        //     threads.add(new Thread(() -> {
        //         for (int j = 0; j < operationsPerThread; j++) {
        //             cache.get("key-0-" + j);
        //         }
        //     }, "Reader-" + i));
        // }
        // 
        // threads.forEach(Thread::start);
        // for (Thread t : threads) t.join();
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement get/put/remove with readLock/writeLock, " +
            "then create reader and writer threads. Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            Map<String, Object> result = new HashMap<>();
            result.put("cacheSize", cache.size());
            result.put("writers", numWriters);
            result.put("readers", numReaders);
            
            boolean success = cache.size() == numWriters * operationsPerThread;
            
            return new ExerciseResponse(
                "Locks Exercise 2",
                "Implement thread-safe cache with ReadWriteLock",
                "INTERMEDIATE",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Excellent! Your cache uses ReadWriteLock correctly!" 
                        : "Cache size incorrect. Add ReadWriteLock to get/put/remove methods.",
                Arrays.asList("ReadWriteLock", "readLock", "writeLock", "concurrent reads")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 2 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: In get(): rwLock.readLock().lock(); try { return cache.get(key); } finally { rwLock.readLock().unlock(); }",
            "HINT 2: In put(): rwLock.writeLock().lock(); try { cache.put(key, value); } finally { rwLock.writeLock().unlock(); }",
            "HINT 3: Multiple readers can hold readLock simultaneously",
            "HINT 4: Only one thread can hold writeLock, and no readers allowed"
        );
    }

    private String getCodeTemplate() {
        return """
            public V get(K key) {
                rwLock.readLock().lock();
                try {
                    return cache.get(key);
                } finally {
                    rwLock.readLock().unlock();
                }
            }
            
            public void put(K key, V value) {
                rwLock.writeLock().lock();
                try {
                    cache.put(key, value);
                } finally {
                    rwLock.writeLock().unlock();
                }
            }
            """;
    }
}
