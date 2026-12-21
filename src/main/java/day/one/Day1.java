package day.one;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 {
    private final List<Integer> input;

    public Day1(List<Integer> input) {
        this.input = input;
    }

    public long solve(Comparator<Map.Entry<Integer, Long>> comparator) {
        Map<Integer, Long> frequencyByValue = input.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        OptionalInt result = frequencyByValue.entrySet().stream()
                .sorted(comparator)
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce((left, right) -> left * right);
        return result.getAsInt();
    }
}
