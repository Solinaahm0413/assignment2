
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CarController {

    private final int delay = 50;
    private final Timer timer = new Timer(delay, new TimerListener());

    private final CarModel model;
    private final CarView view;

    public CarController(CarModel model, CarView view) {
        this.model = model;
        this.view = view;

        // Register the view as an observer of the model
        model.addListener(view);
        view.modelUpdated(model.getCars());

        // Connect the buttons to controller actions
        view.addGasListener(e -> gas(view.getGasAmount()));
        view.addBrakeListener(e -> brake(view.getGasAmount()));
        view.addTurnLeftListener(e -> turnLeft());
        view.addTurnRightListener(e -> turnRight());
        view.addStartListener(e -> startEngine());
        view.addStopListener(e -> stopEngine());
        view.addTurboOnListener(e -> turboOn());
        view.addTurboOffListener(e -> turboOff());
        view.addAddCarListener(e -> addCar());
        view.addRemoveCarListener(e -> model.removeCar());
    }

    public void startTimer() {
        timer.start();
    }

    // The timer only asks the model to update
    private class TimerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.update();
        }
    }

    void gas(int amount) {
        model.gasAll((double) amount / 100);
    }

    void brake(int amount) {
        model.brakeAll((double) amount / 100);
    }

    void turnLeft() {
        model.turnLeftAll();
    }

    void turnRight() {
        model.turnRightAll();
    }

    void startEngine() {
        model.startAll();
    }

    void stopEngine() {
        model.stopAll();
    }

    void turboOn() {
        model.turboOnAll();
    }

    void turboOff() {
        model.turboOffAll();
    }

    void addCar() {
        Car car;

        if (Math.random() < 0.5) {
            car = new Volvo240();
        } else {
            car = new Saab95();
        }

        car.setPosition(0, 100);
        model.addCar(car);
    }

}
