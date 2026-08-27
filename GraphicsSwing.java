import java.awt.*;
import java.awt.image.*;
import java.util.*;
import javax.swing.*;

public class GraphicsSwing {
	public void midpointEllipse(Graphics g, int xc, int yc, int a, int b) {
		// R1
		int x = 0;
		int y = b;

		int aSquared = a * a;
		int bSquared = b * b;
		int twoASquared = 2 * aSquared;
		int twoBSquared = 2 * bSquared;

		int dx = 0;

		int dy = aSquared * y;

		int d = (int)(bSquared - aSquared * b + aSquared / 4);

		while (bSquared * x <= aSquared * y) {
			plot(g, x + xc, y + yc, 1);
			plot(g, -x + xc, y + yc, 1);
			plot(g, x + xc, -y + yc, 1);
			plot(g, -x + xc, -y + yc, 1);

			x++;
			d =d + twoBSquared * x + bSquared;
			
			if (d >= 0) {
				y--;
				d = d - twoASquared * y;
			}

		}
		// R2
		x = a;
		y = 0;

		d = (int)(aSquared - bSquared * a + bSquared / 4);

		while (bSquared * x >= aSquared * y) {
			plot(g, x + xc, y + yc, 1);
			plot(g, -x + xc, y + yc, 1);
			plot(g, x + xc, -y + yc, 1);
			plot(g, -x + xc, -y + yc, 1);

			y++;
			d = d + twoASquared * y + aSquared;
			
			if (d >= 0) {
				x--;
				d = d - twoBSquared * x;
			}

		}

	}

	public void midpointCircle(Graphics g, int xc, int yc, int r) {
		int x = 0;
		int y = r;
		int d = 1 - r;
		int dx = 2 * x;
		int dy = 2 * y;

		while (x <= y) {
			plot(g, x + xc, y + yc, 1);
			plot(g, -x + xc, y + yc, 1);
			plot(g, x + xc, -y + yc, 1);
			plot(g, -x + xc, -y + yc, 1);
			plot(g, y + xc, x + yc, 1);
			plot(g, -y + xc, x + yc, 1);
			plot(g, y + xc, -x + yc, 1);
			plot(g, -y + xc, -x + yc, 1);

			x++;
			dx += 2;
			d = d + dx + 1;

			if (d >= 0) {
				y--;
				dy -= 2;
				d -= dy;
			}
		}
	}

	public BufferedImage floodFill(BufferedImage m, int x, int y, Color targetColor, Color replaceColor) {
		Graphics2D g2 = m.createGraphics();

		Queue<Point> q = new LinkedList<>();
		if (m.getRGB(x, y) == targetColor.getRGB()) {
			g2.setColor(replaceColor);
			q.add(new Point(x, y));
			plot(g2, x, y, 1);
		}

		while (!q.isEmpty()) {
            Point p = q.poll();
            
            if (m.getRGB(p.x, p.y + 1) == targetColor.getRGB()) {
                g2.setColor(replaceColor);
                q.add(new Point(p.x, p.y + 1));
                plot(g2, p.x, p.y + 1, 1);
            }
            
            if (m.getRGB(p.x, p.y - 1) == targetColor.getRGB()) {
                g2.setColor(replaceColor);
                q.add(new Point(p.x, p.y - 1));
                plot(g2, p.x, p.y - 1, 1);
            }
            
            if (m.getRGB(p.x + 1, p.y) == targetColor.getRGB()) {
                g2.setColor(replaceColor);
                q.add(new Point(p.x + 1, p.y));
                plot(g2, p.x + 1, p.y, 1);
            }
            
            if (m.getRGB(p.x - 1, p.y) == targetColor.getRGB()) {
                g2.setColor(replaceColor);
                q.add(new Point(p.x - 1, p.y));
                plot(g2, p.x - 1, p.y, 1);
            }
        }

		return m;
	}

	public void polygon(Graphics g, int xs[], int ys[], int size) {
		for (int i = 0; i < size; i++) {
			bresenhamLine(g, xs[i], ys[i], xs[(i+1)%size], ys[(i+1)%size]);
		}
	}


	public void bezierCurve(Graphics g, int x1, int y1, int x2, int y2, int x3, int y3, int x4, int y4) {
		int numPoint = 500;
		double step = 1.0/numPoint;

		for (double t = 0; t <= 1; t += step) {
			int x = (int)(Math.pow(1 - t, 3) * x1 +
				3 * t * Math.pow(1 - t, 2) * x2 +
				3 * t * t * (1 - t) * x3 + 
				Math.pow(t, 3) * x4);
			int y = (int)(Math.pow(1 - t, 3) * x1 +
				3 * t * Math.pow(1 - t, 2) * y2 +
				3 * t * t * (1 - t) * y3 + 
				Math.pow(t, 3) * y4);
			plot(g, x, y, 1);
		}
	}

	public void multipleLine(Graphics g, int xs[], int ys[], int size) {
		for (int i = 0; i < size - 1; i++) {
			bresenhamLine(g, xs[i], ys[i], xs[i+1], ys[i+1]);
		}
	}

	public void bresenhamLine(Graphics g, int x1, int y1, int x2, int y2) {
		int dx = Math.abs(x1 - x2);
		int dy = Math.abs(y1 - y2);

		int sx = (x1 < x2) ? 1 : -1;
		int sy = (y1 < y2) ? 1 : -1;
		boolean isSwap = false;

		if (dy > dx) {
			dx = dy ^ dx;
			dy = dy ^ dx;
			dx = dy ^ dx;
			isSwap = true;
		}

		int D = 2 * dy - dx;

		int x = x1;
		int y = y1;

		for (int i = 1; i <= dx; i++) {
			plot(g, x, y, 1);

			if (D >= 0) {
				if (isSwap) x += sx;
				else y += sy;
				D -= 2 * dx;
			}
			
			if (isSwap) y += sy;
			else x += sx;

			D += 2 * dy;
		}
	}

	public void plot(Graphics g, int x, int y, int size) {
		g.fillRect(x, y, size, size);
	}
}
