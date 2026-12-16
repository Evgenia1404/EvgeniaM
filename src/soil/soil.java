package soil;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;


public class soil extends MouseAdapter {
    public BufferedImage soil;
    public int x, y;
    public ArrayList<soil> soil_;
    public ArrayList<soil_plant> soil_plant_;
    public ArrayList<plant_wheat> plant_wheat_;
    public ArrayList<wheat> wheat_;
    public JPanel panel;
    public boolean growing = false;

    public soil(int x, int y, ArrayList<soil> soil_, ArrayList<soil_plant> soil_plant_, ArrayList<plant_wheat> plant_wheat_, ArrayList<wheat> wheat_, JPanel panel) {
        this.x = x;
        this.y = y;
        this.soil_ = soil_;
        this.soil_plant_ = soil_plant_;
        this.plant_wheat_ = plant_wheat_;
        this.wheat_ = wheat_;
        this.panel = panel;

        try {
            soil = ImageIO.read(new File("src/img/soil/soil.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        panel.addMouseListener(this);
    }

    public void draw(Graphics g) {
        g.drawImage(soil, x, y, panel);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + soil.getWidth()
                && py >= y && py <= y + soil.getHeight();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (growing) return;
        if (SwingUtilities.isLeftMouseButton(e) && contains(e.getX(), e.getY())) {
            if (count.seed_whcount == 0) {
                announcement_seedswh.visible = true;
                panel.repaint();
                return;
            }
            growing = true;
            count.seed_whcount--;


                soil_plant_.add(new soil_plant(x, y, soil_plant_, plant_wheat_, wheat_, panel));
                soil_.remove(this);
                panel.removeMouseListener(this);
                panel.repaint();
            }
        }
    }


