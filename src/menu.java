

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;


public class menu extends MouseAdapter {
    public static boolean v = true;
    public BufferedImage menu, new_game, continue_game, setting, exit;
    public JPanel panel;

    public menu(JPanel panel) {
        this.panel = panel;
        try {

            menu = ImageIO.read(new File("src/img/menu/начальная страница.png"));
            new_game = ImageIO.read(new File("src/img/menu/начать новую игру.png"));
            continue_game = ImageIO.read(new File("src/img/menu/продолжить игру.png"));
            setting = ImageIO.read(new File("src/img/menu/значек настроек.png"));
            exit = ImageIO.read(new File("src/img/menu/выйти.png"));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        panel.addMouseListener(this);
    }

    public void draw(Graphics g) {
        if (!v) return;
        g.drawImage(menu, 0, 0, panel);
        g.drawImage(new_game, 366, 350, panel);
        g.drawImage(continue_game, 366, 781, panel);
        g.drawImage(setting, 1601, 5, panel);
        g.drawImage(exit, 366, 569, panel);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (!v) return;
        int px = e.getX(), py = e.getY();
        if (px >= 366 && px <= 366 + exit.getWidth() && py >= 569 && py <= 569 + exit.getHeight()) {
            System.exit(0);
            panel.repaint();
        }
        if (px >= 366 && px <= 366 + new_game.getWidth() && py >= 350 && py <= 350
                + new_game.getHeight()) {
            v = false;
            panel.repaint();
        }
    }
}
