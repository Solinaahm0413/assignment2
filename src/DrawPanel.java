import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.HashMap;
import java.util.Map;



// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    // Just a single image, TODO: Generalize
    private final Map<String, BufferedImage> carImages = new HashMap<>();
    // To keep track of a single car's position
    private List<Car> cars = List.of();

    // Initializes the panel and reads the images
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));


        try {
            carImages.put("Volvo240",
                    ImageIO.read(DrawPanel.class.getResourceAsStream("/pics/Volvo240.jpg")));

            carImages.put("Saab95",
                    ImageIO.read(DrawPanel.class.getResourceAsStream("/pics/Saab95.jpg")));

        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    public void showCars(List<Car> cars) {
        this.cars = List.copyOf(cars);
        repaint();
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car : cars) {
            String carType = car.getClass().getSimpleName();
            BufferedImage image = carImages.get(carType);

            if (image != null) {
                g.drawImage(image, (int) car.getX(), (int) car.getY(), null);
            }
        }
    }
}