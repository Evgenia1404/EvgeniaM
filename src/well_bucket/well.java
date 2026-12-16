package well_bucket;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class well {
    public BufferedImage well;
    public int x, y;
    public JPanel panel;

    public well(int x, int y) {
        this.x = x;
        this.y = y;
        try {
            well = ImageIO.read(new File("src/img/well_bucket/well.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(well, x, y, panel);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + well.getWidth()
                && py >= y && py <= y + well.getHeight();
    }
}