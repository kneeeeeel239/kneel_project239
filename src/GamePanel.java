import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

    public class GamePanel extends JPanel {
        viego Viego;
        katarina Katarina;
        tower Tower;

        public GamePanel() {
            Viego = new viego();
            Katarina = new katarina();
            Tower = new tower();

            addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_A) {
                        Viego.left1 = true;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_D) {
                        Viego.right1 = true;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_W) {
                        Viego.up1 = true;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_S) {
                        Viego.down1 = true;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        Katarina.left2 = true;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        Katarina.right2 = true;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_UP) {
                        Katarina.up2 = true;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                        Katarina.down2 = true;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_R) {
                        if (Viego.viegoRcooldown == 0) {
                            Viego.attackTicks1 = 16;
                            Viego.hitDone1 = false;
                            Viego.viegoRcooldown = 400;
                        }
                    }
                    if (e.getKeyCode() == KeyEvent.VK_L) {
                        if (Katarina.katLcooldown == 0) {
                            Katarina.attackTicks2 = 16;
                            Katarina.hitDone2 = false;
                            Katarina.katLcooldown = 600;
                        }
                    }
                }

                public void keyReleased(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_A) {
                        Viego.left1 = false;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_D) {
                        Viego.right1 = false;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_W) {
                        Viego.up1 = false;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_S) {
                        Viego.down1 = false;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        Katarina.left2 = false;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        Katarina.right2 = false;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_UP) {
                        Katarina.up2 = false;
                    }
                    if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                        Katarina.down2 = false;
                    }
                }
            });

            Timer timer = new Timer(16, e -> {
                Viego.update(Katarina);
                Katarina.update(Viego);
                Tower.update(Viego, Katarina);

                System.out.println(Viego.hp1 + " " + Katarina.hp2);
                repaint();
            });
            timer.start();
            setFocusable(true);
        }

        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            Viego.draw(g);
            Katarina.draw(g);
            Tower.draw(g);
        }
    }

