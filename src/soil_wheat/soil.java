package soil_wheat;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class soil {
    public BufferedImage soil;
    public int x, y;
    public int w_count = 0;

    public soil(int x, int y) {
        this.x = x;
        this.y = y;
        try {
            soil = ImageIO.read(new File("src/img/soil.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(soil, x, y, null);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + soil.getWidth()
                && py >= y && py <= y + soil.getHeight();
    }
}
