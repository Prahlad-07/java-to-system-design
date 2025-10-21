package OOP;
record Motorcycle(String brand, int speed){}
/*
it provides constructor , getters and to_string functionality;
it does not provide setters functionality;
 */
public class RecordDemo {
    public static void main(String[] args) {
        Motorcycle motorcycle = new Motorcycle("Pulsor", 120);
    }
}
