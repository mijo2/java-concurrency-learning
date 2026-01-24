package com.concurrency.learning.concepts.concurrent_collections;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;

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
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Change ArrayList to CopyOnWriteArrayList                                  ║
 * ║  2. Implement addListener() to add listener to list                          ║
 * ║  3. Implement removeListener() to remove listener from list                  ║
 * ║  4. Implement fireEvent() to notify all listeners                            ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ConcurrentCollectionsExercise2 {

    public interface EventListener {
        void onEvent(String event);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete this event broadcaster class
     * 
     * STEP 1: Change ArrayList to CopyOnWriteArrayList
     * STEP 2: Implement addListener() to add to the list
     * STEP 3: Implement removeListener() to remove from the list
     * STEP 4: Implement fireEvent() to iterate and notify all listeners
     */
    public class EventBroadcaster {
        // TODO: Change to CopyOnWriteArrayList for thread-safe iteration
        private final List<EventListener> listeners = new ArrayList<>();  // NOT thread-safe!
        private final List<String> eventLog = Collections.synchronizedList(new ArrayList<>());

        // TODO: Add listener to the list
        public void addListener(EventListener listener) {
            // Your implementation here
        }

        // TODO: Remove listener from the list
        public void removeListener(EventListener listener) {
            // Your implementation here
        }

        // TODO: Notify all listeners of the event
        // Iterate over listeners and call onEvent(event) on each
        public void fireEvent(String event) {
            // Your implementation here
        }

        public int getListenerCount() {
            return listeners.size();
        }

        public List<String> getEventLog() {
            return eventLog;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Change listeners from ArrayList to CopyOnWriteArrayList
     * 2. Implement addListener() to add listener to the list
     * 3. Implement removeListener() to remove listener from the list
     * 4. Implement fireEvent() to iterate and notify all listeners
     * 5. Uncomment the thread code and result code below
     */
    public ExerciseResponse execute() {
        EventBroadcaster broadcaster = new EventBroadcaster();
        int numEvents = 10;
        CountDownLatch latch = new CountDownLatch(2);
        List<String> receivedEvents = Collections.synchronizedList(new ArrayList<>());
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing EventBroadcaster
        // ─────────────────────────────────────────────────────────────────────
        // EventListener listener = event -> receivedEvents.add(event);
        // broadcaster.addListener(listener);
        // 
        // Thread eventFirer = new Thread(() -> {
        //     for (int i = 0; i < numEvents; i++) {
        //         broadcaster.fireEvent("Event-" + i);
        //     }
        //     latch.countDown();
        // });
        // 
        // Thread listenerModifier = new Thread(() -> {
        //     EventListener tempListener = event -> {};
        //     for (int i = 0; i < 5; i++) {
        //         broadcaster.addListener(tempListener);
        //         broadcaster.removeListener(tempListener);
        //     }
        //     latch.countDown();
        // });
        // 
        // eventFirer.start();
        // listenerModifier.start();
        // try { latch.await(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Change ArrayList to CopyOnWriteArrayList, " +
            "implement addListener(), removeListener(), and fireEvent(), " +
            "then uncomment the thread code and result code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        Map<String, Object> result = new HashMap<>();
        result.put("eventsReceived", receivedEvents.size());
        result.put("listenerCount", broadcaster.getListenerCount());
        result.put("noConcurrentModificationException", true);
        
        boolean success = receivedEvents.size() == numEvents && broadcaster.getListenerCount() == 1;
        
        return new ExerciseResponse(
            "Concurrent Collections Exercise 2",
            "Implement an event listener system using CopyOnWriteArrayList",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Great job! Your event broadcaster is thread-safe!" 
                    : "Events not correctly broadcast. Expected " + numEvents + " events, got " + receivedEvents.size(),
            Arrays.asList("CopyOnWriteArrayList", "thread-safe iteration", "event listeners", "observer pattern")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: Change 'new ArrayList<>()' to 'new CopyOnWriteArrayList<>()'",
            "HINT 2: In addListener(): listeners.add(listener)",
            "HINT 3: In removeListener(): listeners.remove(listener)",
            "HINT 4: In fireEvent(): for (EventListener l : listeners) { l.onEvent(event); }"
        );
    }

    private String getCodeTemplate() {
        return """
            public class EventBroadcaster {
                private final CopyOnWriteArrayList<EventListener> listeners = new CopyOnWriteArrayList<>();
                
                public void addListener(EventListener listener) {
                    listeners.add(listener);
                }
                
                public void removeListener(EventListener listener) {
                    listeners.remove(listener);
                }
                
                public void fireEvent(String event) {
                    for (EventListener l : listeners) {
                        l.onEvent(event);
                    }
                }
            }
            """;
    }
}
