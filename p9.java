package JavaLabPlan;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class p9 {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(3);

        Callable<Integer> factorialTask = () -> {
            int result = 1;
            for (int i = 1; i <= 5; i++) {
                result *= i;
            }
            return result;
        };

        Callable<Integer> squareTask = () -> 12 * 12;

        Callable<Integer> sumTask = () -> {
            int sum = 0;
            for (int i = 1; i <= 10; i++) {
                sum += i;
            }
            return sum;
        };

        try {
            Future<Integer> factorialResult = pool.submit(factorialTask);
            Future<Integer> squareResult = pool.submit(squareTask);
            Future<Integer> sumResult = pool.submit(sumTask);

            System.out.println("Factorial of 5: " + factorialResult.get());
            System.out.println("Square of 12: " + squareResult.get());
            System.out.println("Sum from 1 to 10: " + sumResult.get());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            pool.shutdown();
        }

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        scheduler.schedule(() -> {
            System.out.println("This message appears after a 2-second delay.");
        }, 2, TimeUnit.SECONDS);

        scheduler.shutdown();
    }
}
