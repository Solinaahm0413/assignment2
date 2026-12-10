import java.util.List;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    private final int delay = 50;
    private final Timer timer = new Timer(delay, new TimerListener());


    private final CarModel model;  //creates objects from the list of cars in CarModel
    private CarView view;

    public CarController(CarModel model){
        this.model = model;
    }

    public void setView(CarView view) {
        this.view = view;
        model.addListener(view);
        view.modelUpdated(model.getCars());
    }

    public void startTimer() {
        timer.start();
    }

    // The timer only asks the model to update
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            model.update();
        }
    }


    void gas(int amount) {
        model.gasAll((double)amount/100); //no need to create new objects now, we use from CarModel
    }

    void brake(int amount) {
        model.brakeAll((double) amount/100);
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
}


