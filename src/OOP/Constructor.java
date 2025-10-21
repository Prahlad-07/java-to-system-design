package OOP;

public class Constructor {
    String brand;
    String color;
    int speed;
    public  void drive(){
        System.out.println(brand + " car is driving at speed: " +speed);
    }
    public  Constructor(){
        System.out.println("Constructor  Called");
        brand = "Toyota";
        speed = 100;
        color = "Red";
    }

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
