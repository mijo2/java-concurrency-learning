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

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    public class BankAccount {
        private double balance;
        // TODO: Add a private final lock object
        // private final Object lock = new Object();

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        /**
         * TODO: Make thread-safe using synchronized block
         * Use: synchronized(lock) { balance += amount; }
         */
        public void deposit(double amount) {
            // TODO: Wrap in synchronized(lock) block
            if (amount > 0) {
                balance += amount;
            }
        }

        /**
         * TODO: Make thread-safe using synchronized block
         * Use: synchronized(lock) { ... }
         */
        public boolean withdraw(double amount) {
            // TODO: Wrap in synchronized(lock) block
            if (amount > 0 && balance >= amount) {
                balance -= amount;
                return true;
            }
            return false;
        }

        /**
         * TODO: Make thread-safe using synchronized block
         */
        public double getBalance() {
            // TODO: Wrap in synchronized(lock) block
            return balance;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    // ═══════════════════════════════════════════════════════════════════════════
    // STEP 2: Complete the execute method
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Create threads for deposits and withdrawals, then uncomment result code
     */
    public ExerciseResponse execute() {
        BankAccount account = new BankAccount(1000.0);
        int numDeposits = 100;
        int numWithdrawals = 50;
        double depositAmount = 10.0;
        double withdrawAmount = 10.0;
        CountDownLatch latch = new CountDownLatch(2);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Create and run depositor and withdrawer threads
        // ─────────────────────────────────────────────────────────────────────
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
        
        // Remove this after implementing:
        throw new NotImplementedException(
            "Exercise 2: Add 'private final Object lock = new Object();' field, " +
            "wrap deposit/withdraw/getBalance in synchronized(lock) blocks, " +
            "then create depositor and withdrawer threads. Finally, uncomment the result code."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        try {
            double expectedBalance = 1000 + (numDeposits * depositAmount) - (numWithdrawals * withdrawAmount);
            double actualBalance = account.getBalance();
            
            Map<String, Object> result = new HashMap<>();
            result.put("initialBalance", 1000.0);
            result.put("totalDeposited", numDeposits * depositAmount);
            result.put("totalWithdrawn", numWithdrawals * withdrawAmount);
            result.put("expectedBalance", expectedBalance);
            result.put("actualBalance", actualBalance);
            
            boolean success = Math.abs(actualBalance - expectedBalance) < 0.01;
            
            return new ExerciseResponse(
                "Synchronization Exercise 2",
                "Use synchronized blocks for thread-safe bank account",
                "INTERMEDIATE",
                getHints(),
                getCodeTemplate(),
                result,
                success,
                success ? "Perfect! Your bank account is thread-safe with synchronized blocks!" 
                        : "Race condition! Expected: " + expectedBalance + ", Got: " + actualBalance,
                Arrays.asList("synchronized block", "lock object", "fine-grained locking")
            );
        } catch (Exception e) {
            throw new NotImplementedException("Exercise 2 error: " + e.getMessage());
        }
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Add field: private final Object lock = new Object();",
            "HINT 2: In deposit(): synchronized(lock) { if (amount > 0) balance += amount; }",
            "HINT 3: In withdraw(): synchronized(lock) { ... check and update balance ... }",
            "HINT 4: In getBalance(): synchronized(lock) { return balance; }"
        );
    }

    private String getCodeTemplate() {
        return """
            public class BankAccount {
                private double balance;
                private final Object lock = new Object();
                
                public void deposit(double amount) {
                    synchronized(lock) {
                        if (amount > 0) balance += amount;
                    }
                }
                
                public boolean withdraw(double amount) {
                    synchronized(lock) {
                        if (amount > 0 && balance >= amount) {
                            balance -= amount;
                            return true;
                        }
                        return false;
                    }
                }
                
                public double getBalance() {
                    synchronized(lock) { return balance; }
                }
            }
            """;
    }
}
