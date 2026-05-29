package tasks.task2;

public class Main {
    public static void main(String[] args) {
        Bridge bridge = new Bridge();

        Car[] cars = {
                new Car(1, Direction.NORTH_TO_SOUTH, bridge),
                new Car(2, Direction.NORTH_TO_SOUTH, bridge),
                new Car(3, Direction.SOUTH_TO_NORTH, bridge),
                new Car(4, Direction.SOUTH_TO_NORTH, bridge),
                new Car(5, Direction.NORTH_TO_SOUTH, bridge),
                new Car(6, Direction.SOUTH_TO_NORTH, bridge)
        };

        for (Car car : cars) {
            car.start();
        }
    }
}
