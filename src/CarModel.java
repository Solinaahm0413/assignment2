import java.util.List;
import java.util.ArrayList;

//Class that holds the list of cars
public class CarModel {
    private final List <Car> cars =new ArrayList<>();
        private final int areaWidth = 800;
        private final int areaHeight = 560;
        private final int carWidth = 100;
        private final int carHeight = 60;

    public void addCar(Car car) {
        cars.add(car); //puts a car in
    }
    public List<Car> getCars() {
        return cars;
    }

    public void gasAll( double amount){
        for (Car car: cars)
            car.gas(amount);
    }

    public void brakeAll(double amount) {
        for (Car car:cars)
            car.brake(amount);
    }

    public void startAll() {
        for (Car car:cars)
            car.startEngine();
    }

    public void stopAll() {
        for (Car car:cars)
            car.stopEngine();
    }

    public void turnRightAll() {
        for (Car car:cars)
            car.turnRight();
    }

    public void turnLeftAll() {
        for (Car car:cars)
            car.turnLeft();
    }


    public void turboOnAll(){
        for (Car car:cars)
            if (car instanceof Turbo t)
                t.setTurboOn();

    }

    public void turboOffALL(){
        for (Car car:cars) {
            if (car instanceof Turbo t)
                t.setTurboOff();
        }
    }

    public void update() {  //moves the cars and bounces at wall collisions
        for (Car car:cars){
            car.move();
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());

            if (x < 0 || x + carWidth > areaWidth || y < 0 || y + carHeight > areaHeight) {
                car.stopEngine();
                car.invertDirection();

                x = Math.max(0, Math.min(x, areaWidth - carWidth));
                y = Math.max(0, Math.min(y, areaHeight - carHeight));
                car.setPosition(x, y);

                car.startEngine();
            }
        }
    }

}
