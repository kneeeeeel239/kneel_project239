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


    private int viegoRdamage = 20;
    private int attackTicks1 = 0;
    private boolean hitDone1 = false;
    private int attackRange1 = 200;
    private int viegoRcooldown = 0;


    private int katLdamage = 20;
    private int attackTicks2 = 0;
    private boolean hitDone2 = false;
    private int attackRange2 = 400;
    private int katLcooldown = 0;

    int barWidth = 120;
    int barHeight = 14;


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
                    int barX1 = x1 + (persWidth1 - barWidth) / 2;
                    int barY1 = y1 - 20;
                    int barX2 = x2 + (persWidth2 - barWidth) / 2;
                    int barY2 = y2 - 20;
                    g.drawImage(pers1, x1, y1, persWidth1, persHeight1, this);
                    g.drawImage(pers2, x2, y2, persWidth2, persHeight2, this);
                    g.drawImage(tower, towerX, towerY, towerW, towerH, this);
                    g.drawOval(centerX - towerRange, centerY - towerRange, towerRange * 2, towerRange * 2);
                    if (attackTicks1 > 0) {
                    g.setColor(Color.RED);
                    int p1CenterX = x1 + persWidth1 / 2;
                    int p1CenterY = y1 + persHeight1 / 2;
                    g.drawOval(p1CenterX - attackRange1, p1CenterY - attackRange1, attackRange1 * 2, attackRange1 * 2);
                    }
                    g.setColor(Color.BLACK);
                    g.setFont(new Font("Arial", Font.BOLD, 20));
                    if (viegoRcooldown > 0) {

                    double secondsLeft = (viegoRcooldown * 15) / 1000.0;
                    g.drawString(String.format("R: %.1f ", secondsLeft), 50, 50);
                    } else {
                    g.drawString("R: Готово", 50, 50);
                    }
                    if (katLcooldown > 0) {

                    double secondsLeft = (katLcooldown * 15) / 1000.0;
                    g.drawString(String.format("L: %.1f ", secondsLeft), 1700, 50);
                    } else {
                    g.drawString("L: Готово", 1700, 50);
                    }


                    g.setColor(Color.RED);
                    g.fillRect(barX1, barY1, barWidth, barHeight);
                    g.fillRect(barX2, barY2, barWidth, barHeight);
                    g.setColor(Color.GREEN);
                    int currentWidth1 = (int) (barWidth * (hp1 / 100.0));
                    g.fillRect(barX1, barY1, currentWidth1, barHeight);
                    int currentWidth2 = (int) (barWidth * (hp2 / 100.0));
                    g.fillRect(barX2, barY2, currentWidth2, barHeight);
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
                if (e.getKeyCode() == KeyEvent.VK_R) {
                    if(viegoRcooldown == 0) {
                        attackTicks1 = 16;
                        hitDone1 = false;
                        viegoRcooldown = 400;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_L) {
                    if(katLcooldown == 0) {
                        attackTicks2 = 16;
                        hitDone2 = false;
                        katLcooldown = 600;
                    }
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
        Timer timer = new Timer(16, e -> {
                int p1CenterX = x1 + persWidth1 / 2;
                int p1CenterY = y1 + persHeight1 / 2;
                double dist1 = Math.hypot(p1CenterX - tCenterX, p1CenterY - tCenterY);
                int p2CenterX = x2 + persWidth2 / 2;
                int p2CenterY = y2 + persHeight2 / 2;
                double dist2 = Math.hypot(p2CenterX - tCenterX, p2CenterY - tCenterY);
                double dist12 = Math.hypot(p1CenterX - p2CenterX, p1CenterY - p2CenterY);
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
            if (attackTicks1 > 0) {
                if (dist12 <= attackRange1 && !hitDone1) {
                    hp2 -= viegoRdamage;
                    hitDone1 = true;
                }
                attackTicks1--;
            }
            if (attackTicks2 > 0) {
                if (dist12 <= attackRange2 && !hitDone2) {
                    hp1 -= katLdamage;
                    x2 = x1;
                    y2 = y1;
                    hitDone2 = true;
                }
                attackTicks2--;
            }
            if (katLcooldown > 0) katLcooldown--;
            if (viegoRcooldown > 0) viegoRcooldown--;
            if (hp1 < 0) hp1 = 0;
            if (hp2 < 0) hp2 = 0;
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
