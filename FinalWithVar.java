class Car {
    final int MAX_SPEED = 200;
    int currentSpeed;

    void setSpeed(int speed) {
        if (speed > this.MAX_SPEED) {
            this.currentSpeed = MAX_SPEED;
        }
    }
}

public class FinalWithVar {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.setSpeed(250);
        System.out.println(car1.currentSpeed);
    }
}