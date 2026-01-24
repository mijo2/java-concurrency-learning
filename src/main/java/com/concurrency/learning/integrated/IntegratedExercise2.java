package com.concurrency.learning.integrated;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             INTEGRATED EXERCISE 2: STOCK TRADING SYSTEM                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  CONCEPTS REQUIRED:                                                           ║
 * ║  - ReadWriteLock (price updates vs reads)                                    ║
 * ║  - AtomicLong (trade counter)                                                ║
 * ║  - ConcurrentHashMap (price storage)                                         ║
 * ║  - BlockingQueue (order queue)                                               ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Implement getPrice() using read lock                                      ║
 * ║  2. Implement updatePrice() using write lock                                  ║
 * ║  3. Implement submitOrder() to add to queue                                   ║
 * ║  4. Track trade count with AtomicLong                                         ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class IntegratedExercise2 {

    public enum OrderType { BUY, SELL }

    public static class Order {
        public final String symbol;
        public final OrderType type;
        public final int quantity;
        public final double price;

        public Order(String symbol, OrderType type, int quantity, double price) {
            this.symbol = symbol;
            this.type = type;
            this.quantity = quantity;
            this.price = price;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement the trading system
     * 
     * The fields are provided. Implement the methods:
     * 1. getPrice() - use readLock to safely read price
     * 2. updatePrice() - use writeLock to safely update price
     * 3. submitOrder() - add order to queue
     * 4. executeTrade() - increment trade count
     */
    public class TradingSystem {
        private final ConcurrentHashMap<String, Double> prices = new ConcurrentHashMap<>();
        private final ReadWriteLock priceLock = new ReentrantReadWriteLock();
        private final BlockingQueue<Order> orderQueue = new LinkedBlockingQueue<>();
        private final AtomicLong tradeCount = new AtomicLong(0);

        // TODO: Get price using read lock
        public double getPrice(String symbol) {
            // priceLock.readLock().lock();
            // try {
            //     return prices.getOrDefault(symbol, 0.0);
            // } finally {
            //     priceLock.readLock().unlock();
            // }
            return 0.0;
        }

        // TODO: Update price using write lock
        public void updatePrice(String symbol, double newPrice) {
            // priceLock.writeLock().lock();
            // try {
            //     prices.put(symbol, newPrice);
            // } finally {
            //     priceLock.writeLock().unlock();
            // }
        }

        // TODO: Submit order to queue
        public void submitOrder(Order order) throws InterruptedException {
            // orderQueue.put(order);
        }

        // TODO: Execute a trade (increment counter)
        public void executeTrade(Order order) {
            // Process the order and increment trade count
            // tradeCount.incrementAndGet();
        }

        public long getTradeCount() {
            return tradeCount.get();
        }

        public int getOrderQueueSize() {
            return orderQueue.size();
        }

        public int getPriceCount() {
            return prices.size();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement getPrice() using priceLock.readLock()
     * 2. Implement updatePrice() using priceLock.writeLock()
     * 3. Implement submitOrder() using orderQueue.put()
     * 4. Implement executeTrade() using tradeCount.incrementAndGet()
     * 5. Uncomment the code below
     */
    public ExerciseResponse execute() {
        TradingSystem system = new TradingSystem();
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing TradingSystem methods
        // ─────────────────────────────────────────────────────────────────────
        // try {
        //     system.updatePrice("AAPL", 150.0);
        //     system.updatePrice("GOOGL", 2800.0);
        //     system.updatePrice("MSFT", 300.0);
        //     
        //     system.submitOrder(new Order("AAPL", OrderType.BUY, 100, 150.0));
        //     system.submitOrder(new Order("GOOGL", OrderType.SELL, 50, 2800.0));
        //     
        //     system.executeTrade(new Order("AAPL", OrderType.BUY, 100, 150.0));
        //     system.executeTrade(new Order("GOOGL", OrderType.SELL, 50, 2800.0));
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        // 
        // double aaplPrice = system.getPrice("AAPL");
        // long trades = system.getTradeCount();
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Integrated Exercise 2: Implement getPrice() with readLock, updatePrice() with writeLock, " +
            "submitOrder() with put(), executeTrade() with incrementAndGet(). " +
            "Then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("aaplPrice", aaplPrice);
        result.put("priceCount", system.getPriceCount());
        result.put("tradeCount", trades);
        result.put("orderQueueSize", system.getOrderQueueSize());
        
        boolean pricesSet = system.getPriceCount() >= 3 && aaplPrice == 150.0;
        boolean tradesExecuted = trades >= 2;
        boolean success = pricesSet && tradesExecuted;
        
        return new ExerciseResponse(
            "Integrated Exercise 2",
            "Build a stock trading system with ReadWriteLock",
            "ADVANCED",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Trading system is working correctly!" 
                    : "Some methods not implemented. Prices: " + pricesSet + ", Trades: " + tradesExecuted,
            Arrays.asList("ReadWriteLock", "AtomicLong", "BlockingQueue", "ConcurrentHashMap")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: priceLock.readLock().lock(); try { ... } finally { priceLock.readLock().unlock(); }",
            "HINT 2: priceLock.writeLock().lock(); try { ... } finally { priceLock.writeLock().unlock(); }",
            "HINT 3: orderQueue.put(order);",
            "HINT 4: tradeCount.incrementAndGet();"
        );
    }

    private String getCodeTemplate() {
        return """
            public double getPrice(String symbol) {
                priceLock.readLock().lock();
                try {
                    return prices.getOrDefault(symbol, 0.0);
                } finally {
                    priceLock.readLock().unlock();
                }
            }
            
            public void updatePrice(String symbol, double newPrice) {
                priceLock.writeLock().lock();
                try {
                    prices.put(symbol, newPrice);
                } finally {
                    priceLock.writeLock().unlock();
                }
            }
            
            public void submitOrder(Order order) throws InterruptedException {
                orderQueue.put(order);
            }
            
            public void executeTrade(Order order) {
                tradeCount.incrementAndGet();
            }
            """;
    }
}
