/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package DesignPatterns.Creational;

/*
 * Topic: Singleton Pattern.
 * Problem: Ensure only one shared object exists for a class and provide global access to that object.
 * Core Entities: Singleton class, private constructor, static instance, and public accessor method.
 * Important 1: Singleton is useful for shared configuration or centralized services, but overuse can create hidden dependencies.
 * Important 2: In interviews, explain eager vs lazy initialization and thread safety concerns.
 * Interview Focus: This is one of the first patterns interviewers expect freshers to understand clearly.
 */
public class SingletonPatternDemo {
    public static void main(String[] args) {
        AppConfiguration first = AppConfiguration.getInstance();
        AppConfiguration second = AppConfiguration.getInstance();

        System.out.println("Same object: " + (first == second));
        System.out.println("Environment: " + first.getEnvironment());
    }
}

final class AppConfiguration {
    private static final AppConfiguration INSTANCE = new AppConfiguration();
    private final String environment = "development";

    private AppConfiguration() {
    }

    public static AppConfiguration getInstance() {
        return INSTANCE;
    }

    public String getEnvironment() {
        return environment;
    }
}
