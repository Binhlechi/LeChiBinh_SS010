package BT_02_Gioi;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();

        car.printStatus();

        car.accelerate();
        car.printStatus();

        car.accelerate(20);
        car.printStatus();

        car.accelerate(5, 3);
        car.printStatus();
    }
}
