import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.Timer;

public class Main extends JFrame {
    public BufferedImage pers1;
    public BufferedImage background;
    public BufferedImage pers2;
    public BufferedImage tower;
    private int x1 = 100;
    private int y1 = 540;
    private int x2 = 1500;
    private int y2 = 540;
    private final int persWidth1 = 200;
    private final int persHeight1 = 150;
    private final int persWidth2 = 200;
    private final int persHeight2 = 150;
    private final int speed = 7;
    boolean up1, down1, right1, left1 = false;
    boolean up2, down2, right2, left2 = false;
    private int towerX = 850, towerY = 450, towerW = 120, towerH = 120;
    int centerX = towerX + towerW / 2;
    int centerY = towerY + towerH / 2;
    private int towerRange = 350;
    private int hp1 = 100, hp2 = 100;
    private int towerCooldown1 = 0;
    private int towerCooldown2 = 0;
    int tCenterX = towerX + towerW / 2;
    int tCenterY = towerY + towerH / 2;
    public Main() {
        try {
            pers1 = ImageIO.read(new File("src/pictures/south.png"));
            pers2 = ImageIO.read(new File("src/pictures/katarina.png"));
            tower = ImageIO.read(new File("src/pictures/tower.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel() {
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                    g.drawImage(pers1, x1, y1, persWidth1, persHeight1, this);
                    g.drawImage(pers2, x2, y2, persWidth2, persHeight2, this);
                    g.drawImage(tower, towerX, towerY, towerW, towerH, this);
                g.drawOval(centerX - towerRange, centerY - towerRange, towerRange * 2, towerRange * 2);
            }
        };


        panel.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_A) {
                    left1 = true;
                }
                if (e.getKeyCode() == KeyEvent.VK_D) {
                    right1 = true;
                }
                if (e.getKeyCode() == KeyEvent.VK_W) {
                    up1 = true;
                }
                if ( e.getKeyCode() == KeyEvent.VK_S) {
                    down1 = true;
                }
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    left2 = true;
                }
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    right2 = true;
                }
                if (e.getKeyCode() == KeyEvent.VK_UP) {
                    up2 = true;
                }
                if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    down2 = true;
                }
            }
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_A) {
                    left1 = false;
                }
                if (e.getKeyCode() == KeyEvent.VK_D) {
                    right1 = false;
                }
                if (e.getKeyCode() == KeyEvent.VK_W) {
                    up1 = false;
                }
                if (e.getKeyCode() == KeyEvent.VK_S) {
                    down1 = false;
                }
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    left2 = false;
                }
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    right2 = false;
                }
                if (e.getKeyCode() == KeyEvent.VK_UP) {
                    up2 = false;
                }
                if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    down2 = false;
                }
            }

        });
        Timer timer = new Timer(15, e -> {
                int p1CenterX = x1 + persWidth1 / 2;
                int p1CenterY = y1 + persHeight1 / 2;
                double dist1 = Math.hypot(p1CenterX - tCenterX, p1CenterY - tCenterY);
                int p2CenterX = x2 + persWidth2 / 2;
                int p2CenterY = y2 + persHeight2 / 2;
                double dist2 = Math.hypot(p2CenterX - tCenterX, p2CenterY - tCenterY);
                if (up1) y1 -= speed;
                if (down1) y1 += speed;
                if (left1) x1 -= speed;
                if (right1) x1 += speed;
                if (up2) y2 -= speed;
                if (down2) y2 += speed;
                if (left2) x2 -= speed;
                if (right2) x2 += speed;
                if (towerCooldown1 > 0) towerCooldown1--;
            if (towerCooldown2 > 0) towerCooldown2--;
                if((dist1 <= towerRange)&&(towerCooldown1 == 0)){
                    hp1 -= 2;
                    towerCooldown1 = 66;
                }
                if((dist2 <= towerRange)&&(towerCooldown2 == 0)){
                hp2 -= 2;
                towerCooldown2 = 66;
                }
                System.out.println(hp1 + " " +hp2);
                panel.repaint();
        });
        timer.start();
    panel.setFocusable(true);
    add(panel);
    setVisible(true);
    panel.requestFocusInWindow();
    }

    public static void main(String[] args) {
        new Main();
    }
}
