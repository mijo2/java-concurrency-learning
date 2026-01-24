package com.concurrency.learning.concepts.thread_confinement;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.*;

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
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Create a ThreadLocal<SimpleDateFormat> field                             ║
 * ║  2. Use withInitial() to provide the factory                                 ║
 * ║  3. Implement formatDate() using get().format()                              ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadConfinementExercise1 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // TODO: Create ThreadLocal field
    // private static final ThreadLocal<SimpleDateFormat> dateFormat = 
    //     ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

    /**
     * TODO: Format date using ThreadLocal SimpleDateFormat
     * 
     * Steps:
     * 1. Create the ThreadLocal field above with withInitial()
     * 2. In this method: return dateFormat.get().format(date)
     */
    public String formatDate(Date date) {
        // TODO: return dateFormat.get().format(date);
        return null;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Create ThreadLocal<SimpleDateFormat> field with withInitial()
     * 2. Implement formatDate() using dateFormat.get().format(date)
     * 3. Uncomment the thread code and result code below
     */
    public ExerciseResponse execute() {
        Date testDate = new Date();
        int numThreads = 10;
        List<String> results = Collections.synchronizedList(new ArrayList<>());
        CountDownLatch latch = new CountDownLatch(numThreads);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the thread code below after implementing formatDate()
        // ─────────────────────────────────────────────────────────────────────
        // for (int i = 0; i < numThreads; i++) {
        //     new Thread(() -> {
        //         String formatted = formatDate(testDate);
        //         if (formatted != null) {
        //             results.add(formatted);
        //         }
        //         latch.countDown();
        //     }).start();
        // }
        // 
        // try { latch.await(5, TimeUnit.SECONDS); } catch (InterruptedException e) {}
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Create ThreadLocal<SimpleDateFormat> field with withInitial(), " +
            "implement formatDate() using dateFormat.get().format(date). " +
            "Then uncomment the thread code and result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("testDate", testDate.toString());
        result.put("numThreads", numThreads);
        result.put("formattedResults", results.size());
        result.put("allSameFormat", results.stream().distinct().count() <= 1);
        
        boolean success = results.size() == numThreads && results.stream().distinct().count() == 1;
        
        return new ExerciseResponse(
            "Thread Confinement Exercise 1",
            "Use ThreadLocal for thread-safe date formatting",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! ThreadLocal provides thread-safe formatting!" 
                    : "Not all threads got consistent results.",
            Arrays.asList("ThreadLocal", "withInitial", "SimpleDateFormat", "thread safety")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Create field: private static final ThreadLocal<SimpleDateFormat> dateFormat = ...",
            "HINT 2: Use: ThreadLocal.withInitial(() -> new SimpleDateFormat(\"yyyy-MM-dd HH:mm:ss\"))",
            "HINT 3: In formatDate: return dateFormat.get().format(date);",
            "HINT 4: Each thread gets its own SimpleDateFormat instance automatically"
        );
    }

    private String getCodeTemplate() {
        return """
            private static final ThreadLocal<SimpleDateFormat> dateFormat = 
                ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
            
            public String formatDate(Date date) {
                return dateFormat.get().format(date);
            }
            """;
    }
}
