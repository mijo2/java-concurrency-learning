package com.concurrency.learning.concepts.producer_consumer;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: BLOCKINGQUEUE PRODUCER/CONSUMER                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement producer/consumer using BlockingQueue                 ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Create an ArrayBlockingQueue with capacity 10                           ║
 * ║  2. Producer uses put() to add items                                         ║
 * ║  3. Consumer uses take() to get items                                        ║
 * ║  4. Use poison pill (-1) for shutdown                                        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ProducerConsumerExercise1 {

    // TODO: Create BlockingQueue
    // private final BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
    private int itemsProduced = 0;
    private int itemsConsumed = 0;

    public void runProducerConsumer(int itemCount) throws InterruptedException {
        // TODO: Implement producer and consumer threads
        // Thread producer = new Thread(() -> {
        //     for (int i = 0; i < itemCount; i++) {
        //         queue.put(i);
        //         itemsProduced++;
        //     }
        //     queue.put(-1);  // Poison pill
        // });
        // 
        // Thread consumer = new Thread(() -> {
        //     while (true) {
        //         Integer item = queue.take();
        //         if (item == -1) break;
        //         itemsConsumed++;
        //     }
        // });
        
        throw new NotImplementedException("Implement using BlockingQueue.put() and take()");
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Use ArrayBlockingQueue for producer/consumer."
        );
    }

    public int getItemsProduced() { return itemsProduced; }
    public int getItemsConsumed() { return itemsConsumed; }
}
