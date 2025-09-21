package MultiThreading;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolExecutorExample {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        List<Callable<Integer>> tasks = Arrays.asList(() -> 10 + 2, () -> 50 / 0, () -> 20 * 4);
        try {
            executorService.invokeAll(tasks).forEach(future -> {
                try {
                    System.out.println("Result: " + future.get());
                } catch (ExecutionException | InterruptedException e) {
                    System.err.println("Task failed: " + e.getMessage());
                }
            });
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Execution interrupted: " + e.getMessage());
        } finally {
            executorService.shutdown();
        }

    }
}
