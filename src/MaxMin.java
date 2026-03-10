import java.util.*;

public class MaxMin {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(58, 88, 14, 39, 82, 23, 42);

        int max = numbers.stream()
                .max(Integer::compare)
                .get();

        int min = numbers.stream()
                .min(Integer::compare)
                .get();

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}