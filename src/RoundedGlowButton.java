/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sadus
 */
import javax.swing.*;
import java.awt.*;


public class RoundedGlowButton extends JButton {

    public RoundedGlowButton(String text) {
        super(text);

        setForeground(Color.WHITE);
        setFont(new Font("Arial", Font.BOLD, 14));
        setBackground(new Color(25, 35, 65));

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();

        // Rounded seat background
        g2.setColor(getBackground());
        g2.fillRoundRect(3, 3, w-6, h-6, 18, 18);

        // Glowing border
        for (int i = 5; i >= 1; i--) {
            g2.setColor(new Color(180, 0, 255, 70));
            g2.setStroke(new BasicStroke(i));
            g2.drawRoundRect(
                3, 3, w-6, h-6, 18, 18
            );
        }

        // Bright border
        g2.setColor(new Color(80, 200, 255));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(3, 3, w-6, h-6, 18, 18);

        g2.dispose();

        super.paintComponent(g);
    }
}