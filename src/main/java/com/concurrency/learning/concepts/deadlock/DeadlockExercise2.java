package com.concurrency.learning.concepts.deadlock;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.*;
import java.util.concurrent.locks.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: TRYLOCK WITH TIMEOUT                                 ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Use tryLock with timeout to prevent deadlock                    ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use ReentrantLock.tryLock(timeout, unit)                                ║
 * ║  2. Release locks if unable to acquire all                                  ║
 * ║  3. Retry after backoff                                                      ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class DeadlockExercise2 {

    private final ReentrantLock lock1 = new ReentrantLock();
    private final ReentrantLock lock2 = new ReentrantLock();

    /**
     * TODO: Implement safe dual-lock acquisition with timeout
     */
    public boolean acquireBothLocks(long timeout, TimeUnit unit) throws InterruptedException {
        // TODO: Use tryLock to acquire both locks safely
        // long deadline = System.nanoTime() + unit.toNanos(timeout);
        // 
        // while (System.nanoTime() < deadline) {
        //     if (lock1.tryLock(100, TimeUnit.MILLISECONDS)) {
        //         try {
        //             if (lock2.tryLock(100, TimeUnit.MILLISECONDS)) {
        //                 // Got both locks!
        //                 return true;
        //             }
        //         } finally {
        //             if (!lock2.isHeldByCurrentThread()) {
        //                 lock1.unlock();  // Release if didn't get lock2
        //             }
        //         }
        //     }
        //     Thread.sleep(10);  // Backoff
        // }
        // return false;
        
        throw new NotImplementedException("Implement using tryLock with timeout");
    }

    public void releaseBothLocks() {
        if (lock2.isHeldByCurrentThread()) lock2.unlock();
        if (lock1.isHeldByCurrentThread()) lock1.unlock();
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Use tryLock with timeout for safe lock acquisition."
        );
    }
}
