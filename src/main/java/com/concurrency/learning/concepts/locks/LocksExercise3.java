package com.concurrency.learning.concepts.locks;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.locks.StampedLock;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 3: STAMPEDLOCK - OPTIMISTIC READING                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a Point class with optimistic reading                  ║
 * ║                                                                               ║
 * ║  OPTIMISTIC READING:                                                          ║
 * ║  1. Get optimistic stamp: tryOptimisticRead()                                ║
 * ║  2. Read data without locking                                                 ║
 * ║  3. Validate stamp: validate(stamp)                                          ║
 * ║  4. If invalid, fall back to read lock                                       ║
 * ║                                                                               ║
 * ║  BENEFIT: No blocking for reads when there's no concurrent write!           ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use tryOptimisticRead() to get a stamp                                   ║
 * ║  2. Read x and y coordinates                                                  ║
 * ║  3. Use validate(stamp) to check if data is still valid                     ║
 * ║  4. If invalid, acquire readLock and re-read                                 ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class LocksExercise3 {

    public class OptimisticPoint {
        private double x, y;
        private final StampedLock lock = new StampedLock();
        private int optimisticReadCount = 0;
        private int pessimisticReadCount = 0;

        public OptimisticPoint(double x, double y) {
            this.x = x;
            this.y = y;
        }

        /**
         * TODO: Implement optimistic read
         * 
         * 1. Try optimistic read first (no blocking)
         * 2. Read x and y
         * 3. If validate() fails, use read lock
         */
        public double distanceFromOrigin() {
            // long stamp = lock.tryOptimisticRead();
            // double currentX = x;
            // double currentY = y;
            // 
            // if (!lock.validate(stamp)) {
            //     // Optimistic read failed, use read lock
            //     pessimisticReadCount++;
            //     stamp = lock.readLock();
            //     try {
            //         currentX = x;
            //         currentY = y;
            //     } finally {
            //         lock.unlockRead(stamp);
            //     }
            // } else {
            //     optimisticReadCount++;
            // }
            // 
            // return Math.sqrt(currentX * currentX + currentY * currentY);
            
            throw new NotImplementedException("Implement optimistic reading with StampedLock");
        }

        /**
         * TODO: Implement write with writeLock
         */
        public void move(double deltaX, double deltaY) {
            // long stamp = lock.writeLock();
            // try {
            //     x += deltaX;
            //     y += deltaY;
            // } finally {
            //     lock.unlockWrite(stamp);
            // }
            
            throw new NotImplementedException("Implement write with writeLock");
        }

        public int getOptimisticReadCount() { return optimisticReadCount; }
        public int getPessimisticReadCount() { return pessimisticReadCount; }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 3 not implemented. Implement OptimisticPoint using StampedLock's " +
            "tryOptimisticRead() for non-blocking reads."
        );
    }
}
