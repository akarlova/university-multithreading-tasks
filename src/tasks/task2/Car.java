package tasks.task2;

public class Car extends Thread{
    private final int carId;
    private final Direction direction;
    private final Bridge bridge;

    public Car(int carId, Direction direction, Bridge bridge) {
        this.carId = carId;
        this.direction = direction;
        this.bridge = bridge;
    }

    public int getCarId() {
        return carId;
    }

    public Direction getDirection() {
        return direction;
    }

    @Override
    public void run() {
        try {
            Thread.sleep((long) (Math.random() * 1000));

            bridge.enterBridge(this);

            Thread.sleep((long) (Math.random() * 3000));

            bridge.leaveBridge(this);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Car " + carId + " was interrupted");
        }
    }
}
