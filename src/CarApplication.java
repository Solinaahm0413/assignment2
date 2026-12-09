void main() {
    // Instance of this class
    CarModel model = new CarModel();
    CarController cc = new CarController(model);
    Volvo240 volvo = new Volvo240();
    Saab95 saab = new Saab95();
    saab.setPosition(0, 100);

    model.addCar(volvo);
    model.addCar(saab);

    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.startTimer();
}