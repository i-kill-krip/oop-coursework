package task4;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamUtils {

    public static double average(List<Integer> list) {
        return list.stream()
                   .mapToInt(Integer::intValue)
                   .average()
                   .orElse(0.0);
    }

    public static List<String> uppercaseWithPrefix(List<String> list) {
        return list.stream()
                   .map(s -> "_new_" + s.toUpperCase())
                   .collect(Collectors.toList());
    }

    public static List<Integer> squaresOfUnique(List<Integer> list) {
        Map<Integer, Long> counts = list.stream()
                .collect(Collectors.groupingBy(e -> e, LinkedHashMap::new, Collectors.counting()));

        return counts.entrySet().stream()
                     .filter(entry -> entry.getValue() == 1)
                     .map(entry -> entry.getKey() * entry.getKey())
                     .collect(Collectors.toList());
    }

    public static <T> T lastElement(Collection<T> collection) {
        return collection.stream()
                         .reduce((first, second) -> second)
                         .orElseThrow();
    }

    public static int sumOfEven(int[] array) {
        return IntStream.of(array)
                        .filter(value -> value % 2 == 0)
                        .sum();
    }

    public static Map<String, String> firstCharToRest(List<String> list) {
        return list.stream()
                   .filter(s -> !s.isEmpty())
                   .collect(Collectors.toMap(
                           s -> s.substring(0, 1),
                           s -> s.substring(1),
                           (first, second) -> first,
                           LinkedHashMap::new));
    }
}
