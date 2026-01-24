package com.concurrency.learning.concepts.thread_confinement;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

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
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ThreadConfinementExercise2 {

    /**
     * TODO: Make this class immutable
     * 
     * Fix issues:
     * 1. Add final to class
     * 2. Add final to all fields
     * 3. Remove setters
     * 4. Add defensive copy for tags list
     */
    public class ImmutableMessage {
        private String sender;      // TODO: make final
        private String content;     // TODO: make final
        private Date timestamp;     // TODO: make final, defensive copy
        private List<String> tags;  // TODO: make final, defensive copy

        public ImmutableMessage(String sender, String content, Date timestamp, List<String> tags) {
            this.sender = sender;
            this.content = content;
            this.timestamp = timestamp;  // TODO: new Date(timestamp.getTime())
            this.tags = tags;            // TODO: new ArrayList<>(tags)
        }

        // TODO: Remove setters
        public void setSender(String sender) { this.sender = sender; }
        public void setContent(String content) { this.content = content; }

        public String getSender() { return sender; }
        public String getContent() { return content; }
        public Date getTimestamp() { return timestamp; }  // TODO: defensive copy
        public List<String> getTags() { return tags; }    // TODO: defensive copy
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Make the ImmutableMessage class truly immutable."
        );
    }
}
