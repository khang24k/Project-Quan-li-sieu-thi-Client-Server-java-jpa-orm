package ui;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class BarChartPanel extends JPanel {
    private double[] values = new double[12];
    private String[] labels = {"T1", "T2", "T3", "T4", "T5", "T6", "T7", "T8", "T9", "T10", "T11", "T12"};
    private String title;
    private Color barColor;

    public BarChartPanel(String title, Color barColor) {
        this.title = title;
        this.barColor = barColor;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 300));
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setValues(double[] values) {
        if (values != null && values.length == 12) {
            this.values = values;
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int padding = 20;
        int topPadding = 50; 
        int bottomPadding = 30;
        int gap = width < 500 ? 2 : 10;
        int barWidth = (width - 2 * padding - 11 * gap) / 12;
        if (barWidth < 5) barWidth = 5;

        double max = 0;
        for (double v : values) {
            if (v > max) max = v;
        }
        if (max == 0) max = 1; // avoid division by zero

        // Draw title
        g2.setFont(new Font("Segoe UI", Font.BOLD, width < 500 ? 14 : 18));
        g2.setColor(new Color(24, 24, 27));
        FontMetrics fmTitle = g2.getFontMetrics();
        g2.drawString(title, width / 2 - fmTitle.stringWidth(title) / 2, 25);

        // Draw axes
        g2.setColor(new Color(228, 228, 231));
        g2.drawLine(padding, height - bottomPadding, width - padding, height - bottomPadding); // X axis

        int startX = padding + (width - 2 * padding - (12 * barWidth + 11 * gap)) / 2;

        for (int i = 0; i < 12; i++) {
            int x = startX + i * (barWidth + gap);
            int barHeight = (int) ((values[i] / max) * (height - bottomPadding - topPadding));
            int y = height - bottomPadding - barHeight;

            // Draw Bar
            g2.setColor(barColor);
            g2.fillRoundRect(x, y, barWidth, barHeight, 5, 5);

            // Draw Value
            if (values[i] > 0) {
                String valStr = formatValue(values[i]);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, width < 500 ? 9 : 11));
                g2.setColor(new Color(82, 82, 91));
                FontMetrics fm = g2.getFontMetrics();
                int textX = x + (barWidth - fm.stringWidth(valStr)) / 2;
                g2.drawString(valStr, textX, y - 5);
            }

            // Draw Label
            g2.setFont(new Font("Segoe UI", Font.BOLD, width < 500 ? 10 : 12));
            g2.setColor(new Color(24, 24, 27));
            FontMetrics fm = g2.getFontMetrics();
            int labelX = x + (barWidth - fm.stringWidth(labels[i])) / 2;
            g2.drawString(labels[i], labelX, height - bottomPadding + 15);
        }
    }

    private String formatValue(double value) {
        if (value >= 1_000_000_000) return new DecimalFormat("#.#B").format(value / 1_000_000_000.0);
        if (value >= 1_000_000) return new DecimalFormat("#.#M").format(value / 1_000_000.0);
        if (value >= 1_000) return new DecimalFormat("#.#K").format(value / 1_000.0);
        return new DecimalFormat("#,###").format(value);
    }
}
