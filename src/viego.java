import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class viego {
    public BufferedImage pers1;
    public int x1 = 100;
    public int y1 = 540;
    public final int persWidth1 = 200;
    public final int persHeight1 = 150;
    public final int speed1 = 7;
    boolean up1, down1, right1, left1 = false;
    public int hp1 = 100;
    public final int speed = 7;
    public int viegoRdamage = 20;
    public int attackTicks1 = 0;
    public boolean hitDone1 = false;
    public int attackRange1 = 200;
    public int viegoRcooldown = 0;
    boolean isAlive1 = true;
    int barWidth = 120;
    int barHeight = 14;
    public viego() {
        try {
            pers1 = ImageIO.read(new File("src/pictures/south.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void update(katarina Katarina) {
        if (up1) y1 -= speed;
        if (down1) y1 += speed;
        if (left1) x1 -= speed;
        if (right1) x1 += speed;

        int p1CenterX = x1 + persWidth1 / 2;
        int p1CenterY = y1 + persHeight1 / 2;
        int p2CenterX = Katarina.x2 + Katarina.persWidth2 / 2;
        int p2CenterY = Katarina.y2 + Katarina.persHeight2 / 2;
        double dist12 = Math.hypot(p1CenterX - p2CenterX, p1CenterY - p2CenterY);

        if (attackTicks1 > 0) {
            if (dist12 <= attackRange1 && !hitDone1) {
                Katarina.hp2 -= viegoRdamage;
                hitDone1 = true;
            }
            attackTicks1--;
        }

        if (viegoRcooldown > 0) viegoRcooldown--;
        if (hp1 < 0) hp1 = 0;
    }
    public void draw(Graphics g) {
        int barX1 = x1 + (persWidth1 - barWidth) / 2;
        int barY1 = y1 - 20;

        g.drawImage(pers1, x1, y1, persWidth1, persHeight1, null);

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

        g.setColor(Color.RED);
        g.fillRect(barX1, barY1, barWidth, barHeight);
        g.setColor(Color.GREEN);
        int currentWidth1 = (int) (barWidth * (hp1 / 100.0));
        g.fillRect(barX1, barY1, currentWidth1, barHeight);
    }
}

