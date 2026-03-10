import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    String group;
    double gpa;

    Student(String name, String group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Diana","A1",3.89),
                new Student("Ulana","A1",3.72),
                new Student("Aigerim","B1",3.66),
                new Student("Amir","B1",2.4),
                new Student("Erzhan","B1",2.9)
        );

        // 8. Group students by group
        Map<String, List<Student>> groups =
                students.stream()
                        .collect(Collectors.groupingBy(s -> s.group));

        // 9. Calculate the average GPA of all students
        double avgGpa =
                students.stream()
                        .mapToDouble(s -> s.gpa)
                        .average()
                        .orElse(0);

        // 10. Find first 3 students with GPA > 3.0
        List<Student> topStudents =
                students.stream()
                        .filter(s -> s.gpa > 3.0)
                        .limit(3)
                        .collect(Collectors.toList());

        // 11. Find how many students who have a GPA greater than 3.5
        long count =
                students.stream()
                        .filter(s -> s.gpa > 3.5)
                        .count();

        System.out.println("Groups: " + groups);
        System.out.println("Average GPA: " + avgGpa);
        System.out.println("First 3 students GPA > 3.0: " + topStudents);
        System.out.println("Students GPA > 3.5: " + count);
    }
}