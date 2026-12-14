package l1q4;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JFrame;
import javax.swing.JPanel;

/** L1Q4 (graphical version): opens a window with a vertical bar chart of the sales table. */
public class BarChart extends JPanel {
    private final String[] label = {"January", "February", "March", "April", "May", "June"};
    private final int[] sales = {2500, 1600, 2000, 2700, 3200, 800};

    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2 = (Graphics2D) graphics;

        int originX = 80;
        int originY = getHeight() - 70;
        int plotHeight = originY - 70;
        int slot = (getWidth() - originX - 30) / sales.length;
        int top = 4000; // highest value on the y axis

        g2.drawString("Table 1: Total Sales of Product A (2016)", originX, 35);

        // scale on the left, every 1000
        for (int v = 0; v <= top; v += 1000) {
            int y = originY - v * plotHeight / top;
            g2.drawString(Integer.toString(v), 30, y + 5);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(originX, y, getWidth() - 30, y);
            g2.setColor(Color.BLACK);
        }

        Color[] colours = {Color.ORANGE, Color.PINK, Color.CYAN, Color.GREEN, Color.MAGENTA, Color.YELLOW};
        for (int m = 0; m < sales.length; m++) {
            int barHeight = sales[m] * plotHeight / top;
            int x = originX + m * slot + slot / 4;
            int w = slot / 2;

            g2.setColor(colours[m]);
            g2.fillRect(x, originY - barHeight, w, barHeight);
            g2.setColor(Color.BLACK);
            g2.drawRect(x, originY - barHeight, w, barHeight);
            g2.drawString("" + sales[m], x + 4, originY - barHeight - 5);
            g2.drawString(label[m].substring(0, 3), x + 6, originY + 18);
        }

        g2.setStroke(new BasicStroke(2));
        g2.drawLine(originX, originY, getWidth() - 30, originY); // x axis
        g2.drawLine(originX, originY, originX, 60);              // y axis
        g2.drawString("Amount", 20, 55);
        g2.drawString("Month", getWidth() / 2, getHeight() - 25);
    }

    public static void main(String[] args) {
        JFrame window = new JFrame("Sales of Product A");
        window.add(new BarChart());
        window.setSize(720, 460);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);
    }
}
