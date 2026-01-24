package com.concurrency.learning.concepts.thread_confinement;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: IMMUTABLE OBJECTS                                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Create an immutable class                                        ║
 * ║                                                                               ║
 * ║  IMMUTABILITY RULES:                                                          ║
 * ║  1. All fields must be final                                                  ║
 * ║  2. No setter methods                                                         ║
 * ║  3. Class should be final (or all methods final)                            ║
 * ║  4. Defensive copies for mutable parameters and returns                     ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Add final to ImmutableMessage class                                       ║
 * ║  2. Add final to all fields                                                   ║
 * ║  3. Remove all setter methods                                                 ║
 * ║  4. Add defensive copies in constructor and getters                          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadConfinementExercise2 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Make this class immutable
     * 
     * Fix these issues:
     * 1. Add 'final' to the class declaration
     * 2. Add 'final' to all fields
     * 3. Remove setSender() and setContent() methods
     * 4. Constructor: defensive copy for timestamp and tags
     * 5. Getters: defensive copy for timestamp and tags
     */
    public class ImmutableMessage {  // TODO: add 'final' keyword
        private String sender;       // TODO: add 'final'
        private String content;      // TODO: add 'final'
        private Date timestamp;      // TODO: add 'final'
        private List<String> tags;   // TODO: add 'final'

        public ImmutableMessage(String sender, String content, Date timestamp, List<String> tags) {
            this.sender = sender;
            this.content = content;
            this.timestamp = timestamp;  // TODO: new Date(timestamp.getTime())
            this.tags = tags;            // TODO: new ArrayList<>(tags)
        }

        // TODO: Remove these setters!
        public void setSender(String sender) { this.sender = sender; }
        public void setContent(String content) { this.content = content; }

        public String getSender() { return sender; }
        public String getContent() { return content; }
        public Date getTimestamp() { return timestamp; }       // TODO: return new Date(timestamp.getTime())
        public List<String> getTags() { return tags; }         // TODO: return new ArrayList<>(tags)
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Make ImmutableMessage class final
     * 2. Add 'final' keyword to all fields
     * 3. Remove setSender() and setContent() methods
     * 4. Add defensive copies in constructor and getters for Date and List
     * 5. Uncomment the code below
     */
    public ExerciseResponse execute() {
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after making ImmutableMessage truly immutable
        // ─────────────────────────────────────────────────────────────────────
        // Date originalDate = new Date();
        // List<String> originalTags = new ArrayList<>(Arrays.asList("tag1", "tag2"));
        // ImmutableMessage msg = new ImmutableMessage("Alice", "Hello", originalDate, originalTags);
        // 
        // // Check immutability using reflection
        // Class<?> msgClass = msg.getClass();
        // 
        // // Check if all fields are final
        // boolean allFieldsFinal = true;
        // for (Field field : msgClass.getDeclaredFields()) {
        //     if (!Modifier.isFinal(field.getModifiers()) && !field.getName().startsWith("this$")) {
        //         allFieldsFinal = false;
        //         break;
        //     }
        // }
        // 
        // // Check for setter methods
        // boolean hasSetters = false;
        // for (Method method : msgClass.getDeclaredMethods()) {
        //     if (method.getName().startsWith("set")) {
        //         hasSetters = true;
        //         break;
        //     }
        // }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Make ImmutableMessage truly immutable. " +
            "Add 'final' to class and fields, remove setters, add defensive copies. " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("allFieldsFinal", allFieldsFinal);
        result.put("noSetters", !hasSetters);
        result.put("testMessage", "Sender: " + msg.getSender() + ", Content: " + msg.getContent());
        
        boolean success = allFieldsFinal && !hasSetters;
        
        return new ExerciseResponse(
            "Thread Confinement Exercise 2",
            "Create an immutable class",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Your class is properly immutable!" 
                    : hasSetters ? "Remove the setter methods for true immutability." : "Check all immutability rules.",
            Arrays.asList("immutability", "final", "defensive copy", "thread safety")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Add 'final' to class: public final class ImmutableMessage",
            "HINT 2: Add 'final' to fields: private final String sender;",
            "HINT 3: Remove setSender() and setContent() methods entirely",
            "HINT 4: Constructor: this.timestamp = new Date(timestamp.getTime())",
            "HINT 5: Constructor: this.tags = new ArrayList<>(tags)",
            "HINT 6: Getter: return new Date(timestamp.getTime())"
        );
    }

    private String getCodeTemplate() {
        return """
            public final class ImmutableMessage {
                private final String sender;
                private final String content;
                private final Date timestamp;
                private final List<String> tags;
                
                public ImmutableMessage(String sender, String content, Date timestamp, List<String> tags) {
                    this.sender = sender;
                    this.content = content;
                    this.timestamp = new Date(timestamp.getTime());  // Defensive copy
                    this.tags = new ArrayList<>(tags);               // Defensive copy
                }
                
                // No setters!
                
                public String getSender() { return sender; }
                public String getContent() { return content; }
                public Date getTimestamp() { return new Date(timestamp.getTime()); }  // Defensive copy
                public List<String> getTags() { return new ArrayList<>(tags); }       // Defensive copy
            }
            """;
    }
}
