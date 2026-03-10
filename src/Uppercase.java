import java.util.*;
import java.util.stream.Collectors;

public class Uppercase {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("java", "apple", "amir", "stream");

        List<String> upper = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upper);
    }
}