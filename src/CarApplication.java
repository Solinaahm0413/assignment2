public class CarApplication {
    public static void main(String[] args) {
        CarModel model = new CarModel();

        // Create the cars at different positions
        Volvo240 volvo = new Volvo240();
        volvo.setPosition(0, 0);

        Saab95 saab = new Saab95();
        saab.setPosition(0, 50);

        model.addCar(volvo);
        model.addCar(saab);

        // Create the view and controller
        CarView view = new CarView("CarSim 1.0");
        CarController cc = new CarController(model, view);
        cc.startTimer();
    }
}