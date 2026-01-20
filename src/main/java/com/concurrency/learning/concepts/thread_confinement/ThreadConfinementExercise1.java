package com.concurrency.learning.concepts.thread_confinement;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: THREADLOCAL USAGE                                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Use ThreadLocal for thread-safe date formatting                 ║
 * ║                                                                               ║
 * ║  WHY THREADLOCAL?                                                             ║
 * ║  SimpleDateFormat is NOT thread-safe! Using it from multiple threads        ║
 * ║  without synchronization causes corrupted output.                            ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create ThreadLocal<SimpleDateFormat>                                    ║
 * ║  2. Use withInitial() to provide factory                                    ║
 * ║  3. Remember to call remove() when done                                     ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadConfinementExercise1 {

    // TODO: Create ThreadLocal for date format
    // private static final ThreadLocal<SimpleDateFormat> dateFormat = 
    //     ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

    /**
     * TODO: Format date using ThreadLocal SimpleDateFormat
     */
    public String formatDate(Date date) {
        // try {
        //     return dateFormat.get().format(date);
        // } finally {
        //     dateFormat.remove();  // Clean up!
        // }
        
        throw new NotImplementedException("Implement using ThreadLocal<SimpleDateFormat>");
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Use ThreadLocal for thread-safe date formatting."
        );
    }
}
