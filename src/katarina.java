import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;



public class katarina {
    public BufferedImage pers2;
    public int x2 = 1500;
    public int y2 = 540;
    public final int persWidth2 = 200;
    public final int persHeight2 = 150;
    public final int speed = 7;

    public boolean up2, down2, right2, left2 = false;
    public int hp2 = 100;

    public int katLdamage = 20;
    public int attackTicks2 = 0;
    public boolean hitDone2 = false;
    public int attackRange2 = 400;
    public int katLcooldown = 0;

    int barWidth = 120;
    int barHeight = 14;
    public katarina() {
        try {
            pers2 = ImageIO.read(new File("src/pictures/katarina.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void update(viego Viego) {
        if (up2) y2 -= speed;
        if (down2) y2 += speed;
        if (left2) x2 -= speed;
        if (right2) x2 += speed;

        int p1CenterX = Viego.x1 + Viego.persWidth1 / 2;
        int p1CenterY = Viego.y1 + Viego.persHeight1 / 2;
        int p2CenterX = x2 + persWidth2 / 2;
        int p2CenterY = y2 + persHeight2 / 2;
        double dist12 = Math.hypot(p1CenterX - p2CenterX, p1CenterY - p2CenterY);

        if (attackTicks2 > 0) {
            if (dist12 <= attackRange2 && !hitDone2) {
                Viego.hp1 -= katLdamage;
                x2 = Viego.x1;
                y2 = Viego.y1;
                hitDone2 = true;
            }
            attackTicks2--;
        }

        if (katLcooldown > 0) katLcooldown--;
        if (hp2 < 0) hp2 = 0;
    }

    public void draw(Graphics g) {
        int barX2 = x2 + (persWidth2 - barWidth) / 2;
        int barY2 = y2 - 20;

        g.drawImage(pers2, x2, y2, persWidth2, persHeight2, null);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        if (katLcooldown > 0) {
            double secondsLeft = (katLcooldown * 15) / 1000.0;
            g.drawString(String.format("L: %.1f ", secondsLeft), 1700, 50);
        } else {
            g.drawString("L: Готово", 1700, 50);
        }

        g.setColor(Color.RED);
        g.fillRect(barX2, barY2, barWidth, barHeight);
        g.setColor(Color.GREEN);
        int currentWidth2 = (int) (barWidth * (hp2 / 100.0));
        g.fillRect(barX2, barY2, currentWidth2, barHeight);
    }
}

