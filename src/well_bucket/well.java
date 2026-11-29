package well_bucket;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class well {
    public BufferedImage well;
    public int x, y;
    public int bucket_count = 0;

    public well(int x, int y) {
        this.x = x;
        this.y = y;
        try {
            well = ImageIO.read(new File("src/img/well.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(well, x, y, null);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + well.getWidth()
                && py >= y && py <= y + well.getHeight();
    }
}