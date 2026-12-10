package soil_wheat;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;


public class seeds_wheat extends MouseAdapter {
    public BufferedImage seeds_wheat;
    public int x, y;
    public ArrayList<seeds_wheat> seeds_wheat_;
    public JPanel panel;

    public seeds_wheat(int x, int y, ArrayList<seeds_wheat> seeds_wheat_, JPanel panel) {
        this.x = x;
        this.y = y;
        this.seeds_wheat_ = seeds_wheat_;
        this.panel = panel;

        try {
            seeds_wheat = ImageIO.read(new File("src/img/seeds_wheat.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        panel.addMouseListener(this);
    }

    public void draw(Graphics g) {
        g.drawImage(seeds_wheat, x + 50, y + 2, null);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + seeds_wheat.getWidth()
                && py >= y && py <= y + seeds_wheat.getHeight();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (SwingUtilities.isLeftMouseButton(e) && contains(e.getX(), e.getY())) {
            count.seed_whcount++;
            if (count.seed_whcount >= 8) {
                seeds_wheat_.remove(this);
                panel.removeMouseListener(this);
            }
            panel.repaint();
        }
    }

}