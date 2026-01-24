package com.concurrency.learning.concepts.performance;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: CHOOSE RIGHT COLLECTION                              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Select the best concurrent collection for each use case        ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Event listeners (frequent reads, rare writes)                            ║
 * ║     → Use CopyOnWriteArrayList                                               ║
 * ║  2. Concurrent cache (high read/write concurrency)                          ║
 * ║     → Use ConcurrentHashMap                                                   ║
 * ║  3. Sorted leaderboard (sorted + concurrent)                                 ║
 * ║     → Use ConcurrentSkipListMap                                              ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class PerformanceExercise2 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // TODO: Choose the right collection for event listeners (read-heavy)
    // Change from ArrayList to CopyOnWriteArrayList
    private final List<Runnable> listeners = new ArrayList<>();  // WRONG CHOICE!

    // TODO: Choose the right collection for concurrent cache
    // Change from HashMap to ConcurrentHashMap
    private final Map<String, Object> cache = new HashMap<>();   // WRONG CHOICE!

    // TODO: Choose the right collection for sorted leaderboard
    // Change from TreeMap to ConcurrentSkipListMap
    private final Map<String, Integer> leaderboard = new TreeMap<>();  // WRONG CHOICE!

    /**
     * TODO: Just change the collection types above.
     * The methods below should work once correct collections are used.
     */
    
    public void addListener(Runnable listener) {
        listeners.add(listener);
    }
    
    public void notifyListeners() {
        for (Runnable listener : listeners) {
            listener.run();
        }
    }
    
    public void cacheValue(String key, Object value) {
        cache.put(key, value);
    }
    
    public Object getCached(String key) {
        return cache.get(key);
    }
    
    public void updateScore(String player, int score) {
        leaderboard.put(player, score);
    }
    
    public Map<String, Integer> getLeaderboard() {
        return leaderboard;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Change listeners from ArrayList to CopyOnWriteArrayList
     * 2. Change cache from HashMap to ConcurrentHashMap
     * 3. Change leaderboard from TreeMap to ConcurrentSkipListMap
     * 4. Uncomment the code below
     */
    public ExerciseResponse execute() {
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Change the collection types first, then uncomment the code below
        // ─────────────────────────────────────────────────────────────────────
        // String listenersType = listeners.getClass().getSimpleName();
        // String cacheType = cache.getClass().getSimpleName();
        // String leaderboardType = leaderboard.getClass().getSimpleName();
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Change collection types - " +
            "listeners to CopyOnWriteArrayList, cache to ConcurrentHashMap, " +
            "leaderboard to ConcurrentSkipListMap. Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("listenersCollection", listenersType);
        result.put("cacheCollection", cacheType);
        result.put("leaderboardCollection", leaderboardType);
        result.put("listenersCorrect", listenersType.equals("CopyOnWriteArrayList"));
        result.put("cacheCorrect", cacheType.equals("ConcurrentHashMap"));
        result.put("leaderboardCorrect", leaderboardType.equals("ConcurrentSkipListMap"));
        
        boolean success = listenersType.equals("CopyOnWriteArrayList") &&
                         cacheType.equals("ConcurrentHashMap") &&
                         leaderboardType.equals("ConcurrentSkipListMap");
        
        return new ExerciseResponse(
            "Performance Exercise 2",
            "Choose the right concurrent collection for each scenario",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! You've chosen the optimal collections for each scenario!" 
                    : "Some collections are not optimal. Check the hints for guidance.",
            Arrays.asList("CopyOnWriteArrayList", "ConcurrentHashMap", "ConcurrentSkipListMap")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Listeners = CopyOnWriteArrayList (safe iteration during notification)",
            "HINT 2: Cache = ConcurrentHashMap (high-concurrency read/write)",
            "HINT 3: Leaderboard = ConcurrentSkipListMap (sorted + concurrent)",
            "HINT 4: Just change 'new ArrayList<>()' to 'new CopyOnWriteArrayList<>()', etc."
        );
    }

    private String getCodeTemplate() {
        return """
            // Event listeners - frequent reads, rare writes
            private final List<Runnable> listeners = new CopyOnWriteArrayList<>();
            
            // Concurrent cache - high read/write concurrency
            private final Map<String, Object> cache = new ConcurrentHashMap<>();
            
            // Sorted leaderboard - sorted + concurrent
            private final Map<String, Integer> leaderboard = new ConcurrentSkipListMap<>();
            """;
    }
}
