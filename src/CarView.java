
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class CarView extends JFrame implements ModelListener {

    public static final int X = 800;
    public static final int Y = 800;

    DrawPanel drawPanel = new DrawPanel(X, Y - 240);

    JPanel controlPanel = new JPanel();
    JPanel gasPanel = new JPanel();

    JSpinner gasSpinner;
    int gasAmount = 50;
    JLabel gasLabel = new JLabel("Amount of gas");

    JButton gas = new JButton("Gas");
    JButton brake = new JButton("Brake");
    JButton turnLeft = new JButton("← Turn left ←");
    JButton turnRight = new JButton("→ Turn right →");
    JButton turboOn = new JButton("Saab Turbo on");
    JButton turboOff = new JButton("Saab Turbo off");

    JButton startEngine = new JButton("Start all cars");
    JButton stopEngine = new JButton("Stop all cars");
    JButton addCar = new JButton("Add car");
    JButton removeCar = new JButton("Remove car");

    // Constructor
    public CarView(String framename) {
        initComponents(framename);
    }

    // The controller uses these methods to attach button listeners

    public void addGasListener(ActionListener listener) {
        gas.addActionListener(listener);
    }

    public void addBrakeListener(ActionListener listener) {
        brake.addActionListener(listener);
    }

    public void addTurnLeftListener(ActionListener listener) {
        turnLeft.addActionListener(listener);
    }

    public void addTurnRightListener(ActionListener listener) {
        turnRight.addActionListener(listener);
    }

    public void addStartListener(ActionListener listener) {
        startEngine.addActionListener(listener);
    }

    public void addStopListener(ActionListener listener) {
        stopEngine.addActionListener(listener);
    }

    public void addTurboOnListener(ActionListener listener) {
        turboOn.addActionListener(listener);
    }

    public void addTurboOffListener(ActionListener listener) {
        turboOff.addActionListener(listener);
    }

    public void addAddCarListener(ActionListener listener) {
        addCar.addActionListener(listener);
    }

    public void addRemoveCarListener(ActionListener listener) {
        removeCar.addActionListener(listener);
    }


    // Gives the controller the current gas amount
    public int getGasAmount() {
        return gasAmount;
    }

    // Receives updates from CarModel through ModelListener
    @Override
    public void modelUpdated(List<Car> cars) {
        drawPanel.showCars(cars);
    }

    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X, Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(gasAmount, 0, 50, 1);

        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
            gasAmount = (int) ((JSpinner) e.getSource()).getValue();
        });

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(2, 4));

        controlPanel.add(gas);
        controlPanel.add(turboOn);
        controlPanel.add(brake);
        controlPanel.add(turboOff);
        controlPanel.add(turnLeft);
        controlPanel.add(turnRight);
        controlPanel.add(addCar);
        controlPanel.add(removeCar);

        controlPanel.setPreferredSize(new Dimension((X / 2) + 4, 200));
        controlPanel.setBackground(Color.CYAN);
        this.add(controlPanel);

        startEngine.setBackground(Color.BLUE);
        startEngine.setForeground(Color.GREEN);
        startEngine.setPreferredSize(new Dimension(X / 5 - 15, 200));
        this.add(startEngine);

        stopEngine.setBackground(Color.RED);
        stopEngine.setForeground(Color.BLACK);
        stopEngine.setPreferredSize(new Dimension(X / 5 - 15, 200));
        this.add(stopEngine);

        this.pack();

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        this.setLocation(
                dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2
        );

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}
