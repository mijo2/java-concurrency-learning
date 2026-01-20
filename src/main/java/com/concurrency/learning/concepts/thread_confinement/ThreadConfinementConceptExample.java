package com.concurrency.learning.concepts.thread_confinement;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                   THREAD CONFINEMENT & IMMUTABILITY                          ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  THREAD CONFINEMENT: Data accessible only by one thread needs no sync.      ║
 * ║  IMMUTABILITY: Objects that can't change are inherently thread-safe.        ║
 * ║                                                                               ║
 * ║  CONFINEMENT STRATEGIES:                                                      ║
 * ║  ┌────────────────────┬─────────────────────────────────────────────────────┐║
 * ║  │ Stack Confinement  │ Local variables (automatic, each thread has own)    │║
 * ║  │ ThreadLocal        │ Thread-specific storage (explicit)                  │║
 * ║  │ Single-threaded    │ Access from one thread only (Swing EDT)             │║
 * ║  └────────────────────┴─────────────────────────────────────────────────────┘║
 * ║                                                                               ║
 * ║  IMMUTABLE OBJECTS:                                                           ║
 * ║  - All fields are final                                                       ║
 * ║  - No setters or mutating methods                                           ║
 * ║  - Defensive copies for mutable fields                                       ║
 * ║  - Class is final (or methods are final)                                    ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadConfinementConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "Thread confinement: data accessed by only one thread needs no sync",
            "Stack confinement: local variables are automatically thread-confined",
            "ThreadLocal: provides thread-specific instance of a variable",
            "Immutable objects are inherently thread-safe",
            "Use final fields, no setters, defensive copies for immutability",
            "Java records are immutable by default (Java 14+)"
        );

        String codeExample = """
            // THREADLOCAL - Per-thread storage
            ThreadLocal<SimpleDateFormat> dateFormat = 
                ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd"));
            
            // Each thread gets its own instance
            String formatted = dateFormat.get().format(new Date());
            
            // IMPORTANT: Remove to prevent memory leaks with thread pools
            dateFormat.remove();
            
            // THREADLOCAL with try-finally
            try {
                dateFormat.set(new SimpleDateFormat("MM/dd/yyyy"));
                // Use the format...
            } finally {
                dateFormat.remove();  // Always clean up!
            }
            
            // IMMUTABLE CLASS
            public final class ImmutablePoint {
                private final int x;
                private final int y;
                
                public ImmutablePoint(int x, int y) {
                    this.x = x;
                    this.y = y;
                }
                
                public int getX() { return x; }
                public int getY() { return y; }
                
                // No setters! Return new instance instead
                public ImmutablePoint move(int dx, int dy) {
                    return new ImmutablePoint(x + dx, y + dy);
                }
            }
            
            // JAVA RECORD (Immutable by default)
            public record Point(int x, int y) {
                public Point move(int dx, int dy) {
                    return new Point(x + dx, y + dy);
                }
            }
            
            // DEFENSIVE COPY for mutable fields
            public final class ImmutablePerson {
                private final String name;
                private final Date birthDate;  // Date is mutable!
                
                public ImmutablePerson(String name, Date birthDate) {
                    this.name = name;
                    this.birthDate = new Date(birthDate.getTime());  // Defensive copy
                }
                
                public Date getBirthDate() {
                    return new Date(birthDate.getTime());  // Return copy
                }
            }
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "ThreadLocal memory leaks in thread pools (always remove())",
            "Mutable fields in 'immutable' classes",
            "Returning mutable internal state without defensive copy",
            "Assuming final reference means immutable object"
        );

        List<String> bestPractices = Arrays.asList(
            "Prefer immutable objects - they're inherently thread-safe",
            "Use Java records for simple immutable data classes",
            "Always call ThreadLocal.remove() in finally block",
            "Use InheritableThreadLocal for child thread access",
            "Make classes final to prevent mutable subclasses"
        );

        return new ConceptResponse(
            "Thread Confinement & Immutability",
            "Achieving thread safety without explicit synchronization",
            keyPoints,
            codeExample,
            "Confinement and immutability eliminate the need for synchronization.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/thread-confinement/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        // Demo ThreadLocal
        ThreadLocal<Integer> threadId = ThreadLocal.withInitial(() -> -1);
        Map<String, Integer> threadValues = Collections.synchronizedMap(new HashMap<>());
        
        Thread t1 = new Thread(() -> {
            threadId.set(1);
            threadValues.put(Thread.currentThread().getName(), threadId.get());
            threadId.remove();
        }, "Thread-1");
        
        Thread t2 = new Thread(() -> {
            threadId.set(2);
            threadValues.put(Thread.currentThread().getName(), threadId.get());
            threadId.remove();
        }, "Thread-2");
        
        try {
            t1.start();
            t2.start();
            t1.join();
            t2.join();
            
            result.put("threadLocal_values", threadValues);
            result.put("lesson", "Each thread sees its own value in ThreadLocal");
            
            // Demo immutability
            result.put("immutable_example", "record Point(int x, int y) is immutable");
            result.put("success", true);
            
        } catch (InterruptedException e) {
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
}
