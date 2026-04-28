/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package CollectionFramework;

/*
 * Topic: Map in the Collection Framework.
 * Important 1: A map stores data in key-value form, and the key should normally be unique.
 * Important 2: LinkedHashMap is a good choice when you want both fast access and insertion order in output.
 */
import java.util.LinkedHashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        Map<String, Integer> marks = new LinkedHashMap<>();
        marks.put("Math", 92);
        marks.put("Java", 96);
        marks.put("System Design", 89);

        System.out.println("Java marks: " + marks.get("Java"));

        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
