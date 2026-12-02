package soil_wheat;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;


public class soil_plant extends MouseAdapter {
    public BufferedImage soil_plant;
    public int x, y;
    public ArrayList<soil_plant> soil_plant_;
    public ArrayList<plant_wheat> plant_wheat_;
    public ArrayList<wheat> wheat_;
    public JPanel panel;
    public boolean growing = false;

    public soil_plant(int x, int y, ArrayList<soil_plant> soil_plant_, ArrayList<plant_wheat> plant_wheat_, ArrayList<wheat> wheat_, JPanel panel) {
        this.x = x;
        this.y = y;
        this.soil_plant_ = soil_plant_;
        this.plant_wheat_ = plant_wheat_;
        this.wheat_ = wheat_;
        this.panel = panel;

        try {
            soil_plant = ImageIO.read(new File("src/img/soil_plant.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        panel.addMouseListener(this);
    }

    public void draw(Graphics g) {
        g.drawImage(soil_plant, x, y - 5, null);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + soil_plant.getWidth()
                && py >= y && py <= y + soil_plant.getHeight();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (growing) return;
        if (SwingUtilities.isLeftMouseButton(e) && contains(e.getX(), e.getY())) {
            if (count.bucket_count == 0) {
                announcement_water.visible = true;
                panel.repaint();
                return;
            }
            growing = true;
            count.bucket_count--;

            Timer t = new Timer(5000, ev -> {
                plant_wheat_.add(new plant_wheat(x, y, plant_wheat_, wheat_, panel));
                soil_plant_.remove(this);
                panel.removeMouseListener(this);
                panel.repaint();
            });
            t.setRepeats(false);
            t.start();
        }

    }
}


