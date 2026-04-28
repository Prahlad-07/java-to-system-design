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
class Bike {
    private String brand;
    private String color;
    private int speed;

    public Bike(String brand, String color, int speed) {
        this.brand = brand;
        this.color = color;
        setSpeed(speed);
    }

    public void ride() {
        System.out.println(brand + " bike is moving at " + speed + " km/h in " + color + " color.");
    }

    public void setSpeed(int speed) {
        if (speed < 0) {
            throw new IllegalArgumentException("Speed cannot be negative.");
        }
        this.speed = speed;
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
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        Bike bike = new Bike("honda", "white", 130);
        bike.setColor("black");
        bike.ride();
        System.out.println("Bike brand from getter: " + bike.getBrand());
    }
}
