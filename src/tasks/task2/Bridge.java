package tasks.task2;

public class Bridge {
    private Direction currentDirection;
    private int carsOnBridge;

    public synchronized void enterBridge(Car car) throws InterruptedException {
        Direction carDirection = car.getDirection();

        while (carsOnBridge > 0 && currentDirection != carDirection) {
            System.out.println("Car " + car.getCarId() + " is waiting. Direction: " + carDirection);
            wait();
        }

        currentDirection = carDirection;
        carsOnBridge++;

        System.out.println("Car " + car.getCarId() + " entered the bridge. Direction: "
                           + carDirection + ". Cars on bridge: " + carsOnBridge);
    }

    public synchronized void leaveBridge(Car car) {
        carsOnBridge--;

        System.out.println("Car " + car.getCarId() + " left the bridge. Direction: "
                           + car.getDirection() + ". Cars on bridge: " + carsOnBridge);

        if (carsOnBridge == 0) {
            currentDirection = null;
            notifyAll();
        }
    }
}
