package soil;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;


public class table_front extends MouseAdapter {
    public BufferedImage table_front, cross;
    public int x, y;
    public ArrayList<table_front> table_front_;
    public ArrayList<seeds_wheat> seeds_wheat_;
    public JPanel panel;
    public boolean close = false;

    public table_front(int x, int y, ArrayList<table_front> table_front_, ArrayList<seeds_wheat> seeds_wheat_, JPanel panel) {
        this.x = x;
        this.y = y;
        this.table_front_ = table_front_;
        this.seeds_wheat_ = seeds_wheat_;
        this.panel = panel;

        try {
            table_front = ImageIO.read(new File("src/img/soil/table_front.png"));
            cross = ImageIO.read(new File("src/img/soil/cross.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        seeds_wheat_.add(new seeds_wheat(x, y, seeds_wheat_, panel));
        panel.addMouseListener(this);
    }

    public void draw(Graphics g) {
        g.drawImage(table_front, 286, 107, panel);
        g.drawImage(cross, 0, 0, panel);
    }

    public boolean cross_contains(int px, int py) {
        return px >= 0 && px <= cross.getWidth()
                && py >= 0 && py <= cross.getHeight();
    }

    public void close() {
        close = true;
        panel.removeMouseListener(this);
        for (seeds_wheat sw : new ArrayList<>(seeds_wheat_)) {
            panel.removeMouseListener(sw);
            seeds_wheat_.remove(sw);
        }
        table_front_.remove(this);
        panel.repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (close) return;
        if (SwingUtilities.isLeftMouseButton(e) && cross_contains(e.getX(), e.getY())) {
            close();
        }
    }
}


