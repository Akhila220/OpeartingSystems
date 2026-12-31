
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiUserServer {

    public static void main(String[] args) {

        // Server can handle up to 3 tasks concurrently
        ExecutorService server =
                Executors.newFixedThreadPool(3);

        String[] users = {
            "Student A",
            "Student B",
            "Student C"
        };

        for (String user : users) {

            server.submit(() -> {

                System.out.println(
                    user + " sent a request."
                );

                for (int i = 1; i <= 3; i++) {

                    System.out.println(
                        user + " is processing request " + i
                    );

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println(
                    user + "'s requests completed."
                );
            });
        }

        server.shutdown();
    }
}
/*
Understand this implementation
Java element	Meaning
ExecutorService	Manages execution of submitted tasks
newFixedThreadPool(3)	Creates a pool of three worker threads
submit()	Submits a task for execution
Thread.sleep()	Simulates a task waiting
shutdown()	Stops accepting new tasks and allows submitted tasks to finish
Here, three users submit work. The server has three worker threads, so it can process all three tasks concurrently.

But notice something important:

This is application-level concurrency, not a complete implementation of an OS multi-user time-sharing system.

The operating system still schedules the Java worker threads. If the server had only one CPU core, those threads would take turns executing CPU instructions.

If the server had multiple cores, they could execute in parallel.
4. What if 100 users access the server?
Suppose:
- 100 users submit requests.
- Server has 4 CPU cores.
- Java thread pool has 10 worker threads.
The OS can execute at most four ordinary CPU-bound threads simultaneously on those four cores (ignoring SMT). The other runnable threads must wait for CPU time.
Illustrative server execution
Core 1

Worker 1

Executing a user task


Core 2

Worker 2

Executing a user task


Core 3

Worker 3

Executing a user task


Core 4

Worker 4

Executing a user task



Other runnable worker threads take turns as CPU time becomes available.

This is where time-sharing becomes important: the OS scheduler shares processor time among runnable processes and threads.


*/