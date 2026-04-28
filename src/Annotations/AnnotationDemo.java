/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package Annotations;

/*
 * Topic: Built-in annotations in Java.
 * Important 1: Annotations add metadata to code and help the compiler or tools understand developer intent.
 * Important 2: Start with `@Override`, `@Deprecated`, and `@FunctionalInterface` because they appear often in normal Java code.
 */
public class AnnotationDemo {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        ParentService service = new ChildService();
        service.printMessage();

        LegacySupport legacySupport = new LegacySupport();
        legacySupport.oldMethod();
    }
}

class ParentService {
    public void printMessage() {
        System.out.println("Parent implementation");
    }
}

class ChildService extends ParentService {
    @Override
    public void printMessage() {
        System.out.println("Child implementation with @Override");
    }
}

class LegacySupport {
    @Deprecated
    public void oldMethod() {
        System.out.println("Deprecated method called");
    }
}
