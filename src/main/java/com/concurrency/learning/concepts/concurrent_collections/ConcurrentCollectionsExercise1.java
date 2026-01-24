package com.concurrency.learning.concepts.concurrent_collections;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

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
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use ConcurrentHashMap for storing word counts                            ║
 * ║  2. Use merge() or compute() for atomic increment                           ║
 * ║  3. Implement getTopWords() to return most frequent words                   ║
 * ║                                                                               ║
 * ║  KEY METHOD: map.merge(key, 1, Integer::sum)                                 ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ConcurrentCollectionsExercise1 {

    public class WordFrequencyCounter {
        // TODO: Use ConcurrentHashMap
        // private final ConcurrentHashMap<String, Integer> wordCounts = new ConcurrentHashMap<>();
        private final Map<String, Integer> wordCounts = new HashMap<>();  // NOT thread-safe!

        /**
         * TODO: Implement atomic word counting
         * Use merge() for atomic increment
         */
        public void addWord(String word) {
            // Thread-safe version:
            // wordCounts.merge(word.toLowerCase(), 1, Integer::sum);
            
            // NOT thread-safe version:
            String lowerWord = word.toLowerCase();
            Integer count = wordCounts.get(lowerWord);
            wordCounts.put(lowerWord, count == null ? 1 : count + 1);
        }

        /**
         * TODO: Add multiple words (e.g., from a sentence)
         */
        public void addWords(String text) {
            // for (String word : text.split("\\s+")) {
            //     if (!word.isEmpty()) {
            //         addWord(word);
            //     }
            // }
            throw new NotImplementedException("Implement addWords");
        }

        public int getCount(String word) {
            return wordCounts.getOrDefault(word.toLowerCase(), 0);
        }

        /**
         * TODO: Get top N most frequent words
         */
        public List<Map.Entry<String, Integer>> getTopWords(int n) {
            // return wordCounts.entrySet().stream()
            //     .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            //     .limit(n)
            //     .toList();
            throw new NotImplementedException("Implement getTopWords");
        }

        public int uniqueWordCount() {
            return wordCounts.size();
        }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Create a thread-safe WordFrequencyCounter " +
            "using ConcurrentHashMap.merge() for atomic counting."
        );
    }
}
