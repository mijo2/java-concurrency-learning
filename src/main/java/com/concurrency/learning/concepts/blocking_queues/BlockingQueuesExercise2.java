package com.concurrency.learning.concepts.blocking_queues;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: PRIORITYBLOCKINGQUEUE JOB SCHEDULER                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement a priority-based job scheduler                         ║
 * ║                                                                               ║
 * ║  YOUR TASK (look for the TODO sections below):                                ║
 * ║  1. Implement compareTo() in Job class for priority ordering                 ║
 * ║  2. Use PriorityBlockingQueue for job storage                                ║
 * ║  3. Implement scheduleJob() using put()                                       ║
 * ║  4. Implement getNextJob() using take()                                       ║
 * ║                                                                               ║
 * ║  NOTE: Lower priority number = higher priority (1 is highest)                ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class BlockingQueuesExercise2 {

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION STARTS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Implement compareTo for priority ordering
     * Lower priority number = higher priority
     */
    public static class Job implements Comparable<Job> {
        private final String name;
        private final int priority;

        public Job(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }

        // TODO: Implement comparison - lower priority number comes first
        // Use Integer.compare(this.priority, other.priority)
        @Override
        public int compareTo(Job other) {
            return 0;  // Replace with your implementation
        }

        public String getName() { return name; }
        public int getPriority() { return priority; }
    }

    /**
     * TODO: Complete this job scheduler class
     * 
     * STEP 1: Add PriorityBlockingQueue<Job> field
     * STEP 2: Implement scheduleJob() using put()
     * STEP 3: Implement getNextJob() using take()
     */
    public class JobScheduler {
        // TODO: Add PriorityBlockingQueue<Job> jobQueue = new PriorityBlockingQueue<>();
        private final List<Job> processedJobs = Collections.synchronizedList(new ArrayList<>());

        // TODO: Schedule a job using put()
        public void scheduleJob(Job job) throws InterruptedException {
            // Your implementation here
        }

        // TODO: Get next highest priority job using take()
        // Remember to add to processedJobs
        public Job getNextJob() throws InterruptedException {
            // Your implementation here
            return null;
        }

        public List<Job> getProcessedJobs() { return processedJobs; }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // YOUR IMPLEMENTATION ENDS HERE
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * TODO: Complete the execute method
     * 
     * 1. Implement compareTo() in Job class using Integer.compare
     * 2. Add PriorityBlockingQueue<Job> field to JobScheduler
     * 3. Implement scheduleJob() using put()
     * 4. Implement getNextJob() using take()
     * 5. Uncomment the code below
     */
    public ExerciseResponse execute() {
        JobScheduler scheduler = new JobScheduler();
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the code below after implementing Job and JobScheduler
        // ─────────────────────────────────────────────────────────────────────
        // try {
        //     // Schedule jobs with different priorities (out of order)
        //     scheduler.scheduleJob(new Job("Low priority task", 3));
        //     scheduler.scheduleJob(new Job("Urgent task", 1));
        //     scheduler.scheduleJob(new Job("Medium priority task", 2));
        //     
        //     // Process all jobs - should come out in priority order
        //     Job first = scheduler.getNextJob();
        //     Job second = scheduler.getNextJob();
        //     Job third = scheduler.getNextJob();
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }
        
        // Remove this line after implementing:
        throw new NotImplementedException(
            "Exercise 2: Implement compareTo() in Job, add PriorityBlockingQueue to JobScheduler, " +
            "implement scheduleJob() with put() and getNextJob() with take(), " +
            "then uncomment the code below."
        );
        
        // ─────────────────────────────────────────────────────────────────────
        // TODO: Uncomment the result code below after implementing
        // ─────────────────────────────────────────────────────────────────────
        /*
        List<Job> processed = scheduler.getProcessedJobs();
        
        Map<String, Object> result = new HashMap<>();
        result.put("firstProcessed", first.getName() + " (priority " + first.getPriority() + ")");
        result.put("secondProcessed", second.getName() + " (priority " + second.getPriority() + ")");
        result.put("thirdProcessed", third.getName() + " (priority " + third.getPriority() + ")");
        result.put("totalProcessed", processed.size());
        
        boolean success = first.getPriority() == 1 && second.getPriority() == 2 && third.getPriority() == 3;
        
        return new ExerciseResponse(
            "Blocking Queues Exercise 2",
            "Implement a priority-based job scheduler using PriorityBlockingQueue",
            "INTERMEDIATE",
            getHints(),
            getCodeTemplate(),
            result,
            success,
            success ? "Perfect! Jobs are processed in priority order!" 
                    : "Jobs not in correct priority order. Expected priorities 1, 2, 3 but got: " + 
                      first.getPriority() + ", " + second.getPriority() + ", " + third.getPriority(),
            Arrays.asList("PriorityBlockingQueue", "Comparable", "priority scheduling")
        );
        */
    }

    private List<String> getHints() {
        return Arrays.asList(
            "HINT 1: In compareTo(): return Integer.compare(this.priority, other.priority)",
            "HINT 2: Add field: private final PriorityBlockingQueue<Job> jobQueue = new PriorityBlockingQueue<>()",
            "HINT 3: In scheduleJob(): jobQueue.put(job)",
            "HINT 4: In getNextJob(): Job job = jobQueue.take(); processedJobs.add(job); return job;"
        );
    }

    private String getCodeTemplate() {
        return """
            public static class Job implements Comparable<Job> {
                @Override
                public int compareTo(Job other) {
                    return Integer.compare(this.priority, other.priority);
                }
            }
            
            public class JobScheduler {
                private final PriorityBlockingQueue<Job> jobQueue = new PriorityBlockingQueue<>();
                
                public void scheduleJob(Job job) throws InterruptedException {
                    jobQueue.put(job);
                }
                
                public Job getNextJob() throws InterruptedException {
                    Job job = jobQueue.take();
                    processedJobs.add(job);
                    return job;
                }
            }
            """;
    }
}
