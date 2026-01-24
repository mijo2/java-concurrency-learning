package com.concurrency.learning.concepts.concurrent_collections;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                         CONCURRENT COLLECTIONS                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  Java provides thread-safe collections designed for concurrent access.      ║
 * ║  These are more efficient than synchronized wrappers for concurrent use.    ║
 * ║                                                                               ║
 * ║  COLLECTION TYPES:                                                            ║
 * ║  ┌─────────────────────────┬────────────────────────────────────────────────┐║
 * ║  │ ConcurrentHashMap       │ High-concurrency map, lock striping            │║
 * ║  │ ConcurrentSkipListMap   │ Sorted concurrent map (like TreeMap)           │║
 * ║  │ CopyOnWriteArrayList    │ Copy on write, best for read-heavy iteration  │║
 * ║  │ ConcurrentLinkedQueue   │ Non-blocking queue                              │║
 * ║  │ ConcurrentLinkedDeque   │ Non-blocking deque                              │║
 * ║  └─────────────────────────┴────────────────────────────────────────────────┘║
 * ║                                                                               ║
 * ║  CONCURRENTHASHMAP SPECIAL METHODS:                                           ║
 * ║  - computeIfAbsent(key, mappingFunction)                                     ║
 * ║  - computeIfPresent(key, remappingFunction)                                  ║
 * ║  - merge(key, value, remappingFunction)                                      ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ConcurrentCollectionsConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "ConcurrentHashMap uses lock striping for high concurrency",
            "CopyOnWriteArrayList creates new array on each write - great for read-heavy scenarios",
            "Never use synchronized wrappers when concurrent collections are available",
            "ConcurrentHashMap.computeIfAbsent() is atomic",
            "Iterators are weakly consistent - may not reflect concurrent modifications",
            "ConcurrentSkipListMap provides sorted concurrent map operations"
        );

        String codeExample = """
            // CONCURRENTHASHMAP - High-performance concurrent map
            ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
            
            // Atomic operations
            map.put("key", 1);
            map.putIfAbsent("key", 2);  // Only if absent
            
            // Atomic compute operations
            map.computeIfAbsent("count", k -> 0);
            map.compute("count", (k, v) -> v == null ? 1 : v + 1);
            map.merge("count", 1, Integer::sum);  // Atomic increment
            
            // Bulk operations (parallel)
            map.forEach(2, (k, v) -> System.out.println(k + "=" + v));
            long sum = map.reduceValues(2, Integer::sum);
            
            // COPYONWRITEARRAYLIST - Copy on write
            CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
            list.add("item");  // Creates new internal array
            
            // Safe iteration while modifying
            for (String item : list) {
                // Can add/remove from list here - iterator uses snapshot
                list.add("new item");
            }
            
            // CONCURRENTSKIPLISTMAP - Sorted concurrent map
            ConcurrentSkipListMap<String, Integer> sortedMap = new ConcurrentSkipListMap<>();
            sortedMap.put("b", 2);
            sortedMap.put("a", 1);
            sortedMap.firstKey();  // Returns "a"
            
            // CONCURRENTLINKEDQUEUE - Non-blocking queue
            ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();
            queue.offer("message");
            String msg = queue.poll();  // Returns null if empty
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Check-then-act is not atomic even with ConcurrentHashMap",
            "size() on ConcurrentHashMap is expensive and approximate",
            "CopyOnWriteArrayList is slow for frequent writes",
            "Iterators are weakly consistent, may miss concurrent changes"
        );

        List<String> bestPractices = Arrays.asList(
            "Use computeIfAbsent/compute/merge for atomic read-modify-write",
            "CopyOnWriteArrayList is ideal for event listeners (read-heavy)",
            "Prefer ConcurrentHashMap over Collections.synchronizedMap()",
            "Use ConcurrentSkipListMap when you need sorted keys"
        );

        return new ConceptResponse(
            "Concurrent Collections",
            "Thread-safe collection classes for concurrent programming",
            keyPoints,
            codeExample,
            "Concurrent collections provide thread-safe operations with high concurrency.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/concurrent-collections/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            // Demo ConcurrentHashMap
            ConcurrentHashMap<String, Integer> wordCount = new ConcurrentHashMap<>();
            String[] words = {"apple", "banana", "apple", "cherry", "banana", "apple"};
            
            for (String word : words) {
                wordCount.merge(word, 1, Integer::sum);
            }
            
            result.put("concurrentHashMap_wordCount", new HashMap<>(wordCount));
            result.put("concurrentHashMap_size", wordCount.size());
            
            // Demo computeIfAbsent
            ConcurrentHashMap<String, List<String>> groupedWords = new ConcurrentHashMap<>();
            for (String word : words) {
                groupedWords.computeIfAbsent(word, k -> new ArrayList<>()).add(word);
            }
            result.put("computeIfAbsent_groups", new HashMap<>(groupedWords));
            
            // Demo CopyOnWriteArrayList
            CopyOnWriteArrayList<String> listeners = new CopyOnWriteArrayList<>();
            listeners.add("Listener1");
            listeners.add("Listener2");
            
            // Safe to iterate while modifying
            List<String> notifiedListeners = new ArrayList<>();
            for (String listener : listeners) {
                notifiedListeners.add(listener);
                listeners.add("NewListener");  // Won't affect current iteration
            }
            
            result.put("copyOnWrite_notified", notifiedListeners);
            result.put("copyOnWrite_final_size", listeners.size());
            result.put("copyOnWrite_lesson", "Iterator saw snapshot, not concurrent additions");
            
            result.put("success", true);
            
        } catch (Exception e) {
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
}
