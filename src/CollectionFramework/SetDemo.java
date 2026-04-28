/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package CollectionFramework;

/*
 * Topic: Set in the Collection Framework.
 * Important 1: Set does not allow duplicates, so it is useful when uniqueness matters.
 * Important 2: LinkedHashSet preserves insertion order while still giving you set behavior.
 */
import java.util.LinkedHashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
        Set<String> technologies = new LinkedHashSet<>();
        technologies.add("Java");
        technologies.add("Spring");
        technologies.add("SQL");
        technologies.add("Java");

        System.out.println("Unique technologies: " + technologies);
        System.out.println("Contains Spring: " + technologies.contains("Spring"));
    }
}
