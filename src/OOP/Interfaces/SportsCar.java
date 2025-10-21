package OOP.Interfaces;

public class SportsCar implements CarControl {
    @Override
    public void turnRight() {
        System.out.println("Sports Right");
    }

    @Override
    public void turnLeft() {
        System.out.println("Sports left");
    }

    @Override
    public void applyBreaks() {
        System.out.println("Sports break");
    }
}
