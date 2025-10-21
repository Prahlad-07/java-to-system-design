package OOP.Interfaces;

import java.io.Serializable;

public class ElectricCar implements CarControl, Serializable {
    @Override
    public void turnRight() {
        System.out.println("Electric Right");
    }

    @Override
    public void turnLeft() {
        System.out.println("Electric left");
    }

    @Override
    public void applyBreaks() {
        System.out.println("Electric break");
    }
}
