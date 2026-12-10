import java.util.List;
import java.util.ArrayList;

//Class that holds the list of cars
public class CarModel {
    private final List <Car> cars =new ArrayList<>();
    private final List<ModelListener> listeners = new ArrayList<>();

    private final int areaWidth = 800;
    private final int areaHeight = 560;
    private final int carWidth = 100;
    private final int carHeight = 60;

    //adding up to 10 cars
    public void addCar(Car car) {
        if (cars.size() < 10) {
            cars.add(car);//puts a car in
            notifyListeners();
        }
    }

    public void removeCar() {
        if (!cars.isEmpty()) { //Cant remove car if the list of cars is empty
            cars.remove(cars.size() - 1);
            notifyListeners();
        }
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
    // Methods added to implement the observer pattern
    public void addListener(ModelListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(ModelListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        List<Car> currentCars = getCars();

        for (ModelListener listener : new ArrayList<>(listeners)) {
            listener.modelUpdated(currentCars);
        }
    }

    // car controls
    public void gasAll(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
        notifyListeners();
    }

    public void brakeAll(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
        notifyListeners();
    }


    public void startAll() {
        for (Car car : cars){
            car.startEngine();
        }
        notifyListeners();
    }

    public void stopAll() {
        for (Car car:cars) {
            car.stopEngine();
        }
        notifyListeners();
    }

    public void turnRightAll() {
        for (Car car:cars) {
            car.turnRight();
        }
        notifyListeners();
    }

    public void turnLeftAll() {
        for (Car car:cars) {
            car.turnLeft();
        }
        notifyListeners();
    }


    public void turboOnAll() {
        for (Car car : cars) {
            if (car instanceof Turbo t) {
                t.setTurboOn();
            }
        }
        notifyListeners();
    }


    public void turboOffAll() {
        for (Car car : cars) {
            if (car instanceof Turbo t) {
                t.setTurboOff();
            }
        }
        notifyListeners();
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
        notifyListeners();
    }
}
