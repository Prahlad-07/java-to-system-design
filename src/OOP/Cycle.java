package OOP;

public class Cycle extends Vehicle {
    private boolean hasCarrier;
    public Cycle(String brand, int speed, boolean hasCarrier){
        super(brand, speed);
        this.hasCarrier  = hasCarrier;
    }
}
