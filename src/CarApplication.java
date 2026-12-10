public class CarApplication {
    public static void main(String[] args) {
        CarModel model = new CarModel();

        // Add your cars to the model here
        model.addCar(new Volvo240());
        model.addCar(new Saab95());

        CarView view = new CarView("CarSim 1.0");
        CarController cc = new CarController(model, view);

        cc.startTimer();
    }
}