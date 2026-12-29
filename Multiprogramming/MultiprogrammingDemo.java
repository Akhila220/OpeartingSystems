
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiprogrammingDemo {

    // JOB A: I/O-bound task
    static void readCustomerRecords() {
        try {
            System.out.println("Job A: Started file reading");

            String data = Files.readString(
                Path.of("customers.txt")
            );

            System.out.println("Job A: File reading completed");
            System.out.println("Job A: Data = " + data);

        } catch (Exception e) {
            System.out.println("Job A: Error reading file");
        }
    }

    // JOB B: CPU-bound task
    static void calculateInterest() {
        System.out.println("Job B: Interest calculation started");

        long result = 0;

        for (int i = 1; i <= 100_000_000; i++) {
            result += i;
        }

        System.out.println("Job B: Calculation completed");
        System.out.println("Job B: Result = " + result);
    }

    // JOB C: Another CPU-bound task
    static void generateReport() {
        System.out.println("Job C: Report generation started");

        for (int i = 1; i <= 10; i++) {
            System.out.println("Job C: Generating section " + i);
        }

        System.out.println("Job C: Report completed");
    }

    public static void main(String[] args) {

        ExecutorService executor =
            Executors.newFixedThreadPool(3);

        System.out.println("Bank system started");

        executor.submit(
            MultiprogrammingDemo::readCustomerRecords
        );

        executor.submit(
            MultiprogrammingDemo::calculateInterest
        );

        executor.submit(
            MultiprogrammingDemo::generateReport
        );

        executor.shutdown();
    }
}
