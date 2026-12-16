package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/** Учебный каркас: оба метода реализует студент в ЛР 8. */
public final class BatchProcessor<T, R> {

    public List<TaskResult<R>> processSequentially(
            List<T> inputs,
            TaskFunction<T, R> function) {

        List<TaskResult<R>> results = new ArrayList<>();

        for (int i = 0; i < inputs.size(); i++) {
            T input = inputs.get(i);
            try {
                R value = function.apply(input);
                results.add(TaskResult.success(i, value));
            } catch (Exception e) {
                results.add(TaskResult.failure(i, e));
            }
        }
        return results;
    }

    public List<TaskResult<R>> processConcurrently(
            List<T> inputs,
            TaskFunction<T, R> function,
            ExecutorService executor) throws InterruptedException {

        List<Future<TaskResult<R>>> futures = new ArrayList<>();

        // 1. Create a Callable for each input and submit it
        for (int i = 0; i < inputs.size(); i++) {
            final int index = i;
            final T input = inputs.get(i);

            Callable<TaskResult<R>> task = () -> {
                try {
                    R value = function.apply(input);
                    return TaskResult.success(index, value);
                } catch (Exception e) {
                    return TaskResult.failure(index, e);
                }
            };

            futures.add(executor.submit(task));
        }

        // 2. Collect results in input order
        List<TaskResult<R>> results = new ArrayList<>();
        for (int i = 0; i < futures.size(); i++) {
            Future<TaskResult<R>> future = futures.get(i);
            try {
                results.add(future.get());
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                Exception exception = (cause instanceof Exception)
                        ? (Exception) cause
                        : new RuntimeException(cause);
                results.add(TaskResult.failure(i, exception));
            }
        }

        return results;
    }
}