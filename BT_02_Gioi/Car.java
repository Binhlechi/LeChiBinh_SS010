package BT_02_Gioi;
public class Car {
    int currentSpeed = 0;

    public Car() {
    }

    // accelerate mặc định
    public void accelerate() {
        currentSpeed += 10;
        System.out.println("Car accelerates by default: +10 km/h");
    }

    // accelerate với speed
    public void accelerate(int speed) {
        currentSpeed += speed;
        System.out.println("Car accelerates by " + speed + " km/h");
    }

    // accelerate với speed + time
    public void accelerate(int speed, int seconds) {
        int increase = speed * seconds;
        currentSpeed += increase;
        System.out.println("Car accelerates " + increase + " km/h (speed x time)");
    }

    public void printStatus() {
        System.out.println("Current speed: " + currentSpeed + " km/h");
    }
}
