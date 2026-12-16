package soil;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;

public class announcement_water extends MouseAdapter {
    public static boolean visible = false;
    public BufferedImage ok, announcement_water;
    public JPanel panel;

    public announcement_water(JPanel panel) {
        this.panel = panel;
        try {

            announcement_water = ImageIO.read(new File("src/img/soil/announcement_water.png"));
            ok = ImageIO.read(new File("src/img/soil/ok.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        panel.addMouseListener(this);
    }

    public void draw(Graphics g) {
        if (!visible) return;
        g.drawImage(announcement_water, 140, 267, null);
        g.drawImage(ok, 610, 498, null);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (!visible || !SwingUtilities.isLeftMouseButton(e)) return;
        int px = e.getX(), py = e.getY();
        if (px >= 560 && px <= 560 + ok.getWidth() && py >= 482 && py <= 482 + ok.getHeight()) {
            visible = false;
            panel.repaint();
        }
    }
}


