import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class Shinchan extends JPanel implements Runnable {

    GraphicsSwing gs = new GraphicsSwing();
    BufferedImage image;

    double shinchanX = 100;
    double speed = 150;
    double walkTime = 0;

    public static void main(String[] args) {
        Shinchan m = new Shinchan();
        JFrame f = new JFrame();
        f.add(m);
        f.setTitle("Shinchan Animation");
        f.setSize(800, 800);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);

        (new Thread(m)).start();
    }

    public Shinchan() {
        image = new BufferedImage(800, 800, BufferedImage.TYPE_INT_RGB);
        drawShinchan();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
    }

    private void drawShinchan() {
        Graphics2D g = image.createGraphics();
        g.setColor(new Color(210, 205, 195));
        g.fillRect(0, 0, 800, 800);
        g.setColor(new Color(170, 220, 245));
        g.fillRect(0, 250, 800, 550);
        g.setColor(new Color(120, 100, 70));
        g.fillRect(0, 0, 800, 80);
        g.fillRect(0, 120, 800, 35);
        g.setColor(new Color(100, 85, 65));
        g.fillRect(300, 250, 25, 550);
        g.fillRect(500, 250, 25, 550);
        g.setColor(new Color(120, 100, 70));
        g.fillPolygon(new int[] {390, 430, 500, 465}, new int[] {80, 80, 250, 250}, 4);

        Graphics2D character = (Graphics2D) g.create();
        character.translate((int) shinchanX - 400, 0);
        drawPolygon(character, new Color(230, 40, 50), Color.BLACK,
            new int[] {285, 250, 205, 230, 270, 310},
            new int[] {390, 380, 330, 410, 430, 420});
        drawPolygon(character, new Color(230, 40, 50), Color.BLACK,
            new int[] {490, 530, 575, 550, 510, 470},
            new int[] {420, 430, 330, 380, 390, 410});
        character.setColor(new Color(45, 28, 20));
        gs.midpointEllipse(character, 400, 310, 140, 130);
        character.setColor(new Color(255, 220, 150));
        character.fillOval(315, 270, 170, 160);
        drawPolygon(character, new Color(255, 235, 120), new Color(120, 100, 40),
            new int[] {280, 330, 400, 470, 520, 550, 500, 460, 400, 340, 300, 250},
            new int[] {390, 360, 370, 360, 390, 440, 480, 500, 510, 500, 480, 440});
        drawPolygon(character, new Color(250, 205, 175), null,
            new int[] {300, 335, 325, 285}, new int[] {480, 480, 620, 620});
        drawPolygon(character, new Color(250, 205, 175), null,
            new int[] {465, 500, 515, 480}, new int[] {480, 480, 620, 620});

        int legSwing = (int) (Math.sin(walkTime * 10) * 15);
        character.setColor(Color.BLACK);
        gs.bresenhamLine(character, 300, 480, 285 + legSwing, 620);
        gs.bresenhamLine(character, 500, 480, 515 - legSwing, 620);
        drawPolygon(character, Color.WHITE, Color.BLACK,
            new int[] {270, 305, 330, 315, 275, 240},
            new int[] {600, 600, 630, 650, 650, 625});
        drawPolygon(character, Color.WHITE, Color.BLACK,
            new int[] {480, 510, 550, 570, 550, 500},
            new int[] {600, 600, 625, 630, 650, 650});
        character.setColor(new Color(255, 205, 175));
        character.fillOval(200, 320, 35, 50);
        character.fillOval(565, 320, 35, 50);
        character.setColor(new Color(45, 28, 20));
        gs.midpointEllipse(character, 400, 260, 125, 90);
        character.setColor(Color.BLACK);
        gs.midpointCircle(character, 355, 320, 7);
        gs.midpointCircle(character, 445, 320, 7);
        gs.bezierCurve(character, 370, 350, 385, 365, 415, 365, 430, 350);
        character.setColor(Color.WHITE);
        character.fillOval(330, 295, 12, 12);
        character.fillOval(420, 295, 12, 12);
        character.dispose();
        g.dispose();
        repaint();
    }

    private void drawPolygon(Graphics2D g, Color fill, Color outline, int[] x, int[] y) {
        g.setColor(fill);
        g.fillPolygon(x, y, x.length);
        if (outline != null) {
            g.setColor(outline);
            g.drawPolygon(x, y, x.length);
        }
    }

    public void run() {
        double lastTime = System.currentTimeMillis();
        double currentTime, elapsedTime;

        while (true) {
            currentTime = System.currentTimeMillis();
            elapsedTime = currentTime - lastTime;
            lastTime = currentTime;

            // ---- Logic การเคลื่อนที่ ----

            // 1. เดินซ้ายขวาตาม elapsedTime
            shinchanX += speed * (elapsedTime / 1000.0);

            // 2. สะสมเวลาเพื่อเอาไปคำนวณการแกว่งขา
            walkTime += (elapsedTime / 1000.0);

            // 3. เช็คชนขอบจอ (ถ้าชนให้สลับความเร็วเป็นติดลบ/บวก เพื่อกลับหลังหัน)
            if (shinchanX >= 700 || shinchanX <= 100) {
                speed = -speed;
            }

            // ---- Display ----
            repaint();

            // แนะนำให้ใส่ Thread.sleep(10) เพื่อไม่ให้ CPU ทำงานหนักเกินไปร้อยเปอร์เซ็นต์
            try {
                Thread.sleep(10);
            } catch (Exception e) {
            }
        }
    }
}
