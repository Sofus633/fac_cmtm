import java.awt.*;
import javax.swing.*;

public class GraphicsApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(500, 500); // Change width and height as needed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MyComponent component = new MyComponent();
        frame.add(component);
        frame.setVisible(true);
    }
}

class MyComponent extends JComponent {
    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        g2.setStroke(new BasicStroke(20));
        g2.setColor(Color.GREEN);
        g2.drawLine(50, 100, 100, 50);

        g2.drawOval(150, 250, 50, 100);
        g2.fillOval(250, 250, 50, 100);

    }
}
