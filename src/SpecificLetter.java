import java.util.*;

public class SpecificLetter {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Coconut", "banana", "Corn", "Orange", "cabbage", "Cherry", "apple", "carrot");

        long count = words.stream()
                .filter(s -> s.toLowerCase().startsWith("c"))
                .count();

        System.out.println(count);
    }
}