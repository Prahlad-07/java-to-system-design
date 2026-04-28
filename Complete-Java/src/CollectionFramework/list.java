/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package CollectionFramework;

/*
 * Topic: Java Collection Framework.
 * Important 1: Learn the difference between interfaces like List and concrete classes like ArrayList and LinkedList.
 * Important 2: Choose the collection based on duplicates, ordering, lookup needs, and update patterns.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class list {
    public static void main(String[] args) {
        ListStudyExample.run();
    }
}

final class ListStudyExample {
    static void run() {
        List<String> backlog = new ArrayList<>();
        backlog.add("Design classes");
        backlog.add("Write unit tests");
        backlog.add("Review edge cases");
        backlog.add(1, "Document assumptions");
        backlog.set(0, "Design readable classes");

        System.out.println("ArrayList backlog:");
        printElements(backlog);

        List<String> deploymentQueue = new LinkedList<>(backlog);
        deploymentQueue.remove("Review edge cases");
        deploymentQueue.add("Deploy to staging");

        System.out.println();
        System.out.println("LinkedList deployment queue:");
        printElements(deploymentQueue);

        List<String> immutableChecklist = List.of(
                "Understand the interface",
                "Choose the right implementation",
                "Avoid unnecessary mutation"
        );

        System.out.println();
        System.out.println("Immutable study checklist: " + immutableChecklist);
        System.out.println("First checklist item: " + immutableChecklist.get(0));
    }

    private static void printElements(List<String> items) {
        for (int index = 0; index < items.size(); index++) {
            System.out.println((index + 1) + ". " + items.get(index));
        }
    }
}
