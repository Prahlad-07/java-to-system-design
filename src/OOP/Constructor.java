/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package OOP;

/*
 * Topic: Object-oriented programming in Java.
 * Important 1: Focus on encapsulation, inheritance, abstraction, constructors, and polymorphism one by one.
 * Important 2: The real goal is not theory only, but modeling data and behavior together in clean classes.
 */
public class Constructor {
    private String brand;
    private String color;
    private int speed;

    public void drive() {
        System.out.println(brand + " car is driving at speed: " + speed + " km/h");
    }

    public Constructor() {
        this("Toyota", "Red", 100);
    }

    public Constructor(String brand, String color, int speed) {
        this.brand = brand;
        this.color = color;
        setSpeed(speed);
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getSpeed() {
        return speed;
    }

    public String getColor() {
        return color;
    }

    public String getBrand() {
        return brand;
    }

    public void setSpeed(int speed) {
        if (speed < 0) {
            throw new IllegalArgumentException("Speed cannot be negative.");
        }
        this.speed = speed;
    }
}
