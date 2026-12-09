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
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private final Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;
    // TODO A list of cars, modify if needed

    private final CarModel model;  //creates objects from the list of cars in CarModel
    public CarController(CarModel model){
        this.model = model;
    }
    public void startTimer() {

        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            model.update();  //moves the cars first
            List<Car> cars= model.getCars(); //this list tells java what's on the lsit(cars in modelcar)
            for (int i = 0; i < cars.size(); i++) { //reads car's position x and y
                Car car = cars.get(i); //gives a car (From list)

                int x = (int) Math.round(car.getX());
                int y = (int) Math.round(car.getY());

                frame.drawPanel.moveit(i, x, y);
            }
            frame.drawPanel.repaint();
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
        model.turboOffALL();
    }
}


