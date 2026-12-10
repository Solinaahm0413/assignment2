import java.awt.*;

public class Saab95 extends Car implements Turbo {

    private boolean turboOn; //turboOn is only used within the sublcass

    public Saab95() {
        super(2, 125, "Saab95", Color.red); //Must be in the same order as Supclass
        turboOn= false;
    }

    public void setTurboOn() {
        turboOn = true;
    }

    public void setTurboOff() {
        turboOn = false;
    }

    @Override
    protected double speedFactor() {
        double turbo = 1;
        if(turboOn) turbo = 1.3;
        return enginePower * 0.01 * turbo;
    }

}