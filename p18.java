package JavaLabPlan;

import java.util.Arrays;
import java.util.List;

public class p18 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 10, 3, 7, 10, 1);

        System.out.println("Even numbers:");
        numbers.stream()
                .filter(number -> number % 2 == 0)
                .forEach(System.out::println);

        System.out.println("\nSquares of numbers:");
        numbers.stream()
                .map(number -> number * number)
                .forEach(System.out::println);

        System.out.println("\nDistinct numbers in sorted order:");
        numbers.stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);

        System.out.println("\nFirst three numbers:");
        numbers.stream().limit(3).forEach(System.out::println);

        System.out.println("\nNumbers after skipping the first three:");
        numbers.stream().skip(3).forEach(System.out::println);

        System.out.println("\nTotal count: " + numbers.stream().count());
        System.out.println("Smallest number: " + numbers.stream().min(Integer::compareTo).orElse(0));
        System.out.println("Largest number: " + numbers.stream().max(Integer::compareTo).orElse(0));
        System.out.println("First even number: "
                + numbers.stream().filter(n -> n % 2 == 0).findFirst().orElse(-1));
        System.out.println("Is any number greater than 9? "
                + numbers.stream().anyMatch(n -> n > 9));
        System.out.println("Sum using reduce: "
                + numbers.stream().reduce(0, Integer::sum));

        int loopSum = 0;
        for (int number : numbers) {
            loopSum += number;
        }

        System.out.println("Sum using a normal loop: " + loopSum);
    }
}
