package com.concurrency.learning.concepts.deadlock;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.locks.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: FIX A DEADLOCK                                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Fix the deadlock in the bank transfer scenario                  ║
 * ║                                                                               ║
 * ║  PROBLEM:                                                                     ║
 * ║  transfer(A→B) locks A then B                                                ║
 * ║  transfer(B→A) locks B then A                                                ║
 * ║  This can deadlock!                                                           ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use consistent lock ordering based on account ID                        ║
 * ║  2. Always acquire locks in the same order                                  ║
 * ║  3. Test with concurrent transfers                                          ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class DeadlockExercise1 {

    public static class Account {
        private final int id;
        private int balance;
        private final Object lock = new Object();

        public Account(int id, int balance) {
            this.id = id;
            this.balance = balance;
        }

        public int getId() { return id; }
        public int getBalance() { return balance; }
        public Object getLock() { return lock; }
        
        public void deposit(int amount) { balance += amount; }
        public void withdraw(int amount) { balance -= amount; }
    }

    /**
     * TODO: Fix this method to avoid deadlock
     * Use lock ordering based on account ID
     */
    public void transfer(Account from, Account to, int amount) {
        // DEADLOCK-PRONE VERSION (DO NOT USE):
        // synchronized(from.getLock()) {
        //     synchronized(to.getLock()) {
        //         from.withdraw(amount);
        //         to.deposit(amount);
        //     }
        // }
        
        // TODO: Fix using lock ordering
        // Account first = from.getId() < to.getId() ? from : to;
        // Account second = from.getId() < to.getId() ? to : from;
        // 
        // synchronized(first.getLock()) {
        //     synchronized(second.getLock()) {
        //         from.withdraw(amount);
        //         to.deposit(amount);
        //     }
        // }
        
        throw new NotImplementedException("Fix the deadlock using lock ordering");
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Fix the transfer method to avoid deadlock."
        );
    }
}
