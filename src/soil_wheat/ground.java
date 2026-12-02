package soil_wheat;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;


public class ground extends MouseAdapter {
    public BufferedImage ground;
    public int x, y;
    public ArrayList<ground> ground_;
    public ArrayList<soil> soil_;
    public ArrayList<soil_plant> soil_plant_;
    public ArrayList<plant_wheat> plant_wheat_;
    public ArrayList<wheat> wheat_;
    public JPanel panel;

    public ground(int x, int y, ArrayList<ground> ground_, ArrayList<soil> soil_, ArrayList<soil_plant> soil_plant_, ArrayList<plant_wheat> plant_wheat_, ArrayList<wheat> wheat_, JPanel panel) {
        this.x = x;
        this.y = y;
        this.ground_ = ground_;
        this.soil_ = soil_;
        this.soil_plant_ = soil_plant_;
        this.plant_wheat_ = plant_wheat_;
        this.wheat_ = wheat_;
        this.panel = panel;

        try {
            ground = ImageIO.read(new File("src/img/ground.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        panel.addMouseListener(this);
    }

    public void draw(Graphics g) {
        g.drawImage(ground, x, y, null);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + ground.getWidth()
                && py >= y && py <= y + ground.getHeight();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (SwingUtilities.isLeftMouseButton(e) && contains(e.getX(), e.getY())) {
            if (contains(e.getX(), e.getY())) {
                soil_.add(new soil(x, y, soil_, soil_plant_, plant_wheat_, wheat_, panel));
                ground_.remove(this);
                panel.removeMouseListener(this);
                panel.repaint();
            }
        }
    }
}

