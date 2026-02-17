import java.util.*;
import java.util.stream.*;

public class StepCounterStats {
    public static void main(String[] args) {
        List<String> workouts = List.of("Run", "Swim", "Bike", "Walk", "Yoga");
        int[] steps = {4500, 8200, 12000, 3000, 15000, 9800, 7600};

        workouts.forEach(System.out::println);

        System.out.println(Arrays.stream(steps).sum());
        System.out.println(Arrays.stream(steps).max().orElse(0));
        System.out.println(Arrays.stream(steps).min().orElse(0));
        System.out.println(Arrays.stream(steps).average().orElse(0.0));

        IntSummaryStatistics stats = Arrays.stream(steps).summaryStatistics();
        System.out.println(stats);

        String formattedLine = IntStream.range(0, steps.length)
                .mapToObj(i -> "Day " + (i + 1) + " Steps: " + steps[i])
                .collect(Collectors.joining(", "));
        System.out.println(formattedLine);

        int activeTotal = Arrays.stream(steps)
                .filter(step -> step > 8000)
                .reduce(0, (a, b) -> a + b);
        System.out.println(activeTotal);

        workouts.stream()
                .filter(w -> w.compareTo("R") > 0)
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);
    }
}
