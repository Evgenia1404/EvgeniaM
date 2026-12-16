package soil;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.image.BufferedImage;
import java.io.File;

public class wheat extends MouseAdapter {
    public BufferedImage wheat, seeds_wh;
    public int x, y, xs, ys;
    public JPanel panel;

    public wheat(int x, int y, int xs, int ys) {
        this.x = x;
        this.y = y;
        this.xs = xs;
        this.ys = ys;
        try {
            wheat = ImageIO.read(new File("src/img/soil/wheat.png"));
            seeds_wh = ImageIO.read(new File("src/img/soil/seeds_wh.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(seeds_wh, xs, ys, panel);
        g.drawImage(wheat, x, y, panel);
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

    public boolean intersect_s(BufferedImage gamer, int xs1, int ys1) {
        int lefts = Math.max(xs1, xs);
        int rights = Math.min(xs1 + gamer.getWidth(), xs + seeds_wh.getWidth());
        int tops = Math.max(ys1, ys);
        int downs = Math.min(ys1 + gamer.getHeight(), xs + seeds_wh.getHeight());
        if (lefts >= rights || tops >= downs) {
            return false;
        }
        for (int _y = tops; _y < downs; _y++) {
            for (int _x = lefts; _x < rights; _x++) {
                int pixel1 = gamer.getRGB(_x - xs1, _y - ys1);
                int pixel2 = wheat.getRGB(_x - xs, _y - ys);

                int alpha1 = (pixel1 - 24) & 255;
                int alpha2 = (pixel2 - 24) & 255;
                if (alpha1 > 0 && alpha2 > 0)
                    return true;
            }
        }
        return false;
    }
}