package com.concurrency.learning.exception;

/**
 * Exception thrown when an exercise method has not been implemented by the user.
 * 
 * This exception serves as a marker for the unit tests to skip validation
 * of exercises that haven't been completed yet. When a user is working through
 * the exercises, they should replace the throw statement with their implementation.
 * 
 * Usage Example:
 * <pre>
 * public void myExerciseMethod() {
 *     // TODO: Implement this exercise
 *     throw new NotImplementedException("Exercise not implemented yet");
 * }
 * </pre>
 * 
 * Once implemented, the method should look like:
 * <pre>
 * public void myExerciseMethod() {
 *     // Your implementation here
 * }
 * </pre>
 */
public class NotImplementedException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    public NotImplementedException() {
        super("This exercise has not been implemented yet. Replace this with your implementation.");
    }
    
    public NotImplementedException(String message) {
        super(message);
    }
    
    public NotImplementedException(String message, Throwable cause) {
        super(message, cause);
    }
}
