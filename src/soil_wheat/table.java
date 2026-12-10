package soil_wheat;


import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;


public class table extends MouseAdapter {
    public BufferedImage table;
    public int x, y;
    public ArrayList<table> table_;
    public ArrayList<table_front> table_front_;
    public ArrayList<seeds_wheat> seeds_wheat_;

    public JPanel panel;

    public table(int x, int y, ArrayList<table> table_, ArrayList<table_front> table_front_, ArrayList<seeds_wheat> seeds_wheat_, JPanel panel) {
        this.x = x;
        this.y = y;
        this.table_ = table_;
        this.table_front_ = table_front_;
        this.seeds_wheat_ = seeds_wheat_;

        this.panel = panel;

        try {
            table = ImageIO.read(new File("src/img/table.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        panel.addMouseListener(this);
    }

    public void draw(Graphics g) {
        g.drawImage(table, x, y, null);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + table.getWidth()
                && py >= y && py <= y + table.getHeight();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (SwingUtilities.isLeftMouseButton(e) && contains(e.getX(), e.getY())) {
            if (contains(e.getX(), e.getY())) {
                table_front_.add(new table_front(x, y, table_front_, seeds_wheat_, panel));

                panel.removeMouseListener(this);
                panel.repaint();
            }
        }
    }
}



