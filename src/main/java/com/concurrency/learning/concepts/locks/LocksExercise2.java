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

    public class ThreadSafeCache<K, V> {
        private final Map<K, V> cache = new HashMap<>();
        // TODO: Create ReadWriteLock
        // private final ReadWriteLock rwLock = new ReentrantReadWriteLock();

        /**
         * TODO: Implement using readLock
         */
        public V get(K key) {
            // rwLock.readLock().lock();
            // try {
            //     return cache.get(key);
            // } finally {
            //     rwLock.readLock().unlock();
            // }
            throw new NotImplementedException("Implement get with readLock");
        }

        /**
         * TODO: Implement using writeLock
         */
        public void put(K key, V value) {
            // rwLock.writeLock().lock();
            // try {
            //     cache.put(key, value);
            // } finally {
            //     rwLock.writeLock().unlock();
            // }
            throw new NotImplementedException("Implement put with writeLock");
        }

        /**
         * TODO: Implement using writeLock
         */
        public V remove(K key) {
            // rwLock.writeLock().lock();
            // try {
            //     return cache.remove(key);
            // } finally {
            //     rwLock.writeLock().unlock();
            // }
            throw new NotImplementedException("Implement remove with writeLock");
        }

        public int size() {
            return cache.size();
        }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Create a ThreadSafeCache using ReadWriteLock " +
            "for concurrent read access and exclusive write access."
        );
    }
}
