package com.concurrency.learning.concepts.fork_join;

import com.concurrency.learning.exception.NotImplementedException;
import com.concurrency.learning.model.ExerciseResponse;
import org.springframework.stereotype.Service;

import java.util.concurrent.*;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║             EXERCISE 2: RECURSIVEACTION FOR PARALLEL PROCESSING              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║                                                                               ║
 * ║  OBJECTIVE: Implement parallel array transformation using RecursiveAction   ║
 * ║                                                                               ║
 * ║  INSTRUCTIONS:                                                                ║
 * ║  1. Extend RecursiveAction (no return value)                                 ║
 * ║  2. Override compute() method                                                ║
 * ║  3. Use invokeAll() to execute multiple subtasks                            ║
 * ║  4. Transform array elements in-place                                        ║
 * ║                                                                               ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@Service
public class ForkJoinExercise2 {

    public class ParallelTransformTask extends RecursiveAction {
        private final int[] array;
        private final int start, end;
        private static final int THRESHOLD = 1000;

        public ParallelTransformTask(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override
        protected void compute() {
            // TODO: Double each element in parallel
            // if (end - start <= THRESHOLD) {
            //     for (int i = start; i < end; i++) {
            //         array[i] = array[i] * 2;
            //     }
            // } else {
            //     int mid = (start + end) / 2;
            //     invokeAll(
            //         new ParallelTransformTask(array, start, mid),
            //         new ParallelTransformTask(array, mid, end)
            //     );
            // }
            
            throw new NotImplementedException("Implement RecursiveAction.compute()");
        }
    }

    public void parallelTransform(int[] array) {
        ForkJoinPool pool = ForkJoinPool.commonPool();
        pool.invoke(new ParallelTransformTask(array, 0, array.length));
    }

    public ExerciseResponse execute() {
        throw new NotImplementedException(
            "Exercise 2 not implemented. Implement RecursiveAction for parallel transformation."
        );
    }
}
