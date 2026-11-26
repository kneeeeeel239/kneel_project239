import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Main extends JFrame {
    public BufferedImage pers;
    public BufferedImage background;
    private final int WIDTH = 1920;
    private final int HEIGHT = 1080;
    private int x = 100;
    private int y = 540;
    private final int persWidth = 150;
    private final int persHeight = 150;
    private final int speed = 7;
    private boolean left, right;

    public Main() {
        try {
            pers = ImageIO.read(new File("src/pictures/viego.png"));
            background = ImageIO.read(new File("src/pictures/backg.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        setTitle("1v1lol");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Рисуем фон
                if (background != null) {
                    g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
                }
                if (pers != null) {
                    g.drawImage(pers, x, y, persWidth, persHeight, this);
                }
            }
        };
        add(panel);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) left = true;
                if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) right = true;


            }

            @Override
            public void keyReleased(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) left = false;
                if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) right = false;
            }
        });
        Timer timer = new Timer(16, e -> {
            if (left) x -= speed;
            if (right) x += speed;
            panel.repaint();
        });
        timer.start();
        setVisible(true);
    }
    public static void main(String[] args) {
        new Main();
    }
}
