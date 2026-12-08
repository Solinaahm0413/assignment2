void main() {
    // Instance of this class
    CarController cc = new CarController();
    Volvo240 volvo = new Volvo240();
    Saab95 saab = new Saab95();
    saab.setPosition(0, 100);

    cc.model.addCar(volvo);
    cc.model.addCar(saab);

    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.startTimer();
}