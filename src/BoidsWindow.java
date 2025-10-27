import javax.swing.*;

public class BoidsWindow extends JFrame {

    public BoidsWindow() {
        setTitle("Boids Simulation");
        setSize(Constants.WIDTH, Constants.HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new BoidsPanel());
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BoidsWindow());
    }
}
