package com.concurrency.learning;

import com.concurrency.learning.exception.NotImplementedException;
import org.junit.jupiter.api.Assumptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Base class for exercise tests providing common utilities.
 * 
 * Features:
 * - Source code verification (keyword checking)
 * - NotImplementedException detection for skipping
 * - Common assertions for concurrency tests
 */
public abstract class BaseExerciseTest {

    protected static final String SOURCE_BASE_PATH = "src/main/java/";

    /**
     * Reads the source code of a class file.
     * 
     * @param clazz The class whose source to read
     * @return The source code as a string
     */
    protected String readSourceCode(Class<?> clazz) {
        String className = clazz.getName();
        String relativePath = className.replace('.', '/') + ".java";
        Path sourcePath = Paths.get(SOURCE_BASE_PATH, relativePath);
        
        try {
            return Files.readString(sourcePath);
        } catch (IOException e) {
            // Try alternative path for inner classes
            String outerClassName = className.contains("$") 
                ? className.substring(0, className.indexOf('$'))
                : className;
            String outerRelativePath = outerClassName.replace('.', '/') + ".java";
            Path outerSourcePath = Paths.get(SOURCE_BASE_PATH, outerRelativePath);
            
            try {
                return Files.readString(outerSourcePath);
            } catch (IOException e2) {
                throw new RuntimeException("Could not read source file: " + sourcePath, e2);
            }
        }
    }

    /**
     * Verifies that specific keywords are present in the source code.
     * 
     * @param sourceCode The source code to check
     * @param keywords The keywords that should be present
     * @return true if all keywords are found
     */
    protected boolean verifyKeywordsPresent(String sourceCode, String... keywords) {
        for (String keyword : keywords) {
            if (!sourceCode.contains(keyword)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Skips the test if the exercise throws NotImplementedException.
     * Call this at the start of each test to skip unimplemented exercises.
     * 
     * @param exerciseRunner A runnable that executes the exercise
     */
    protected void skipIfNotImplemented(Runnable exerciseRunner) {
        try {
            exerciseRunner.run();
        } catch (NotImplementedException e) {
            Assumptions.assumeTrue(false, 
                "Exercise not implemented yet - skipping test. " +
                "Implement the exercise to run this test.");
        }
    }

    /**
     * Executes the exercise and returns true if NotImplementedException was thrown.
     */
    protected boolean isNotImplemented(Runnable exerciseRunner) {
        try {
            exerciseRunner.run();
            return false;
        } catch (NotImplementedException e) {
            return true;
        }
    }

    /**
     * Asserts that specific concurrency keywords are used in the implementation.
     * 
     * @param clazz The class to check
     * @param description Description of what's being verified
     * @param keywords Required keywords
     */
    protected void assertKeywordsUsed(Class<?> clazz, String description, String... keywords) {
        String sourceCode = readSourceCode(clazz);
        for (String keyword : keywords) {
            if (!sourceCode.contains(keyword)) {
                throw new AssertionError(
                    description + ": Expected keyword '" + keyword + "' not found in " + clazz.getSimpleName() + 
                    ". Make sure you're using the required concurrency construct."
                );
            }
        }
    }

    /**
     * Helper method to run code with a timeout to prevent hanging tests.
     */
    protected void runWithTimeout(Runnable task, long timeoutMillis) throws InterruptedException {
        Thread taskThread = new Thread(task);
        taskThread.start();
        taskThread.join(timeoutMillis);
        
        if (taskThread.isAlive()) {
            taskThread.interrupt();
            throw new AssertionError("Test timed out after " + timeoutMillis + "ms. " +
                "Check for infinite loops or deadlocks in your implementation.");
        }
    }
}
