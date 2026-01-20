package com.concurrency.learning.concepts.fork_join;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 1: RECURSIVETASK FOR PARALLEL SUM                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement parallel array sum using RecursiveTask                ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Extend RecursiveTask<Long>                                               ║
 * ║  2. Override compute() method                                                ║
 * ║  3. Use threshold to decide when to compute directly vs split               ║
 * ║  4. Use fork() and join() for parallel execution                            ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ForkJoinExercise1 {

    // TODO: Complete this RecursiveTask implementation
    public class ParallelSumTask extends RecursiveTask<Long> {
        private final int[] array;
        private final int start, end;
        private static final int THRESHOLD = 1000;

        public ParallelSumTask(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override
        protected Long compute() {
            // TODO: Implement fork/join parallel sum
            // if (end - start <= THRESHOLD) {
            //     long sum = 0;
            //     for (int i = start; i < end; i++) sum += array[i];
            //     return sum;
            // }
            // int mid = (start + end) / 2;
            // ParallelSumTask left = new ParallelSumTask(array, start, mid);
            // ParallelSumTask right = new ParallelSumTask(array, mid, end);
            // left.fork();
            // return right.compute() + left.join();
            
            throw new NotImplementedException("Implement RecursiveTask.compute()");
        }
    }

    public long parallelSum(int[] array) {
        ForkJoinPool pool = ForkJoinPool.commonPool();
        return pool.invoke(new ParallelSumTask(array, 0, array.length));
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 1 not implemented. Implement RecursiveTask for parallel array sum."
        );
    }
}
