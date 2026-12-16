import soil.*;
import tree_wood.tree;
import tree_wood.tree_click;
import tree_wood.wood;
import well_bucket.bucket;
import well_bucket.well;
import well_bucket.well_click;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

public class game_a extends JFrame {
    public BufferedImage bg, gamer;
    public int wood_count = 0;
    public int x = 1012;
    public int y = 325;
    public ArrayList<wood> wood_ = new ArrayList<wood>();
    public ArrayList<tree> tree_ = new ArrayList<tree>();
    public ArrayList<well> well_ = new ArrayList<well>();
    public ArrayList<bucket> bucket_ = new ArrayList<bucket>();
    public ArrayList<ground> ground_ = new ArrayList<ground>();
    public ArrayList<soil> soil_ = new ArrayList<soil>();
    public ArrayList<soil_plant> soil_plant_ = new ArrayList<soil_plant>();
    public ArrayList<plant_wheat> plant_wheat_ = new ArrayList<plant_wheat>();
    public ArrayList<wheat> wheat_ = new ArrayList<wheat>();
    public ArrayList<table> table_ = new ArrayList<table>();
    public ArrayList<table_front> table_front_ = new ArrayList<table_front>();
    public ArrayList<seeds_wheat> seeds_wheat_ = new ArrayList<seeds_wheat>();
    public announcement_water annw;
    public announcement_seedswh anns;
    public menu menu;
    public KeyListener kl = new KeyListener() {

        public void check_wood() {
            Iterator<wood> w = wood_.iterator();
            while (w.hasNext()) {
                wood g = w.next();
                if (g.intersect(gamer, x, y)) {
                    w.remove();
                    wood_count++;
                }
            }
            repaint();
        }
        public void check_bucket() {
            Iterator<bucket> b = bucket_.iterator();
            while (b.hasNext()) {
                bucket g = b.next();
                if (g.intersect(gamer, x, y)) {
                    b.remove();
                    count.bucket_count++;
                }
            }
            repaint();
        }

        public void check_wheat() {
            Iterator<wheat> b = wheat_.iterator();
            while (b.hasNext()) {
                wheat g = b.next();
                if (g.intersect(gamer, x, y)) {
                    b.remove();
                    count.wheat_count++;
                }
                if (g.intersect_s(gamer, x, y)) {
                    b.remove();
                    count.seed_whcount++;
                }
            }
            repaint();
        }

        @Override
        public void keyTyped(KeyEvent e) {
        }

        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                if (x > 1475) {
                    x = 1475;

                } else {
                    x++;
                    repaint();
                }
            }
            if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                if (x < 228) {
                    x = 228;

                } else {
                    x--;
                    repaint();
                }
                }

            if (e.getKeyCode() == KeyEvent.VK_UP) {
                if (y < 126) {
                    y = 126;
                } else {
                    y--;
                    repaint();
                }
            }
            if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                if (y > 696) {
                    y = 696;
                } else {
                    y++;
                    repaint();
                }
            }
            check_wood();
            check_bucket();
            check_wheat();

            /* if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (wood_.size() > 0) {
                    wood_.remove(new Random().nextInt(wood_.size()));
                    repaint();
                }
            }*/
        }
        @Override
        public void keyReleased(KeyEvent e) {
        }
    };

        /*ActionListener al = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for (int i = 0; i < wood_.size(); i++)
                    wood_.get(i).move();
                repaint();
            }
        };*/
    //Timer time = new Timer(100,al);

    public game_a() {

        try {
            bg = ImageIO.read(new File("src/img/фон.png"));
            gamer = ImageIO.read(new File("src/img/чел ф.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        JPanel panel = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.drawImage(bg, 0, 0, this);
                for (tree t : tree_) {
                    t.draw(g);
                }
                for (wood w : wood_) {
                    w.draw(g);
                }
                for (well w : well_) {
                    w.draw(g);
                }
                for (bucket b : bucket_) {
                    b.draw(g);
                }
                for (ground g_1 : ground_) {
                    g_1.draw(g);
                }
                for (soil s : soil_) {
                    s.draw(g);
                }
                for (soil_plant s_p : soil_plant_) {
                    s_p.draw(g);
                }
                for (plant_wheat p_w : plant_wheat_) {
                    p_w.draw(g);
                }
                for (wheat w : wheat_) {
                    w.draw(g);
                }
                for (table t : table_) {
                    t.draw(g);
                }
                g.drawImage(gamer, x, y, this);

                for (table_front t_f : table_front_) {
                    t_f.draw(g);
                }
                for (seeds_wheat s_w : seeds_wheat_) {
                    s_w.draw(g);
                }
                if (annw != null) annw.draw(g);

                if (anns != null) anns.draw(g);
                if (menu != null) menu.draw(g);
            }
        };

        panel.addMouseListener(new tree_click(tree_, wood_, panel));
        panel.addMouseListener(new well_click(well_, bucket_, panel));
        tree_.add(new tree(1273, 270));

        tree_.add(new tree(1167, 285));
        tree_.add(new tree(1217, 285));
        tree_.add(new tree(1245, 285));
        tree_.add(new tree(1300, 285));

        tree_.add(new tree(1217, 300));
        tree_.add(new tree(1273, 300));
        tree_.add(new tree(1328, 300));

        tree_.add(new tree(1167, 330));
        tree_.add(new tree(1222, 330));
        tree_.add(new tree(1278, 330));
        tree_.add(new tree(1333, 330));
        tree_.add(new tree(1383, 330));

        tree_.add(new tree(1137, 360));
        tree_.add(new tree(1192, 360));
        tree_.add(new tree(1247, 360));
        tree_.add(new tree(1303, 360));
        tree_.add(new tree(1358, 360));
        tree_.add(new tree(1413, 360));

        tree_.add(new tree(1177, 390));
        tree_.add(new tree(1232, 390));
        tree_.add(new tree(1288, 390));
        tree_.add(new tree(1343, 390));

        tree_.add(new tree(1202, 420));
        tree_.add(new tree(1258, 420));
        tree_.add(new tree(1313, 420));

        tree_.add(new tree(1262, 440));

        well_.add(new well(735, 400));

        ground_.add(new ground(615, 459, ground_, soil_, soil_plant_, plant_wheat_, wheat_, panel));
        //ground_.add(new ground(575, 475, ground_, soil_, soil_plant_, plant_wheat_, wheat_, panel));
        //ground_.add(new ground(607, 434, ground_, soil_, soil_plant_, plant_wheat_, wheat_, panel));
        //ground_.add(new ground(630, 441, ground_, soil_, soil_plant_, plant_wheat_, wheat_, panel));
        //ground_.add(new ground(630, 450, ground_, soil_, soil_plant_, plant_wheat_, wheat_, panel));
        //ground_.add(new ground(586, 450, ground_, soil_, soil_plant_, plant_wheat_, wheat_, panel));
        //ground_.add(new ground(562, 459, ground_, soil_, soil_plant_, plant_wheat_, wheat_, panel));
        //ground_.add(new ground(536, 468, ground_, soil_, soil_plant_, plant_wheat_, wheat_, panel));

        table_.add(new table(450, 315, table_, table_front_, seeds_wheat_, panel));
        add(panel);
        annw = new announcement_water(panel);
        anns = new announcement_seedswh(panel);
        menu = new menu(panel);
        setSize(1671, 941);
        setVisible(true);
        addKeyListener(kl);
        // time.start();
    }


    public static void main(String[] args) {
        new game_a();
    }


}

