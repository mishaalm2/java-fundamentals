import java.util.List;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.stream.IntStream;

public class StepCounterStats {
    public static void main(String[] args) {

        List<String> workouts = List.of("Run", "Swim", "Bike", "Walk", "Yoga");
        int[] steps = {4500, 8200, 12000, 3000, 15000, 9800, 7600};

        workouts.forEach(System.out::println);

        IntStream stepStream = Arrays.stream(steps);

        int totalSteps = Arrays.stream(steps).sum();
        int maxSteps = Arrays.stream(steps).max().getAsInt();
        int minSteps = Arrays.stream(steps).min().getAsInt();
        double averageSteps = Arrays.stream(steps).average().getAsDouble();

        System.out.println("Total: " + totalSteps);
        System.out.println("Max: " + maxSteps);
        System.out.println("Min: " + minSteps);
        System.out.println("Average: " + averageSteps);

        IntSummaryStatistics stats = Arrays.stream(steps).summaryStatistics();
        System.out.println(stats);

        String formattedDays = IntStream.range(0, steps.length)
                .mapToObj(i -> "Day " + (i+1) + " Steps: " + steps[i])
                .reduce((a, b) -> a + ", " + b)
                .orElse("");

        int activeTotal = Arrays.stream(steps)
                .filter(s -> s > 8000)
                .reduce(0, Integer::sum);

        System.out.println("Active days total: " + activeTotal);

        workouts.stream()
                .filter(w -> w.compareTo("R") > 0)
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);

    }
}
