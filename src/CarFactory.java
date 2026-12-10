public class CarFactory {
    public static Car createVolvoCar() {
        return new Volvo240();
    }
    public static Car createSaabCar(){
        return new Saab95();
    }
}
