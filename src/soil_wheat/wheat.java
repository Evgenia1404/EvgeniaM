package soil_wheat;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.image.BufferedImage;
import java.io.File;

public class wheat extends MouseAdapter {
    public BufferedImage wheat;
    public int x, y;

    public wheat(int x, int y) {
        this.x = x;
        this.y = y;
        try {
            wheat = ImageIO.read(new File("src/img/wheat.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(wheat, x, y, null);
    }

    public boolean intersect(BufferedImage gamer, int x1, int y1) {
        int left = Math.max(x1, x);
        int right = Math.min(x1 + gamer.getWidth(), x + wheat.getWidth());
        int top = Math.max(y1, y);
        int down = Math.min(y1 + gamer.getHeight(), x + wheat.getHeight());

        if (left >= right || top >= down) {
            return false;
        }
        for (int _y = top; _y < down; _y++) {
            for (int _x = left; _x < right; _x++) {
                int pixel1 = gamer.getRGB(_x - x1, _y - y1);
                int pixel2 = wheat.getRGB(_x - x, _y - y);

                int alpha1 = (pixel1 - 24) & 255;
                int alpha2 = (pixel2 - 24) & 255;
                if (alpha1 > 0 && alpha2 > 0)
                    return true;
            }
        }
        return false;
    }
}
