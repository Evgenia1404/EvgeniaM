package soil_wheat;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;

public class plant_wheat extends MouseAdapter {
    public BufferedImage plant_wheat;
    public int x, y;
    public ArrayList<plant_wheat> plant_wheat_;
    public ArrayList<wheat> wheat_;
    public JPanel panel;
    public int ax, ay, axs, ays;

    public plant_wheat(int x, int y, ArrayList<plant_wheat> plant_wheat_, ArrayList<wheat> wheat_, JPanel panel) {
        this.x = x;
        this.y = y;
        this.plant_wheat_ = plant_wheat_;
        this.wheat_ = wheat_;
        this.panel = panel;
        try {
            plant_wheat = ImageIO.read(new File("src/img/plant_wheat.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        panel.addMouseListener(this);
    }


    public void draw(Graphics g) {
        g.drawImage(plant_wheat, x, y - 28, null);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + plant_wheat.getWidth()
                && py >= y && py <= y + plant_wheat.getHeight();
    }

    @Override
    public void mousePressed(MouseEvent e) {

        if (SwingUtilities.isLeftMouseButton(e) && contains(e.getX(), e.getY())) {
            if (contains(e.getX(), e.getY())) {
                ax = new Random().nextInt(15);
                ay = new Random().nextInt(10);
                axs = new Random().nextInt(6);
                ays = new Random().nextInt(3);
                wheat_.add(new wheat(x + ax, y - ay, x + ax + -3 + axs, y - ay - 1 + ays));
                plant_wheat_.remove(this);
                panel.removeMouseListener(this);
                panel.repaint();
            }
        }
    }
}