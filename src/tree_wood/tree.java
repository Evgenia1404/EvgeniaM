package tree_wood;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class tree {
    public BufferedImage tree;
    public int x, y;
    public int w_count = 0;
    public JPanel panel;

    public tree(int x, int y) {
        this.x = x;
        this.y = y;
        try {
            tree = ImageIO.read(new File("src/img/tree_wood/tree.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics g) {
        g.drawImage(tree, x, y, panel);
    }

    public boolean contains(int px, int py) {
        return px >= x && px <= x + tree.getWidth()
                && py >= y && py <= y + tree.getHeight();
    }
}
