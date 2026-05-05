class Car {
    String color;
    int speed;

    void drive() {
        System.out.println("Car is moving");
    }
}

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car();

        myCar.color = "Red";
        myCar.speed = 120;

        myCar.drive();
        System.out.println("Color: " + myCar.color);
        System.out.println("Speed: " + myCar.speed);
    }
}