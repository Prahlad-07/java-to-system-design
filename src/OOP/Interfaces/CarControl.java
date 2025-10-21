package OOP.Interfaces;

public interface CarControl {
    void turnRight();
    void turnLeft();
    void applyBreaks();

    default void accelerate(){
        System.out.println("Radhe Radhe");
    }
}
