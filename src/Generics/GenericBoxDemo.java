/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package Generics;

/*
 * Topic: Generics in Java.
 * Important 1: Generics make code reusable without losing type safety.
 * Important 2: They reduce manual casting and help the compiler catch mistakes early.
 */
public class GenericBoxDemo {
    public static void main(String[] args) {
        Box<String> messageBox = new Box<>("Study Java daily");
        Box<Integer> marksBox = new Box<>(95);

        System.out.println("Message: " + messageBox.getValue());
        System.out.println("Marks: " + marksBox.getValue());
    }
}

class Box<T> {
    private final T value;

    Box(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}
