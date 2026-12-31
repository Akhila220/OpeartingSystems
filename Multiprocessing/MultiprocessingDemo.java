import java.util.concurrent.*;

public class MultiprocessingDemo {

    public static void main(String[] args) {

        int cores = Runtime.getRuntime().availableProcessors();

        System.out.println("Available processors: " + cores);

        ExecutorService executor =
                Executors.newFixedThreadPool(4);

        for (int i = 1; i <= 4; i++) {

            final int taskId = i;

            executor.submit(() -> {

                long sum = 0;

                for (long j = 0; j < 100_000_000L; j++) {
                    sum += j;
                }

                System.out.println(
                    "Task " + taskId +
                    " completed by " +
                    Thread.currentThread().getName()
                );
            });
        }

        executor.shutdown();
    }
}
/*
Understand what is happening
1. availableProcessors() reports the number of processors available to the JVM.
2. newFixedThreadPool(4) creates a pool with four worker threads.
3. Four tasks are submitted.
4. Each task performs CPU-intensive work.
5. The OS schedules the underlying threads onto CPU cores.
If your machine has four available cores, the tasks may execute in parallel.

If only one core is available, they can still make concurrent progress through scheduling, but cannot execute simultaneously.

Very important: This is a Java multithreading demonstration of how an OS can schedule work across CPU cores. It is not a literal implementation of the OS multiprocessing scheduler. Java threads are not the same thing as separate OS processes.

*/