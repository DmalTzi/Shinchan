import java.awt.*;
import javax.swing.*;

public class Shinchan extends JPanel implements Runnable {
    
    GraphicsSwing gs = new GraphicsSwing();

    double shinchanX = 100;
    double speed = 150;
    double walkTime = 0;

    public static void main(String[] args) {
        Shinchan m = new Shinchan();
        JFrame f = new JFrame();
        f.add(m);
        f.setTitle("Shinchan Animation");
        f.setSize(600, 600);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);

        (new Thread(m)).start();
    }

    public void paintComponent(Graphics g) {
        // ล้างหน้าจอทุกเฟรม
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, 600, 600);
        
        g2.setColor(Color.BLACK); // ตั้งสีเส้น

        // ---------------------------------------------------------
        // เรียกใช้ฟังก์ชันวาดรูปจาก GraphicsSwing (แทน g2.drawOval)
        // ---------------------------------------------------------
        int x = (int) shinchanX;
        int y = 300;

        // วาดหัวและตัว
        gs.midpointEllipse(g, x, y - 50, 60, 50); 
        gs.midpointEllipse(g, x, y + 20, 40, 40); 

        // คำนวณการแกว่งขา (ใช้ Math.sin คู่กับเวลาที่ผ่านไป)
        int legSwing = (int)(Math.sin(walkTime * 10) * 15);

        // วาดขา (สลับกันซ้ายขวา)
        gs.bresenhamLine(g, x - 15, y + 60, x - 15 + legSwing, y + 90);
        gs.bresenhamLine(g, x + 15, y + 60, x + 15 - legSwing, y + 90);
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
            if (shinchanX >= 500 || shinchanX <= 100) {
                speed = -speed;
            }

            // ---- Display ----
            repaint();
            
            // แนะนำให้ใส่ Thread.sleep(10) เพื่อไม่ให้ CPU ทำงานหนักเกินไปร้อยเปอร์เซ็นต์
            try {
                Thread.sleep(10);
            } catch (Exception e) {}
        }
    }
}
