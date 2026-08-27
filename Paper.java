import java.awt.*;
import javax.swing.*;

public class Paper extends JPanel {
    
    GraphicsSwing gs = new GraphicsSwing();

	    double shinchanX = 100;
    double speed = 150;
    double walkTime = 0;


    public static void main(String[] args) {
        Paper m = new Paper();
        JFrame f = new JFrame();
        f.add(m);
        f.setTitle("Shinchan Animation");
        f.setSize(600, 600);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);

    }

    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, 600, 600);
        
        g2.setColor(Color.BLACK); // ตั้งสีเส้น

        // ---------------------------------------------------------
        // เรียกใช้ฟังก์ชันวาดรูปจาก GraphicsSwing (แทน g2.drawOval)
        // ---------------------------------------------------------
        int x = (int) shinchanX;
        int y = 300;
		int[] leftArmX = {395, 422, 365, 363};
		int[] leftArmY = {251, 322, 326, 302};

		int[] bodyX = {382, 387, 206, 213};
		int[] bodyY = {326, 370, 370, 306};
		// 297
			
		int[] rightArmX = {395-181, 422-181, 365-181, 363-181};
		int[] rightArmY = {251, 322, 326, 302};
		gs.multipleLine(g, leftArmX, leftArmY, leftArmX.length);
		gs.multipleLine(g, bodyX, bodyY, bodyX.length);
		gs.multipleLine(g, rightArmX, rightArmY, rightArmX.length);
        // วาดหัวและตัว
        gs.midpointEllipse(g, x, y - 50, 60, 50); 
        gs.midpointEllipse(g, x, y + 20, 40, 40); 

        // คำนวณการแกว่งขา (ใช้ Math.sin คู่กับเวลาที่ผ่านไป)
        int legSwing = (int)(Math.sin(walkTime * 10) * 15);

        // วาดขา (สลับกันซ้ายขวา)
        gs.bresenhamLine(g, x - 15, y + 60, x - 15 + legSwing, y + 90);
        gs.bresenhamLine(g, x + 15, y + 60, x + 15 - legSwing, y + 90);
    }
}
