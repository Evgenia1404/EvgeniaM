package well_bucket;

import soil_wheat.count;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Random;

public class well_click extends MouseAdapter {
    public ArrayList<well> well_;
    public ArrayList<bucket> bucket_;
    public ArrayList<count> count_;
    public JPanel panel;
    public int ax, ay;


    public well_click(ArrayList<well> well_, ArrayList<bucket> bucket_, JPanel panel) {
        this.well_ = well_;
        this.bucket_ = bucket_;
        this.panel = panel;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (SwingUtilities.isLeftMouseButton(e)) {
            for (well w : well_) {
                if (w.contains(e.getX(), e.getY())) {
                    ax = new Random().nextInt(40);
                    ay = new Random().nextInt(20);
                    bucket_.add(new bucket(w.x - ax + 43, w.y + ay + 90));
                    panel.repaint();
                    break;
                }
            }
        }
    }
}
