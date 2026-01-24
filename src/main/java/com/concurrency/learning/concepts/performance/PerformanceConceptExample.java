package com.concurrency.learning.concepts.performance;

import com.concurrency.learning.model.ConceptResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    PERFORMANCE & CONTENTION                                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  CONTENTION: Multiple threads competing for the same lock/resource          ║
 * ║  High contention = poor scalability                                          ║
 * ║                                                                               ║
 * ║  AMDAHL'S LAW:                                                                ║
 * ║  Speedup limited by sequential portion of code                              ║
 * ║  S(n) = 1 / ((1-P) + P/N)  where P = parallel fraction, N = processors     ║
 * ║                                                                               ║
 * ║  OPTIMIZATION STRATEGIES:                                                     ║
 * ║  ┌─────────────────────────────────────────────────────────────────────────┐ ║
 * ║  │ Lock Splitting      │ Multiple locks for independent data              │ ║
 * ║  │ Lock Striping       │ Array of locks, hash to select (ConcurrentHashMap)│ ║
 * ║  │ Lock-free           │ CAS operations, atomic classes                   │ ║
 * ║  │ Wait-free           │ Guaranteed progress for all threads              │ ║
 * ║  │ Reduce scope        │ Minimize time lock is held                       │ ║
 * ║  └─────────────────────────────────────────────────────────────────────────┘ ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class PerformanceConceptExample {

    public ConceptResponse demonstrate() {
        List<String> keyPoints = Arrays.asList(
            "Contention is the main enemy of concurrent scalability",
            "Amdahl's Law limits speedup based on sequential portion",
            "Lock splitting: use different locks for independent data",
            "Lock striping: hash-based lock selection (like ConcurrentHashMap)",
            "LongAdder outperforms AtomicLong under high contention",
            "Minimize lock scope and hold time"
        );

        String codeExample = """
            // PROBLEM: Single lock bottleneck
            class HighContentionCounter {
                private long count;
                public synchronized void increment() { count++; } // All threads compete!
            }
            
            // SOLUTION 1: Atomic (lock-free)
            class AtomicCounter {
                private final AtomicLong count = new AtomicLong();
                public void increment() { count.incrementAndGet(); }
            }
            
            // SOLUTION 2: LongAdder (high-contention counter)
            class ScalableCounter {
                private final LongAdder count = new LongAdder();
                public void increment() { count.increment(); }
                public long getCount() { return count.sum(); }
            }
            
            // LOCK SPLITTING
            class SplitLockCache {
                private final Object readLock = new Object();
                private final Object writeLock = new Object();
                
                public Object get(String key) {
                    synchronized(readLock) { return cache.get(key); }
                }
                public void put(String key, Object value) {
                    synchronized(writeLock) { cache.put(key, value); }
                }
            }
            
            // LOCK STRIPING (simplified)
            class StripedMap<K, V> {
                private static final int STRIPES = 16;
                private final Object[] locks = new Object[STRIPES];
                private final Map<K, V>[] buckets = new Map[STRIPES];
                
                private int stripe(Object key) {
                    return Math.abs(key.hashCode() % STRIPES);
                }
                
                public V get(K key) {
                    int stripe = stripe(key);
                    synchronized(locks[stripe]) {
                        return buckets[stripe].get(key);
                    }
                }
            }
            
            // REDUCE LOCK SCOPE
            class OptimizedProcessor {
                // BAD: Lock held during I/O
                public synchronized void processBad() {
                    Data data = readFromDatabase();  // Slow!
                    process(data);
                    writeToDatabase(data);           // Slow!
                }
                
                // GOOD: Lock only critical section
                public void processGood() {
                    Data data = readFromDatabase();  // No lock
                    synchronized(this) {
                        process(data);               // Short lock
                    }
                    writeToDatabase(data);           // No lock
                }
            }
            """;

        Map<String, Object> executionResult = executeLiveDemo();

        List<String> commonPitfalls = Arrays.asList(
            "Holding locks during I/O operations",
            "Using single lock for unrelated data",
            "Over-synchronizing (every method synchronized)",
            "Hot spots: all threads competing for same lock"
        );

        List<String> bestPractices = Arrays.asList(
            "Use LongAdder instead of AtomicLong for counters",
            "Prefer ConcurrentHashMap over synchronized HashMap",
            "Keep critical sections small and fast",
            "Profile before optimizing - measure contention",
            "Consider lock-free algorithms for hot paths"
        );

        return new ConceptResponse(
            "Performance & Contention",
            "Optimizing concurrent code for scalability",
            keyPoints,
            codeExample,
            "Reducing contention is key to concurrent application performance.",
            executionResult,
            commonPitfalls,
            bestPractices,
            "Now try the exercises: GET /api/performance/exercise1"
        );
    }

    private Map<String, Object> executeLiveDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        
        try {
            int threads = 4;
            int incrementsPerThread = 100000;
            
            // Test AtomicLong
            AtomicLong atomicCounter = new AtomicLong();
            long atomicTime = benchmark(threads, incrementsPerThread, 
                () -> atomicCounter.incrementAndGet());
            
            // Test LongAdder
            LongAdder adderCounter = new LongAdder();
            long adderTime = benchmark(threads, incrementsPerThread,
                () -> adderCounter.increment());
            
            result.put("threads", threads);
            result.put("increments_per_thread", incrementsPerThread);
            result.put("atomicLong_time_ms", atomicTime);
            result.put("atomicLong_final_value", atomicCounter.get());
            result.put("longAdder_time_ms", adderTime);
            result.put("longAdder_final_value", adderCounter.sum());
            result.put("speedup", String.format("%.2fx", (double) atomicTime / adderTime));
            result.put("lesson", "LongAdder is faster under high contention");
            result.put("success", true);
            
        } catch (Exception e) {
            result.put("error", e.getMessage());
            result.put("success", false);
        }
        
        return result;
    }
    
    private long benchmark(int threads, int opsPerThread, Runnable operation) 
            throws InterruptedException {
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(threads);
        
        for (int i = 0; i < threads; i++) {
            new Thread(() -> {
                try {
                    start.await();
                    for (int j = 0; j < opsPerThread; j++) {
                        operation.run();
                    }
                } catch (InterruptedException e) {
                } finally {
                    done.countDown();
                }
            }).start();
        }
        
        long startTime = System.currentTimeMillis();
        start.countDown();
        done.await();
        return System.currentTimeMillis() - startTime;
    }
}
