import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class tower 
{
    public BufferedImage tower;
    private int towerX = 850, towerY = 450, towerW = 120, towerH = 120;
    int centerX = towerX + towerW / 2;
    int centerY = towerY + towerH / 2;
    private int towerRange = 350;
    private int towerCooldown1 = 0;
    private int towerCooldown2 = 0;
    int tCenterX = towerX + towerW / 2;
    int tCenterY = towerY + towerH / 2;

    public tower() {
        try {
            tower = ImageIO.read(new File("src/pictures/tower.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(viego Viego, katarina Katarina) {
        int p1CenterX = Viego.x1 + Viego.persWidth1 / 2;
        int p1CenterY = Viego.y1 + Viego.persHeight1 / 2;
        double dist1 = Math.hypot(p1CenterX - tCenterX, p1CenterY - tCenterY);

        int p2CenterX = Katarina.x2 + Katarina.persWidth2 / 2;
        int p2CenterY = Katarina.y2 + Katarina.persHeight2 / 2;
        double dist2 = Math.hypot(p2CenterX - tCenterX, p2CenterY - tCenterY);

        if (towerCooldown1 > 0) towerCooldown1--;
        if (towerCooldown2 > 0) towerCooldown2--;

        if ((dist1 <= towerRange) && (towerCooldown1 == 0)) {
            Viego.hp1 -= 2;
            towerCooldown1 = 66;
        }
        if ((dist2 <= towerRange) && (towerCooldown2 == 0)) {
            Katarina.hp2 -= 2;
            towerCooldown2 = 66;
        }
    }

    public void draw(Graphics g) {
        g.drawImage(tower, towerX, towerY, towerW, towerH, null);
        g.setColor(Color.BLACK);
        g.drawOval(centerX - towerRange, centerY - towerRange, towerRange * 2, towerRange * 2);
    }
}

