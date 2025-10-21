package OOP;
import java.util.Date;

public class ObjDemo {
    public static void main(String[] args) {
//        Car car1 = new Car();
//        car1.speed = 100;
//        car1.brand = "Toyota";
//        car1.color = "Red";
//        car1.drive();
//        Date date;

        Constructor constructor  = new Constructor();
        constructor.drive();
       String brand =  constructor.getBrand();
        System.out.println(brand);

    }
}
