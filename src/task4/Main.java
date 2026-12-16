package task4;

import java.io.PrintStream;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        run(System.out);
    }

    public static void run(PrintStream out) {
        out.println("1. average([1, 2, 3, 4, 5]) = " + StreamUtils.average(List.of(1, 2, 3, 4, 5)));
        out.println("   average([]) = " + StreamUtils.average(List.of()));

        out.println("2. uppercaseWithPrefix = "
                + StreamUtils.uppercaseWithPrefix(List.of("hello", "world", "test")));

        out.println("3. squaresOfUnique([1, 2, 3, 2, 4]) = "
                + StreamUtils.squaresOfUnique(List.of(1, 2, 3, 2, 4)));

        out.println("4. lastElement([10, 20, 30]) = " + StreamUtils.lastElement(List.of(10, 20, 30)));
        try {
            StreamUtils.lastElement(List.of());
        } catch (java.util.NoSuchElementException e) {
            out.println("   lastElement([]) -> " + e);
        }

        out.println("5. sumOfEven([1, 2, 3, 4, 5, 6]) = " + StreamUtils.sumOfEven(new int[] {1, 2, 3, 4, 5, 6}));
        out.println("   sumOfEven([1, 3, 5]) = " + StreamUtils.sumOfEven(new int[] {1, 3, 5}));

        Map<String, String> map = StreamUtils.firstCharToRest(List.of("abc", "def", "apple", ""));
        out.println("6. firstCharToRest = " + map);
    }
}
