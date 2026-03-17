import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IndianFlag extends JPanel {

    private double time = 0;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int width = getWidth();
        int height = getHeight();
        int amplitude = height / 20;
        int wavelength = width;

        // Saffron stripe with gradient and wave
        GradientPaint saffronGrad = new GradientPaint(0, 0, new Color(255, 153, 51), 0, height / 3, new Color(255, 200, 0));
        Polygon saffronPoly = new Polygon();
        for (int x = 0; x <= width; x++) {
            int y = (int) (amplitude * Math.sin(2 * Math.PI * x / wavelength + time));
            saffronPoly.addPoint(x, y);
        }
        for (int x = width; x >= 0; x--) {
            saffronPoly.addPoint(x, height / 3);
        }
        g2d.setPaint(saffronGrad);
        g2d.fillPolygon(saffronPoly);

        // White stripe with wave
        Polygon whitePoly = new Polygon();
        for (int x = 0; x <= width; x++) {
            int y = (int) (height / 3 + amplitude * Math.sin(2 * Math.PI * x / wavelength + time));
            whitePoly.addPoint(x, y);
        }
        for (int x = width; x >= 0; x--) {
            int y = (int) (2 * height / 3 + amplitude * Math.sin(2 * Math.PI * x / wavelength + time));
            whitePoly.addPoint(x, y);
        }
        g2d.setColor(Color.WHITE);
        g2d.fillPolygon(whitePoly);

        // Green stripe with gradient and wave
        GradientPaint greenGrad = new GradientPaint(0, 2 * height / 3, new Color(19, 136, 8), 0, height, new Color(0, 100, 0));
        Polygon greenPoly = new Polygon();
        for (int x = 0; x <= width; x++) {
            int y = (int) (2 * height / 3 + amplitude * Math.sin(2 * Math.PI * x / wavelength + time));
            greenPoly.addPoint(x, y);
        }
        for (int x = width; x >= 0; x--) {
            greenPoly.addPoint(x, height);
        }
        g2d.setPaint(greenGrad);
        g2d.fillPolygon(greenPoly);

        // Ashoka Chakra with radial gradient
        int centerX = width / 2;
        int centerY = height / 2;
        int radius = Math.min(width, height) / 6;
        RadialGradientPaint chakraGrad = new RadialGradientPaint(new Point(centerX, centerY), radius, new float[]{0.0f, 1.0f}, new Color[]{new Color(0, 0, 139), new Color(0, 0, 70)});
        g2d.setPaint(chakraGrad);
        g2d.fillOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius);

        // Spokes of the chakra
        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < 24; i++) {
            double angle = i * Math.PI / 12;
            int x1 = centerX + (int) (radius * Math.cos(angle));
            int y1 = centerY + (int) (radius * Math.sin(angle));
            int x2 = centerX + (int) ((radius - 15) * Math.cos(angle));
            int y2 = centerY + (int) ((radius - 15) * Math.sin(angle));
            g2d.drawLine(x1, y1, x2, y2);
        }

        // Inner hub of the chakra
        g2d.setColor(Color.WHITE);
        int innerRadius = radius / 4;
        g2d.fillOval(centerX - innerRadius, centerY - innerRadius, 2 * innerRadius, 2 * innerRadius);

        // Text for Republic Day wish
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        String wish = "Happy Republic Day! First celebrated on January 26, 1950.";
        g2d.drawString(wish, 10, height - 60);

        // Fact-based message about justice, ethics, and duty
        String message = "Justice, ethics, and duty are fundamental principles in the Indian Constitution.";
        g2d.drawString(message, 10, height - 30);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Indian Flag");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        IndianFlag flag = new IndianFlag();
        frame.add(flag);
        frame.setVisible(true);

        Timer timer = new Timer(50, e -> {
            flag.time += 0.1;
            flag.repaint();
        });
        timer.start();
    }
}