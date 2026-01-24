package com.concurrency.learning.concepts.synchronization;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CountDownLatch;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: SYNCHRONIZED BLOCKS - FINE-GRAINED LOCKING           ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Use synchronized blocks for fine-grained locking                 ║
 * ║                                                                               ║
 * ║  WHY SYNCHRONIZED BLOCKS?                                                     ║
 * ║  - More control over which object is used as the lock                        ║
 * ║  - Can protect only the critical section (better performance)                ║
 * ║  - Can use different locks for different resources                           ║
 * ║                                                                               ║
 * ║  SYNTAX: synchronized(lockObject) { // critical section }                    ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create a BankAccount class with balance management                        ║
 * ║  2. Use synchronized blocks with a private lock object                       ║
 * ║  3. Implement deposit(), withdraw(), and getBalance() safely                 ║
 * ║  4. Test with concurrent deposits and withdrawals                            ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class SynchronizationExercise2 {

    /**
     * TODO: Complete this class with synchronized blocks
     * 
     * REQUIREMENTS:
     * 1. Create a private final lock object
     * 2. Use synchronized(lock) blocks in all methods
     * 3. Ensure deposit, withdraw, and getBalance are thread-safe
     */
    public class BankAccount {
        private double balance;
        // TODO: Create a private final lock object
        // private final Object lock = new Object();

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        // TODO: Make thread-safe using synchronized block
        public void deposit(double amount) {
            // synchronized(lock) {
            if (amount > 0) {
                balance += amount;
            }
            // }
        }

        // TODO: Make thread-safe using synchronized block
        public boolean withdraw(double amount) {
            // synchronized(lock) {
            if (amount > 0 && balance >= amount) {
                balance -= amount;
                return true;
            }
            return false;
            // }
        }

        // TODO: Make thread-safe using synchronized block
        public double getBalance() {
            // synchronized(lock) {
            return balance;
            // }
        }
    }

    public ExerciseResponse execute() {
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION STARTS HERE
        // ═══════════════════════════════════════════════════════════════════
        
        throw new NotImplementedException(
            "Exercise 2 not implemented. Add synchronized blocks to the BankAccount class " +
            "using a private lock object. Test with concurrent transactions."
        );
        
        // TEMPLATE CODE:
        //
        // BankAccount account = new BankAccount(1000.0);
        // int numDeposits = 100;
        // int numWithdrawals = 50;
        // double depositAmount = 10.0;
        // double withdrawAmount = 10.0;
        // 
        // CountDownLatch latch = new CountDownLatch(2);
        // 
        // Thread depositor = new Thread(() -> {
        //     for (int i = 0; i < numDeposits; i++) {
        //         account.deposit(depositAmount);
        //     }
        //     latch.countDown();
        // }, "Depositor");
        // 
        // Thread withdrawer = new Thread(() -> {
        //     for (int i = 0; i < numWithdrawals; i++) {
        //         account.withdraw(withdrawAmount);
        //     }
        //     latch.countDown();
        // }, "Withdrawer");
        // 
        // depositor.start();
        // withdrawer.start();
        // latch.await();
        // 
        // double expectedBalance = 1000 + (numDeposits * depositAmount) - (numWithdrawals * withdrawAmount);
        // double actualBalance = account.getBalance();
        // 
        // Map<String, Object> result = new HashMap<>();
        // result.put("initialBalance", 1000.0);
        // result.put("totalDeposited", numDeposits * depositAmount);
        // result.put("totalWithdrawn", numWithdrawals * withdrawAmount);
        // result.put("expectedBalance", expectedBalance);
        // result.put("actualBalance", actualBalance);
        // 
        // boolean success = Math.abs(actualBalance - expectedBalance) < 0.01;
        // 
        // return new ExerciseResponse(...);
        
        // ═══════════════════════════════════════════════════════════════════
        // YOUR IMPLEMENTATION ENDS HERE
        // ═══════════════════════════════════════════════════════════════════
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: private final Object lock = new Object();",
            "HINT 2: synchronized(lock) { balance += amount; }",
            "HINT 3: All three methods must use the SAME lock object",
            "HINT 4: Use 'final' on the lock to prevent reassignment"
        );
    }
}
