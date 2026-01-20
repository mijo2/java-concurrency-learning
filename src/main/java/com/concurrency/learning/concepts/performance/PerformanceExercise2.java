package com.concurrency.learning.concepts.performance;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: CHOOSE RIGHT COLLECTION                              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Select the best concurrent collection for the use case         ║
 * ║                                                                               ║
 * ║  SCENARIOS:                                                                   ║
 * ║  1. Frequent reads, rare writes → CopyOnWriteArrayList                      ║
 * ║  2. High-concurrency map → ConcurrentHashMap                                ║
 * ║  3. Sorted concurrent map → ConcurrentSkipListMap                           ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class PerformanceExercise2 {

    // TODO: Choose the right collection for event listeners (read-heavy)
    // private final List<Runnable> listeners = new CopyOnWriteArrayList<>();

    // TODO: Choose the right collection for concurrent cache
    // private final Map<String, Object> cache = new ConcurrentHashMap<>();

    // TODO: Choose the right collection for sorted leaderboard
    // private final Map<String, Integer> leaderboard = new ConcurrentSkipListMap<>();

    public void demonstrateCollectionChoice() {
        throw new NotImplementedException(
            "Choose appropriate concurrent collections for each scenario"
        );
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Choose right concurrent collections."
        );
    }
}
