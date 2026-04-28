/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package DesignPatterns.Creational;

/*
 * Topic: Builder Pattern.
 * Problem: Construct a complex object step by step without creating a large telescoping constructor.
 * Core Entities: Product class and nested builder class.
 * Important 1: Builder is helpful when there are many optional fields and readable object creation matters.
 * Important 2: In interviews, explain why builder improves clarity over constructors with many parameters.
 * Interview Focus: This pattern is very common in Java projects and easy to map to real DTO or configuration objects.
 */
public class BuilderPatternDemo {
    public static void main(String[] args) {
        UserProfile profile = new UserProfile.Builder("Prahlad", "prahlad@example.com")
                .city("Lucknow")
                .experienceYears(1)
                .skills("Java, SQL, System Design")
                .build();

        System.out.println(profile);
    }
}

final class UserProfile {
    private final String name;
    private final String email;
    private final String city;
    private final int experienceYears;
    private final String skills;

    private UserProfile(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.city = builder.city;
        this.experienceYears = builder.experienceYears;
        this.skills = builder.skills;
    }

    @Override
    public String toString() {
        return "UserProfile{"
                + "name='" + name + '\''
                + ", email='" + email + '\''
                + ", city='" + city + '\''
                + ", experienceYears=" + experienceYears
                + ", skills='" + skills + '\''
                + '}';
    }

    static class Builder {
        private final String name;
        private final String email;
        private String city = "Unknown";
        private int experienceYears;
        private String skills = "";

        Builder(String name, String email) {
            this.name = name;
            this.email = email;
        }

        Builder city(String city) {
            this.city = city;
            return this;
        }

        Builder experienceYears(int experienceYears) {
            this.experienceYears = experienceYears;
            return this;
        }

        Builder skills(String skills) {
            this.skills = skills;
            return this;
        }

        UserProfile build() {
            return new UserProfile(this);
        }
    }
}
