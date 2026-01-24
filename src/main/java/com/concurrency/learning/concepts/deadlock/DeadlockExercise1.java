package com.concurrency.learning.concepts.deadlock;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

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
 * ║  This WILL deadlock!                                                         ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Implement transfer() with consistent lock ordering                       ║
 * ║  2. Always acquire locks in the same global order (by account ID)           ║
 * ║  3. This prevents the circular wait condition                                ║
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

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement deadlock-free transfer using lock ordering
     * 
     * Algorithm:
     * 1. Determine which account has lower ID: first = lower ID, second = higher ID
     * 2. Lock 'first' account
     * 3. Lock 'second' account
     * 4. Perform transfer (from.withdraw, to.deposit)
     * 5. Release locks automatically (using synchronized blocks)
     */
    public void transfer(Account from, Account to, int amount) {
        // TODO: Determine lock order based on account ID
        // Account first = (from.getId() < to.getId()) ? from : to;
        // Account second = (from.getId() < to.getId()) ? to : from;
        
        // TODO: Lock in consistent order
        // synchronized (first.getLock()) {
        //     synchronized (second.getLock()) {
        //         from.withdraw(amount);
        //         to.deposit(amount);
        //     }
        // }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement transfer() with consistent lock ordering by account ID
     * 2. Always lock the account with lower ID first
     * 3. Use nested synchronized blocks
     * 4. Uncomment the thread code and result code below
     */
    public ExerciseResponse execute() {
        Account accountA = new Account(1, 1000);
        Account accountB = new Account(2, 1000);
        int numTransfers = 100;
        int transferAmount = 10;
        CountDownLatch latch = new CountDownLatch(2);
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the thread code below after implementing transfer()
        // ─────────────────────────────────────────────────────────────────────
        // Thread t1 = new Thread(() -> {
        //     for (int i = 0; i < numTransfers; i++) {
        //         transfer(accountA, accountB, transferAmount);
        //     }
        //     latch.countDown();
        // });
        // 
        // Thread t2 = new Thread(() -> {
        //     for (int i = 0; i < numTransfers; i++) {
        //         transfer(accountB, accountA, transferAmount);
        //     }
        //     latch.countDown();
        // });
        // 
        // t1.start();
        // t2.start();
        // 
        // boolean completed = false;
        // try { completed = latch.await(5, TimeUnit.SECONDS); } catch (InterruptedException e) {}
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 1: Implement transfer() with lock ordering by account ID. " +
            "Always lock the lower ID first to prevent deadlock. " +
            "Then uncomment the thread code and result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        int totalBalance = accountA.getBalance() + accountB.getBalance();
        
        Map<String, Object> result = new HashMap<>();
        result.put("accountABalance", accountA.getBalance());
        result.put("accountBBalance", accountB.getBalance());
        result.put("totalBalance", totalBalance);
        result.put("completedWithoutDeadlock", completed);
        result.put("numTransfersEachDirection", numTransfers);
        
        boolean success = completed && totalBalance == 2000 && 
                         accountA.getBalance() == 1000 && accountB.getBalance() == 1000;
        
        return new ExerciseResponse(
            "Deadlock Exercise 1",
            "Fix deadlock using consistent lock ordering",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Excellent! No deadlock and balances are correct!" 
                    : "Transfers completed but balances are wrong. Expected A=1000, B=1000",
            Arrays.asList("deadlock prevention", "lock ordering", "synchronized", "bank transfer")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Compare account IDs to determine lock order: from.getId() < to.getId()",
            "HINT 2: Account first = lower ID, Account second = higher ID",
            "HINT 3: synchronized (first.getLock()) { synchronized (second.getLock()) { ... } }",
            "HINT 4: This ensures both threads always try to lock accounts in the same order"
        );
    }

    private String getCodeTemplate() {
        return """
            public void transfer(Account from, Account to, int amount) {
                // Determine lock order by ID
                Account first = (from.getId() < to.getId()) ? from : to;
                Account second = (from.getId() < to.getId()) ? to : from;
                
                // Lock in consistent order
                synchronized (first.getLock()) {
                    synchronized (second.getLock()) {
                        from.withdraw(amount);
                        to.deposit(amount);
                    }
                }
            }
            """;
    }
}
