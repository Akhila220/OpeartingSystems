public class TimeSharingDemo {

    public static void main(String[] args) {

        Runnable taskA = () -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println(
                    "Application A executing: " + i
                );
            }
        };

        Runnable taskB = () -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println(
                    "Application B executing: " + i
                );
            }
        };

        Thread appA = new Thread(taskA);
        Thread appB = new Thread(taskB);

        appA.start();
        appB.start();
    }
}
/*
Understand the execution
1. new Thread() creates three Java threads.
2. start() makes each thread eligible for execution.
3. The JVM and OS schedule these threads.
4. Thread.sleep() temporarily makes a thread non-runnable, allowing other runnable threads to execute.

*/
