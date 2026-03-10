import java.util.*;
import java.util.stream.Collectors;

public class DescendingOrder {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(434, 2357, 2405, 504, 456, 2034);

        List<Integer> sorted = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(sorted);
    }
}