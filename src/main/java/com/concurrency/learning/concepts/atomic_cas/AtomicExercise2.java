package com.concurrency.learning.concepts.atomic_cas;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: CAS-BASED LOCK-FREE STACK                            ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a lock-free stack using CAS operations                ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Implement push() using CAS retry loop                                     ║
 * ║  2. Implement pop() using CAS retry loop                                      ║
 * ║                                                                               ║
 * ║  LOCK-FREE ALGORITHM:                                                         ║
 * ║  Uses CAS in a retry loop instead of locks for thread safety               ║
 * ║                                                                               ║
 * ║  PUSH: loop { oldHead = head.get(); newNode.next = oldHead;                  ║
 * ║               if (head.compareAndSet(oldHead, newNode)) break; }             ║
 * ║                                                                               ║
 * ║  POP:  loop { oldHead = head.get(); if(null) return null;                    ║
 * ║               if (head.compareAndSet(oldHead, oldHead.next)) return value; } ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class AtomicExercise2 {

    public static class Node<T> {
        final T value;
        Node<T> next;
        
        Node(T value) {
            this.value = value;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class LockFreeStack<T> {
        private final AtomicReference<Node<T>> head = new AtomicReference<>();

        /**
         * TODO: Implement lock-free push using CAS retry loop
         * 
         * Algorithm:
         * Node<T> newNode = new Node<>(value);
         * while (true) {
         *     Node<T> oldHead = head.get();
         *     newNode.next = oldHead;
         *     if (head.compareAndSet(oldHead, newNode)) {
         *         return;  // Success!
         *     }
         *     // CAS failed, another thread modified head - retry
         * }
         */
        public void push(T value) {
            // TODO: Implement CAS push
        }

        /**
         * TODO: Implement lock-free pop using CAS retry loop
         * 
         * Algorithm:
         * while (true) {
         *     Node<T> oldHead = head.get();
         *     if (oldHead == null) return null;  // Empty stack
         *     if (head.compareAndSet(oldHead, oldHead.next)) {
         *         return oldHead.value;  // Success!
         *     }
         *     // CAS failed, another thread modified head - retry
         * }
         */
        public T pop() {
            // TODO: Implement CAS pop
            return null;
        }

        public boolean isEmpty() {
            return head.get() == null;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement push() using CAS retry loop
     * 2. Implement pop() using CAS retry loop
     * 3. Uncomment the thread code and result code below
     */
    public ExerciseResponse execute() {
        LockFreeStack<Integer> stack = new LockFreeStack<>();
        int numThreads = 4;
        int pushesPerThread = 100;
        AtomicInteger pushCount = new AtomicInteger(0);
        AtomicInteger popCount = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(numThreads * 2);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the thread code below after implementing push() and pop()
        // ─────────────────────────────────────────────────────────────────────
        // // Pusher threads
        // for (int i = 0; i < numThreads; i++) {
        //     final int threadId = i;
        //     new Thread(() -> {
        //         for (int j = 0; j < pushesPerThread; j++) {
        //             stack.push(threadId * 1000 + j);
        //             pushCount.incrementAndGet();
        //         }
        //         latch.countDown();
        //     }).start();
        // }
        // 
        // // Popper threads (start after a brief delay)
        // try { Thread.sleep(50); } catch (InterruptedException e) {}
        // for (int i = 0; i < numThreads; i++) {
        //     new Thread(() -> {
        //         for (int j = 0; j < pushesPerThread; j++) {
        //             Integer val = stack.pop();
        //             if (val != null) popCount.incrementAndGet();
        //         }
        //         latch.countDown();
        //     }).start();
        // }
        // 
        // try { latch.await(5, TimeUnit.SECONDS); } catch (InterruptedException e) {}
        // while (stack.pop() != null) popCount.incrementAndGet();
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement push() and pop() using CAS retry loops (compareAndSet), " +
            "then uncomment the thread code and result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("totalPushes", pushCount.get());
        result.put("totalPops", popCount.get());
        result.put("stackEmpty", stack.isEmpty());
        
        boolean success = pushCount.get() == popCount.get() && stack.isEmpty();
        
        return new ExerciseResponse(
            "Atomic Exercise 2",
            "Implement lock-free stack using CAS",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! Your lock-free stack works correctly!" 
                    : "Mismatch: pushed " + pushCount.get() + ", popped " + popCount.get(),
            Arrays.asList("AtomicReference", "compareAndSet", "lock-free", "CAS loop")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Node<T> newNode = new Node<>(value);",
            "HINT 2: In push loop: oldHead = head.get(); newNode.next = oldHead;",
            "HINT 3: if (head.compareAndSet(oldHead, newNode)) return;",
            "HINT 4: In pop loop: if (head.compareAndSet(oldHead, oldHead.next)) return oldHead.value;"
        );
    }

    private String getCodeTemplate() {
        return """
            public void push(T value) {
                Node<T> newNode = new Node<>(value);
                while (true) {
                    Node<T> oldHead = head.get();
                    newNode.next = oldHead;
                    if (head.compareAndSet(oldHead, newNode)) {
                        return;
                    }
                }
            }
            
            public T pop() {
                while (true) {
                    Node<T> oldHead = head.get();
                    if (oldHead == null) {
                        return null;
                    }
                    if (head.compareAndSet(oldHead, oldHead.next)) {
                        return oldHead.value;
                    }
                }
            }
            """;
    }
}
