package well_bucket;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;


public class bucket {
    public BufferedImage bucket;
    public int x, y;
    public JPanel panel;


    public bucket(int x, int y) {
        this.x = x;
        this.y = y;
        try {
            bucket = ImageIO.read(new File("src/img/well_bucket/bucket.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(bucket, x, y, panel);
    }
    public boolean intersect(BufferedImage gamer, int x1, int y1) {
        int left = Math.max(x1, x);
        int right = Math.min(x1 + gamer.getWidth(), x + bucket.getWidth());
        int top = Math.max(y1, y);
        int down = Math.min(y1 + gamer.getHeight(), x + bucket.getHeight());

        if (left >= right || top >= down) {
            return false;
        }
        for (int _y = top; _y < down; _y++) {
            for (int _x = left; _x < right; _x++) {
                int pixel1 = gamer.getRGB(_x - x1, _y - y1);
                int pixel2 = bucket.getRGB(_x - x, _y - y);

                int alpha1 = (pixel1 - 24) & 255;
                int alpha2 = (pixel2 - 24) & 255;
                if (alpha1 > 0 && alpha2 > 0)
                    return true;
            }
        }
        return false;
    }

}

