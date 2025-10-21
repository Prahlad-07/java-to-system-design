package OOP.Interfaces;
/*
  contract between two classes has been decided with the help of the interfaces;
  it also works as a blueprint like the abstract class;
*/
public class InterfacesDemo {
    public static void main(String[] args) {
//        ElectricCar e1 = new ElectricCar();
//        e1.applyBreaks();
//        e1.turnLeft();
        CarControl myCar1 = new ElectricCar();
        CarControl myCar2= new SportsCar();
        myCar2.accelerate();
        myCar2.applyBreaks();
        myCar1.turnLeft();
    }
}
