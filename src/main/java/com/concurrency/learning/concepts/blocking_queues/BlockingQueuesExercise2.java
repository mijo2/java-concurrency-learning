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
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Use PriorityBlockingQueue for job storage                               ║
 * ║  2. Jobs with higher priority (lower number) are processed first            ║
 * ║  3. Implement Job class with Comparable                                      ║
 * ║  4. Use put() and take() for thread-safe operations                         ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class BlockingQueuesExercise2 {

    public static class Job implements Comparable<Job> {
        private final String name;
        private final int priority;

        public Job(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }

        // TODO: Implement compareTo for priority ordering
        @Override
        public int compareTo(Job other) {
            // Lower priority number = higher priority
            // return Integer.compare(this.priority, other.priority);
            return 0;
        }

        public String getName() { return name; }
        public int getPriority() { return priority; }
    }

    public class JobScheduler {
        // TODO: Use PriorityBlockingQueue<Job>
        // private final PriorityBlockingQueue<Job> jobQueue = new PriorityBlockingQueue<>();
        private final List<Job> processedJobs = Collections.synchronizedList(new ArrayList<>());

        public void scheduleJob(Job job) throws InterruptedException {
            // jobQueue.put(job);
            throw new NotImplementedException("Implement using PriorityBlockingQueue.put()");
        }

        public Job getNextJob() throws InterruptedException {
            // Job job = jobQueue.take();
            // processedJobs.add(job);
            // return job;
            throw new NotImplementedException("Implement using PriorityBlockingQueue.take()");
        }

        public List<Job> getProcessedJobs() { return processedJobs; }
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Create a priority-based JobScheduler."
        );
    }
}
