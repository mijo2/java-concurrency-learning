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
         * HINTS:
         * 1. Get stamp with tryOptimisticRead()
         * 2. Read x and y into local variables
         * 3. Check with validate(stamp)
         * 4. If invalid, fall back to readLock() and re-read
         * 5. Track optimisticReadCount vs pessimisticReadCount
         */
        public double distanceFromOrigin() {
            throw new NotImplementedException("Implement optimistic reading with StampedLock");
        }

        /**
         * TODO: Implement write with writeLock
         * HINT: Use lock.writeLock(), modify x and y, unlock in finally
         */
        public void move(double deltaX, double deltaY) {
            throw new NotImplementedException("Implement write with writeLock");
        }

        public int getOptimisticReadCount() { return optimisticReadCount; }
        public int getPessimisticReadCount() { return pessimisticReadCount; }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Test the OptimisticPoint by calling its methods, then uncomment result code
     */
    public ExerciseResponse execute() {
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Create OptimisticPoint and test it
        // ─────────────────────────────────────────────────────────────────────
        // OptimisticPoint point = new OptimisticPoint(3.0, 4.0);
        // double dist1 = point.distanceFromOrigin();  // Should be 5.0
        // point.move(1.0, 1.0);
        // double dist2 = point.distanceFromOrigin();
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 3: Implement distanceFromOrigin() with tryOptimisticRead()/validate(), " +
            "implement move() with writeLock(). Then test the point. Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("initialDistance", 5.0);
        result.put("distance1", dist1);
        result.put("distance2", dist2);
        result.put("optimisticReads", point.getOptimisticReadCount());
        result.put("pessimisticReads", point.getPessimisticReadCount());
        
        boolean success = Math.abs(dist1 - 5.0) < 0.01;
        
        return new ExerciseResponse(
            "Locks Exercise 3",
            "Use StampedLock for optimistic reading",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Optimistic reading works correctly!" 
                    : "Distance calculation incorrect. Expected 5.0, got " + dist1,
            Arrays.asList("StampedLock", "tryOptimisticRead", "validate", "optimistic locking")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: long stamp = lock.tryOptimisticRead();",
            "HINT 2: Read x and y into local variables first",
            "HINT 3: if (!lock.validate(stamp)) { stamp = lock.readLock(); try { re-read } finally { lock.unlockRead(stamp); } }",
            "HINT 4: For move(): long stamp = lock.writeLock(); try { x += deltaX; y += deltaY; } finally { lock.unlockWrite(stamp); }"
        );
    }

    private String getCodeTemplate() {
        return """
            public double distanceFromOrigin() {
                long stamp = lock.tryOptimisticRead();
                double currentX = x, currentY = y;
                if (!lock.validate(stamp)) {
                    stamp = lock.readLock();
                    try {
                        currentX = x;
                        currentY = y;
                        pessimisticReadCount++;
                    } finally {
                        lock.unlockRead(stamp);
                    }
                } else {
                    optimisticReadCount++;
                }
                return Math.sqrt(currentX * currentX + currentY * currentY);
            }
            
            public void move(double deltaX, double deltaY) {
                long stamp = lock.writeLock();
                try {
                    x += deltaX;
                    y += deltaY;
                } finally {
                    lock.unlockWrite(stamp);
                }
            }
            """;
    }
}
