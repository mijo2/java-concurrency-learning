package com.concurrency.learning.concepts.concurrent_collections;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: COPYONWRITEARRAYLIST EVENT SYSTEM                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement an event listener system using CopyOnWriteArrayList   ║
 * ║                                                                               ║
 * ║  WHY COPYONWRITEARRAYLIST?                                                    ║
 * ║  - Listeners are read (notified) much more often than added/removed         ║
 * ║  - Safe to iterate while listeners are being added/removed                  ║
 * ║  - No ConcurrentModificationException                                        ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use CopyOnWriteArrayList for listener storage                            ║
 * ║  2. Implement addListener() and removeListener()                             ║
 * ║  3. Implement fireEvent() to notify all listeners                           ║
 * ║  4. Ensure thread-safe iteration during notification                        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ConcurrentCollectionsExercise2 {

    public interface EventListener {
        void onEvent(String event);
    }

    public class EventBroadcaster {
        // TODO: Use CopyOnWriteArrayList
        // private final CopyOnWriteArrayList<EventListener> listeners = new CopyOnWriteArrayList<>();
        private final List<EventListener> listeners = new ArrayList<>();  // NOT thread-safe!
        private final List<String> eventLog = Collections.synchronizedList(new ArrayList<>());

        /**
         * TODO: Add a listener (thread-safe)
         */
        public void addListener(EventListener listener) {
            // listeners.add(listener);  // Thread-safe with CopyOnWriteArrayList
            listeners.add(listener);
        }

        /**
         * TODO: Remove a listener (thread-safe)
         */
        public void removeListener(EventListener listener) {
            // listeners.remove(listener);  // Thread-safe with CopyOnWriteArrayList
            listeners.remove(listener);
        }

        /**
         * TODO: Notify all listeners (thread-safe iteration)
         * 
         * With CopyOnWriteArrayList, iteration is safe even if
         * listeners are added/removed during notification.
         */
        public void fireEvent(String event) {
            // for (EventListener listener : listeners) {
            //     try {
            //         listener.onEvent(event);
            //         eventLog.add("Notified listener: " + event);
            //     } catch (Exception e) {
            //         eventLog.add("Listener error: " + e.getMessage());
            //     }
            // }
            throw new NotImplementedException("Implement thread-safe event firing");
        }

        public int getListenerCount() {
            return listeners.size();
        }

        public List<String> getEventLog() {
            return eventLog;
        }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Create an EventBroadcaster using " +
            "CopyOnWriteArrayList for thread-safe listener management."
        );
    }
}
