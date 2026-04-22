package OOP;
class Bike {
    String brand;
    String color;
    int speed;
    public  void Ride(){
        System.out.println(brand + " car is driving at speed: " +speed);
    }
    public  Bike(String brand, String color, int speed){
        this.brand = brand;
        this.color =  color;
        this.speed = speed;
    }
//prad
    public void setSpeed(int speed) {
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
        bike.Ride();
    }
}
