import javax.swing.*;

public class Main extends JFrame {
    public Main() {
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        GamePanel panel = new GamePanel();
        add(panel);

        setVisible(true);
        panel.requestFocusInWindow();
    }

    public static void main(String[] args) {
        new Main();
    }
}