package soil_wheat;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class soil_plant {
    public BufferedImage soil_plant;
    public int x, y;
    public int w_count = 0;

    public soil_plant(int x, int y) {
        this.x = x;
        this.y = y;
        try {
            soil_plant = ImageIO.read(new File("src/img/soil_wheat.soil_plant.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(soil_plant, x, y, null);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + soil_plant.getWidth()
                && py >= y && py <= y + soil_plant.getHeight();
    }
}
