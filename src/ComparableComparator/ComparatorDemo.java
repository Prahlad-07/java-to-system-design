/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package ComparableComparator;

/*
 * Topic: Comparator for custom sorting.
 * Important 1: Use Comparator when the sorting rule should stay outside the data model.
 * Important 2: Comparator chaining is useful when you need secondary or tertiary sort conditions.
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Prahlad", 88));
        students.add(new Student("Sonal", 95));
        students.add(new Student("Shivamm", 88));

        students.sort(Comparator.comparingInt(Student::marks).reversed()
                .thenComparing(Student::name));

        for (Student student : students) {
            System.out.println(student.name() + " -> " + student.marks());
        }
    }

    private record Student(String name, int marks) {
    }
}
