package com.concurrency.learning.concepts.concurrent_collections;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: CONCURRENTHASHMAP WORD COUNTER                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a thread-safe word frequency counter                   ║
 * ║                                                                               ║
 * ║  SCENARIO:                                                                    ║
 * ║  Multiple threads are processing text documents and counting word           ║
 * ║  frequencies. The counts must be accurate despite concurrent access.        ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Change the map type to ConcurrentHashMap                                  ║
 * ║  2. Implement addWord() using merge() for atomic increment                   ║
 * ║  3. Implement addWords() to split text and add each word                     ║
 * ║  4. Implement getTopWords() to return most frequent words                    ║
 * ║                                                                               ║
 * ║  KEY METHOD: map.merge(key, 1, Integer::sum)                                 ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ConcurrentCollectionsExercise1 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete this word frequency counter class
     * 
     * STEP 1: Change HashMap to ConcurrentHashMap
     * STEP 2: Implement addWord() using merge(word.toLowerCase(), 1, Integer::sum)
     * STEP 3: Implement addWords() to split text and call addWord for each
     * STEP 4: Implement getTopWords() using streams to sort and limit
     */
    public class WordFrequencyCounter {
        // TODO: Change to ConcurrentHashMap for thread-safety
        private final Map<String, Integer> wordCounts = new HashMap<>();  // NOT thread-safe!

        // TODO: Implement atomic word counting
        // Use: wordCounts.merge(word.toLowerCase(), 1, Integer::sum)
        public void addWord(String word) {
            // Your implementation here
        }

        // TODO: Split text by whitespace and add each word
        public void addWords(String text) {
            // Your implementation here
        }

        public int getCount(String word) {
            return wordCounts.getOrDefault(word.toLowerCase(), 0);
        }

        // TODO: Get top N most frequent words
        // Use stream().sorted(comparing by value descending).limit(n)
        public List<Map.Entry<String, Integer>> getTopWords(int n) {
            return new ArrayList<>();  // Replace with your implementation
        }

        public int uniqueWordCount() {
            return wordCounts.size();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Change wordCounts from HashMap to ConcurrentHashMap
     * 2. Implement addWord() using merge() method
     * 3. Implement addWords() to split text and add each word
     * 4. Implement getTopWords() using streams
     * 5. Uncomment the thread code and result code below
     */
    public ExerciseResponse execute() {
        WordFrequencyCounter counter = new WordFrequencyCounter();
        int numThreads = 4;
        String[] texts = {
            "java concurrency is powerful",
            "java threading is important",
            "concurrency in java is essential",
            "java is the best for concurrency"
        };
        CountDownLatch latch = new CountDownLatch(numThreads);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the thread code below after implementing WordFrequencyCounter
        // ─────────────────────────────────────────────────────────────────────
        // for (int i = 0; i < numThreads; i++) {
        //     final int idx = i;
        //     new Thread(() -> {
        //         counter.addWords(texts[idx]);
        //         latch.countDown();
        //     }).start();
        // }
        // 
        // try { latch.await(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Change HashMap to ConcurrentHashMap, " +
            "implement addWord() using merge(), addWords() to split and add, " +
            "then uncomment the thread code and result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        int javaCount = counter.getCount("java");
        int concurrencyCount = counter.getCount("concurrency");
        int uniqueWords = counter.uniqueWordCount();
        
        Map<String, Object> result = new HashMap<>();
        result.put("javaCount", javaCount);
        result.put("concurrencyCount", concurrencyCount);
        result.put("uniqueWordCount", uniqueWords);
        result.put("topWords", counter.getTopWords(3));
        
        boolean success = javaCount == 4 && concurrencyCount == 3 && uniqueWords > 0;
        
        return new ExerciseResponse(
            "Concurrent Collections Exercise 1",
            "Implement a thread-safe word frequency counter using ConcurrentHashMap",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Your ConcurrentHashMap word counter works perfectly!" 
                    : "Word counts incorrect. Expected java=4, concurrency=3. Got java=" + javaCount + ", concurrency=" + concurrencyCount,
            Arrays.asList("ConcurrentHashMap", "merge()", "atomic operations", "thread-safe collections")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Change 'new HashMap<>()' to 'new ConcurrentHashMap<>()'",
            "HINT 2: In addWord(): wordCounts.merge(word.toLowerCase(), 1, Integer::sum)",
            "HINT 3: In addWords(): for (String w : text.split(\"\\\\s+\")) { addWord(w); }",
            "HINT 4: In getTopWords(): Use stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).limit(n)"
        );
    }

    private String getCodeTemplate() {
        return """
            public class WordFrequencyCounter {
                private final ConcurrentHashMap<String, Integer> wordCounts = new ConcurrentHashMap<>();
                
                public void addWord(String word) {
                    wordCounts.merge(word.toLowerCase(), 1, Integer::sum);
                }
                
                public void addWords(String text) {
                    for (String w : text.split("\\\\s+")) {
                        addWord(w);
                    }
                }
                
                public List<Map.Entry<String, Integer>> getTopWords(int n) {
                    return wordCounts.entrySet().stream()
                        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                        .limit(n)
                        .collect(Collectors.toList());
                }
            }
            """;
    }
}
