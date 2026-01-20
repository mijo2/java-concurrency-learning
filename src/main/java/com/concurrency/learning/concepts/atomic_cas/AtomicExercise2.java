package com.concurrency.learning.concepts.atomic_cas;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: CAS-BASED LOCK-FREE STACK                            ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a lock-free stack using CAS operations                ║
 * ║                                                                               ║
 * ║  LOCK-FREE ALGORITHM:                                                         ║
 * ║  Uses CAS in a retry loop instead of locks for thread safety               ║
 * ║                                                                               ║
 * ║  PUSH ALGORITHM:                                                              ║
 * ║  1. Create new node                                                           ║
 * ║  2. Set new node's next to current head                                      ║
 * ║  3. CAS head from current to new node                                        ║
 * ║  4. If CAS fails, retry from step 2                                          ║
 * ║                                                                               ║
 * ║  POP ALGORITHM:                                                               ║
 * ║  1. Read current head                                                         ║
 * ║  2. If null, return null (empty stack)                                       ║
 * ║  3. CAS head from current to current.next                                    ║
 * ║  4. If CAS fails, retry from step 1                                          ║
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

    public class LockFreeStack<T> {
        private final AtomicReference<Node<T>> head = new AtomicReference<>();

        /**
         * TODO: Implement lock-free push using CAS
         */
        public void push(T value) {
            // Node<T> newNode = new Node<>(value);
            // while (true) {
            //     Node<T> currentHead = head.get();
            //     newNode.next = currentHead;
            //     if (head.compareAndSet(currentHead, newNode)) {
            //         return;  // Success
            //     }
            //     // CAS failed, another thread modified head, retry
            // }
            
            throw new NotImplementedException("Implement lock-free push with CAS");
        }

        /**
         * TODO: Implement lock-free pop using CAS
         */
        public T pop() {
            // while (true) {
            //     Node<T> currentHead = head.get();
            //     if (currentHead == null) {
            //         return null;  // Stack is empty
            //     }
            //     Node<T> newHead = currentHead.next;
            //     if (head.compareAndSet(currentHead, newHead)) {
            //         return currentHead.value;  // Success
            //     }
            //     // CAS failed, retry
            // }
            
            throw new NotImplementedException("Implement lock-free pop with CAS");
        }

        public boolean isEmpty() {
            return head.get() == null;
        }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Implement a lock-free stack using " +
            "AtomicReference and CAS operations."
        );
    }
}
