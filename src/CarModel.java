import java.util.List;
import java.util.ArrayList;

//Class that holds the list of cars
public class CarModel {
    private final List <Car> cars =new ArrayList<>();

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


}
