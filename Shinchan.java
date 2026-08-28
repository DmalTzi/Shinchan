import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class Shinchan extends JPanel implements Runnable {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 800;
    private static final double ORIGINAL_SCALE = 4.0 / 3.0;
    private static final int FRAME_DURATION = 1000;
    private static final int LOOP_FRAME_DURATION = 500;

    private final GraphicsSwing gs = new GraphicsSwing();
    private final BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
    private volatile int frameIndex;

    private final Color outline = new Color(15, 13, 11);
    private final Color skin = new Color(254, 200, 166);
    private final Color skinShadow = new Color(244, 188, 155);
    private final Color shirt = new Color(216, 42, 48);
    private final Color shirtShadow = new Color(172, 28, 33);
    private final Color shorts = new Color(254, 233, 98);
    private final Color shortsShadow = new Color(210, 183, 66);
    private final Color hair = new Color(32, 23, 17);
    private final Color sock = new Color(250, 250, 250);
    private final Color sockShadow = new Color(245, 245, 246);

    public static void main(String[] args) {
        Shinchan panel = new Shinchan();
        JFrame frame = new JFrame("Shinchan Animation");
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        new Thread(panel).start();
    }

    public Shinchan() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D frame = image.createGraphics();
        frame.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        frame.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        background(frame);
        // air(frame);
        switch (frameIndex) {
        case 0 -> stand(frame);
        case 1 -> air(frame);
        case 2 -> stand(frame);
        case 3 -> bow(frame);
        case 4 -> right(frame);
        case 5 -> left(frame);
        }
        frame.dispose();
        graphics.drawImage(image, 0, 0, getWidth(), getHeight(), null);
    }

    private void background(Graphics2D g) {
        solidRectangle(g, 0, 0, 599, 599, new Color(198, 191, 184));
        solidRectangle(g, 0, 0, 599, 66, new Color(191, 156, 113));
        solidRectangle(g, 0, 17, 599, 67, new Color(122, 91, 58));
        g.setColor(outline);
        drawLine(g, 0, 17, 599, 17);
        drawLine(g, 0, 67, 599, 67);
        solidRectangle(g, 0, 68, 599, 198, new Color(187, 181, 173));
        g.setColor(new Color(65, 58, 51));
        drawLine(g, 0, 119, 599, 119);
        drawLine(g, 0, 198, 599, 198);
        drawFilledShape(g, new int[] { 326, 505, 455, 298 }, new int[] { 68, 68, 198, 198 },
                new Color(133, 103, 69), outline);
        drawFilledShape(g, new int[] { 306, 340, 324, 289 }, new int[] { 68, 68, 198, 198 },
                new Color(165, 158, 149), outline);
        solidRectangle(g, 0, 199, 599, 390, new Color(202, 201, 204));
        solidRectangle(g, 0, 390, 599, 423, new Color(111, 88, 60));
        g.setColor(outline);
        drawLine(g, 0, 390, 599, 390);
        drawLine(g, 0, 423, 599, 423);
        solidRectangle(g, 0, 424, 599, 548, new Color(74, 65, 56));
        window(g, 0, 112);
        window(g, 128, 295);
        window(g, 311, 585);
        solidRectangle(g, 0, 549, 599, 599, new Color(181, 141, 98));
        g.setColor(new Color(92, 66, 42));
        drawLine(g, 0, 549, 599, 549);
        drawLine(g, 0, 575, 599, 575);
        drawBubble(g, 46, 86, 43, 36);
        drawBubble(g, 492, 37, 21, 31);
        drawBubble(g, 459, 76, 10, 16);
        drawBubble(g, 563, 297, 16, 37);
        drawBubble(g, 25, 356, 8, 13);
    }

    private void window(Graphics2D g, int left, int rightEdge) {
        drawFilledShape(g, new int[] { left, rightEdge, rightEdge, left }, new int[] { 430, 430, 541, 541 },
                new Color(112, 198, 241), outline);
        int width = rightEdge - left;
        drawFilledShape(g, new int[] { left, left + width / 3, left + width / 3 + 17, left },
                new int[] { 494, 430, 430, 518 }, new Color(205, 241, 255), null);
    }

    private void drawBubble(Graphics2D g, int cx, int cy, int rx, int ry) {
        int[] xs = ellipseX(cx, rx, 36);
        int[] ys = ellipseY(cy, ry, 36);
        drawFilledShape(g, xs, ys, new Color(174, 226, 250), Color.WHITE);
        g.setColor(Color.WHITE);
        drawLine(g, cx - rx / 3, cy - ry / 3, cx - rx / 5, cy - ry / 2);
    }

    private void stand(Graphics2D g) {
        drawRaisedArms(g, 0, 30, -10);
        drawEars(g, 160, 440, 253 + 10, 22, 30);
        drawLegs(g, 2, 0, -14);
        drawShirt(g, 0, 12);

        drawHead(g, 300, 243 + 10, 148 - 20, 95);

        drawShorts(g, 0, 0, 0);
        drawFeet(g, 2, 0, -14);
    }

    private void left(Graphics2D g) {
        drawRaisedArms(g, 0, 54, 0);
        drawLegs(g, 2, 0, -14);
        drawShirt(g, 0, 24);
        // drawHead(g, 300, 258, 130, 89);
        drawEars(g, 160, 440, 270 + 20, 22, 30);
        drawHead(g, 300, 260 + 20, 148 - 20, 95);

        // drawShirt(g, -4, 32);
        int[] xs = { 307, 291, 272, 251, 229, 209, 190, 175, 164, 158, 159, 166, 178, 194,
                213, 236, 259, 279, 293, 300, 307, 317, 332, 351, 373, 393, 406, 412,
                410, 402, 389, 372, 351, 330 };
        int[] ys = { 348, 337, 329, 326, 329, 338, 352, 371, 395, 422, 449, 474, 488, 496,
                500, 501, 499, 494, 483, 471, 481, 490, 496, 499, 499, 496, 489, 473,
                449, 422, 394, 372, 356, 349 };
        drawFilledShape(g, xs, ys, shorts, outline);
        drawLeanShadow(g, false, xs, ys);
        g.setColor(outline);
        outlinePolygon(g, xs, ys);
        drawCurve(g, 305, 353, 316, 368, 318, 384, 315, 398);
        drawFeet(g, 2, 0, -14);
    }

    private void right(Graphics2D g) {
        drawRaisedArms(g, 0, 50, -10);
        drawLegs(g, 2, 0, -14);
        drawShirt(g, 0, 12);
        drawEars(g, 160, 440, 270, 22, 34);
        drawHead(g, 300, 260 + 10, 148 - 20, 95);
        // drawShirt(g, 4, 12);
        int[] xs = { 293, 309, 328, 349, 371, 391, 410, 425, 436, 442, 441, 434, 422, 406,
                387, 364, 341, 321, 307, 300, 293, 283, 268, 249, 227, 207, 194, 188,
                190, 198, 211, 228, 249, 270 };
        int[] ys = { 348, 337, 329, 326, 329, 338, 352, 371, 395, 422, 449, 474, 488, 496,
                500, 501, 499, 494, 483, 471, 481, 490, 496, 499, 499, 496, 489, 473,
                449, 422, 394, 372, 356, 349 };
        drawFilledShape(g, xs, ys, shorts, outline);
        drawLeanShadow(g, true, xs, ys);
        g.setColor(outline);
        outlinePolygon(g, xs, ys);
        drawCurve(g, 295, 353, 284, 368, 282, 384, 285, 398);
        drawFeet(g, 2, 0, -15);
    }

    private void bow(Graphics2D g) {
        drawRaisedArms(g, 0, 50, -12);
        drawEars(g, 160, 440, 270, 22, 31);
        drawLegs(g, 2, 0, -14);
        int[] shirtX = roundedTrapezoidX(198, 402, 230, 370);
        int[] shirtY = offset(roundedTrapezoidY(323, 410), 12);

        drawHead(g, 300, 260 + 10, 148 - 20, 95);

        drawFilledShape(g, shirtX, shirtY, shirt, outline);
        int[] shirtShadowX = { 176, 205, 240, 275, 300, 325, 360, 395, 424,
                410, 378, 340, 300, 260, 222, 190 };
        int[] shirtShadowY = offset(new int[] { 356, 369, 385, 396, 399, 396, 385, 369, 356,
                387, 399, 405, 408, 405, 399, 387 }, 12);
        drawClippedShape(g, shirtShadowX, shirtShadowY, shirtX, shirtY, shirtShadow);
        g.setColor(outline);
        outlinePolygon(g, shirtX, shirtY);
        int[] shortsX = { 300, 278, 255, 229, 207, 190, 178, 171, 169, 172, 181, 197, 220,
                251, 278, 294, 300, 306, 322, 349, 380, 403, 419, 428, 431, 429, 422, 410,
                393, 371, 345, 322 };
        int[] shortsY = { 341, 335, 333, 337, 348, 366, 389, 417, 446, 469, 486, 494, 498,
                499, 496, 490, 485, 490, 496, 499, 498, 494, 486, 469, 446, 417, 389, 366,
                348, 337, 333, 335 };
        drawFilledShape(g, shortsX, shortsY, shorts, outline);
        drawShortsShadow(g, 0, 0, 0, shortsX, shortsY);
        g.setColor(outline);
        outlinePolygon(g, shortsX, shortsY);
        drawCurve(g, 300, 341, 294, 350, 294, 365, 300, 374);
        drawCurve(g, 300, 456, 306, 465, 306, 480, 300, 489);
        drawFeet(g, 2, 0, -15);
    }

    private void air(Graphics2D g) {
        drawAirLegs(g);

        drawEars(g, 160, 440, 221, 23, 34);
        drawHead(g, 300, 211 + 10, 148 - 20, 100);
        int[] leftSleeveX = { 200, 190, 155, 123, 105, 95, 87, 90, 102, 135, 170, 194 };
        int[] leftSleeveY = { 289, 286, 273, 257, 250, 247, 252, 264, 280, 295, 305, 320 };
        int[] rightSleeveX = mirror(leftSleeveX, 300);
        drawFilledShape(g, leftSleeveX, leftSleeveY, shirt, outline);
        drawFilledShape(g, rightSleeveX, leftSleeveY, shirt, outline);
        int[] leftSleeveShadowX = { 101, 108, 120, 135, 155, 174, 187, 180, 164, 145, 125, 112 };
        int[] leftSleeveShadowY = offset(new int[] { 258, 274, 289, 304, 321, 331, 318, 309, 296, 282, 268, 254 }, 12);
        drawClippedShape(g, leftSleeveShadowX, leftSleeveShadowY,
                leftSleeveX, leftSleeveY, shirtShadow);
        drawClippedShape(g, mirror(leftSleeveShadowX, 300), leftSleeveShadowY,
                rightSleeveX, leftSleeveY, shirtShadow);
        g.setColor(outline);
        outlinePolygon(g, leftSleeveX, leftSleeveY);
        outlinePolygon(g, rightSleeveX, leftSleeveY);
        int[] leftHandX = { 101, 105, 107, 108, 106, 103, 98, 93, 88, 84, 81, 80, 81, 84, 88, 92, 97, 101, 104, 105 };
        int[] leftHandY = { 253, 247, 241, 235, 231, 228, 230, 234, 240, 247, 255, 262, 269, 275, 279, 281, 279, 275,
                269, 262 };
        int[] rightHandX = mirror(leftHandX, 300);
        drawFilledShape(g, leftHandX, leftHandY, skin, outline);
        drawFilledShape(g, rightHandX, leftHandY, skin, outline);
        int[] leftHandShadowX = { 93, 97, 103, 109, 114, 115, 111, 105, 99, 95 };
        int[] leftHandShadowY = { 244, 253, 261, 267, 268, 263, 269, 270, 264, 255 };
        drawClippedShape(g, leftHandShadowX, leftHandShadowY,
                leftHandX, leftHandY, skinShadow);
        drawClippedShape(g, mirror(leftHandShadowX, 300), leftHandShadowY,
                rightHandX, leftHandY, skinShadow);
        g.setColor(outline);
        outlinePolygon(g, leftHandX, leftHandY);
        outlinePolygon(g, rightHandX, leftHandY);
        int[] shortsX = { 300, 270, 238, 206, 173, 143, 121, 110, 112, 129, 153, 181, 208,
                235, 258, 278, 300, 322, 342, 365, 392, 419, 447, 471, 488, 490, 479, 457,
                427, 394, 362, 330 };
        int[] shortsY = { 286, 274, 270, 275, 289, 311, 337, 366, 399, 430, 454, 469, 471,
                456, 439, 447, 452, 447, 439, 456, 471, 469, 454, 430, 399, 366, 337, 311,
                289, 275, 270, 274 };
        drawFilledShape(g, shortsX, shortsY, shorts, outline);
        int[] shadowX = { 90, 115, 145, 180, 215, 245, 270, 288, 300, 312, 330, 355, 385, 420,
                455, 485, 510, 510, 90 };
        int[] shadowY = { 386, 409, 430, 447, 457, 460, 455, 444, 430, 444, 455, 460, 457, 447,
                430, 409, 386, 520, 520 };
        drawClippedShape(g, shadowX, shadowY, shortsX, shortsY, shortsShadow);
        g.setColor(outline);
        outlinePolygon(g, shortsX, shortsY);
        drawCurve(g, 300, 292, 294, 301, 294, 312, 300, 321);
    }

    private void drawRaisedArms(Graphics2D g, int dx, int dy, int spread) {
        int[] leftX = offset(
                new int[] { 108, 111, 116, 123, 160, 205, 247, 258, 262, 258, 250, 242, 200, 158, 120, 111, 108 },
                dx - spread);
        int[] leftY = offset(
                new int[] { 263, 257, 254, 258, 273, 294, 313, 320, 329, 338, 343, 340, 321, 301, 280, 276, 270 }, dy);
        int[] rightX = mirror(leftX, 300 + dx);
        int[] rightY = leftY.clone();
        drawFilledShape(g, leftX, leftY, shirt, outline);
        drawFilledShape(g, rightX, rightY, shirt, outline);
        int[] leftShadeX = offset(new int[] { 113, 143, 177, 211, 244, 262, 238, 207, 174, 143 }, dx - spread);
        int[] leftShadeY = offset(new int[] { 271, 292, 316, 339, 358, 368, 362, 347, 327, 300 }, dy);
        drawClippedShape(g, leftShadeX, leftShadeY, leftX, leftY, shirtShadow);
        drawClippedShape(g, mirror(leftShadeX, 300 + dx), leftShadeY,
                rightX, rightY, shirtShadow);
        g.setColor(outline);
        outlinePolygon(g, leftX, leftY);
        outlinePolygon(g, rightX, rightY);
        int[] leftHandX = offset(
                new int[] { 106 + 5, 110 + 5, 112 + 5, 113 + 5, 111 + 5, 108, 103 + 5, 98 + 5, 93 + 5, 89 + 5, 86 + 5,
                        85 + 5, 86 + 5, 89 + 5, 93 + 5, 97 + 5, 102 + 5, 106 + 5, 109 + 5, 110 + 5 },
                dx - spread);
        int[] leftHandY = offset(
                new int[] { 256 + 5, 250 + 5, 244 + 5, 238, 234, 231 + 5, 233 + 5, 237 + 5, 243 + 5, 250 + 5, 258 + 5,
                        265 + 5, 272 + 5, 278 + 5, 282 + 5, 284 + 5, 282 + 5, 278 + 5,
                        272 + 5, 265 + 5 },
                dy - 7);
        int[] rightHandX = mirror(leftHandX, 300 + dx);
        int[] rightHandY = leftHandY.clone();
        drawFilledShape(g, leftHandX, leftHandY, skin, outline);
        drawFilledShape(g, rightHandX, rightHandY, skin, outline);
        int[] leftHandShadowX = offset(new int[] { 98, 102, 108, 114, 119, 120, 116, 110, 104, 100 }, dx - spread);
        int[] leftHandShadowY = offset(new int[] { 247, 256, 264, 270, 271, 266, 272, 273, 267, 258 }, dy);
        drawClippedShape(g, leftHandShadowX, leftHandShadowY,
                leftHandX, leftHandY, skinShadow);
        drawClippedShape(g, mirror(leftHandShadowX, 300 + dx), leftHandShadowY,
                rightHandX, rightHandY, skinShadow);
        g.setColor(outline);
        outlinePolygon(g, leftHandX, leftHandY);
        outlinePolygon(g, rightHandX, rightHandY);
    }

    private void drawEars(Graphics2D g, int leftCenter, int rightCenter, int centerY, int radiusX, int radiusY) {
        int[] leftX = ellipseX(leftCenter, radiusX, 30);
        int[] leftY = ellipseY(centerY, radiusY, 30);
        int[] rightX = ellipseX(rightCenter, radiusX, 30);
        int[] rightY = ellipseY(centerY, radiusY, 30);
        drawFilledShape(g, leftX, leftY, skin, outline);
        drawFilledShape(g, rightX, rightY, skin, outline);
        int[] leftShadeX = { leftCenter - radiusX + 4, leftCenter - radiusX / 2, leftCenter,
                leftCenter + radiusX / 2, leftCenter + radiusX - 4, leftCenter + radiusX - 2,
                leftCenter + radiusX / 2, leftCenter, leftCenter - radiusX / 2, leftCenter - radiusX + 2 };
        int[] leftShadeY = { centerY + radiusY / 4, centerY + radiusY / 2, centerY + radiusY * 2 / 3,
                centerY + radiusY / 2, centerY + radiusY / 4, centerY + radiusY / 2,
                centerY + radiusY * 3 / 4, centerY + radiusY - 2,
                centerY + radiusY * 3 / 4, centerY + radiusY / 2 };
        drawClippedShape(g, leftShadeX, leftShadeY, leftX, leftY, skinShadow);
        drawClippedShape(g, offset(leftShadeX, rightCenter - leftCenter), leftShadeY,
                rightX, rightY, skinShadow);
        g.setColor(outline);
        outlinePolygon(g, leftX, leftY);
        outlinePolygon(g, rightX, rightY);
        g.setColor(new Color(111, 66, 45));
        drawCurve(g, leftCenter + 3, centerY - radiusY / 3,
                leftCenter - 5, centerY, leftCenter - 3, centerY + radiusY / 3,
                leftCenter + 6, centerY + radiusY / 2);
        drawCurve(g, rightCenter - 3, centerY - radiusY / 3,
                rightCenter + 5, centerY, rightCenter + 3, centerY + radiusY / 3,
                rightCenter - 6, centerY + radiusY / 2);
    }

    private void drawHead(Graphics2D g, int cx, int cy, int rx, int ry) {
        int[] xs = ellipseX(cx, rx, 72);
        int[] ys = ellipseY(cy, ry, 72);
        drawFilledShape(g, xs, ys, hair, outline);
        g.setColor(outline);
        outlinePolygon(g, xs, ys);
    }

    private void drawShirt(Graphics2D g, int dx, int dy) {
        int[] xs = offset(roundedTrapezoidX(195, 405, 230, 370), dx);
        int[] ys = offset(roundedTrapezoidY(303, 410), dy);
        drawFilledShape(g, xs, ys, shirt, outline);
        int[] shadeX = offset(new int[] { 170, 193, 225, 260, 290, 300, 310, 340, 375, 407, 430,
                420, 392, 360, 325, 300, 275, 240, 208, 180 }, dx);
        int[] shadeY = offset(new int[] { 323, 342, 362, 379, 389, 392, 389, 379, 362, 342, 323,
                365, 389, 401, 405, 407, 405, 401, 389, 365 }, dy);
        drawClippedShape(g, shadeX, shadeY, xs, ys, shirtShadow);
        g.setColor(outline);
        outlinePolygon(g, xs, ys);
    }

    private int[] roundedTrapezoidX(int topLeft, int topRight, int bottomLeft, int bottomRight) {
        return new int[] { topLeft + 12, topRight - 12, topRight - 4, topRight,
                bottomRight + 5, bottomRight + 2, bottomRight - 8, bottomLeft + 8,
                bottomLeft - 2, bottomLeft - 5, topLeft, topLeft + 4 };
    }

    private int[] roundedTrapezoidY(int top, int bottom) {
        return new int[] { top, top, top + 3, top + 12, bottom - 12, bottom - 4,
                bottom, bottom, bottom - 4, bottom - 12, top + 12, top + 3 };
    }

    private void drawShorts(Graphics2D g, int dx, int dy, int skew) {
        int[] xs = offset(new int[] { 300, 284, 264, 242, 221, 203, 190, 184, 182, 183, 190, 204,
                224, 247, 269, 286, 300, 314, 331, 353, 376, 396, 410, 417, 418, 416, 410,
                397, 379, 358, 336, 316 }, dx);
        int[] ys = offset(new int[] { 359, 354, 351, 352, 358, 370, 389, 413, 439, 463, 475, 481,
                485, 487, 485, 481, 487, 481, 485, 487, 485, 481, 475, 463, 439, 413, 389,
                370, 358, 352, 351, 354 }, dy);
        for (int i = 0; i < xs.length; i++) {
            xs[i] += (ys[i] - 420) * skew / 100;
        }
        drawFilledShape(g, xs, ys, shorts, outline);
        drawShortsShadow(g, dx, dy, skew, xs, ys);
        g.setColor(outline);
        outlinePolygon(g, xs, ys);
        drawCurve(g, 300 + dx, 366 + dy, 294 + dx, 375 + dy,
                294 + dx, 385 + dy, 300 + dx, 394 + dy);
    }

    private void drawLeanShadow(Graphics2D g, boolean leanRight, int[] shortsX, int[] shortsY) {
        int[] xs = { 145, 175, 207, 235, 258, 278, 291, 300, 315, 338, 365, 395, 425,
                430, 402, 375, 348, 325, 308, 300, 286, 265, 240, 210, 175, 150 };
        int[] ys = { 448, 461, 471, 477, 475, 466, 456, 450, 469, 484, 494, 498, 486,
                505, 502, 501, 500, 496, 489, 483, 492, 498, 501, 499, 495, 486 };
        if (leanRight) {
            xs = mirror(xs, 300);
        }
        drawClippedShape(g, xs, ys, shortsX, shortsY, shortsShadow);
    }

    private void drawShortsShadow(Graphics2D g, int dx, int dy, int skew,
            int[] shortsX, int[] shortsY) {
        int[] xs = offset(new int[] { 140, 165, 180, 195, 205, 218, 230, 241, 250, 257, 262, 268, 276, 288,
                300, 312, 324, 332, 338, 343, 350, 359, 370, 382, 395, 405, 415, 420, 435, 460, 460, 140 }, dx);
        int[] ys = offset(new int[] { 440, 445, 450, 456, 463, 469, 475, 480, 483, 484, 485, 484, 482, 478,
                470, 478, 482, 484, 485, 484, 483, 480, 475, 469, 463, 456, 450, 445, 440, 440, 520, 520 }, dy);
        for (int i = 0; i < xs.length; i++) {
            xs[i] += (ys[i] - 420) * skew / 100;
        }
        drawClippedShape(g, xs, ys, shortsX, shortsY, shortsShadow);
    }

    private void drawLegs(Graphics2D g, int dx, int dy, int spread) {
        int[] leftX = offset(new int[] { 211, 264, 254, 226 }, dx - spread);
        int[] leftY = offset(new int[] { 474, 474, 535, 535 }, dy);
        int[] rightX = offset(new int[] { 336, 389, 374, 346 }, dx + spread);
        int[] rightY = leftY.clone();
        drawFilledShape(g, leftX, leftY, skin, outline);
        drawFilledShape(g, rightX, rightY, skin, outline);
        int[] leftShadowX = { leftX[0] + 5, leftX[1] - 2, leftX[2], leftX[3] };
        int[] leftShadowY = { 509 + dy, 509 + dy, 535 + dy, 535 + dy };
        int[] rightShadowX = { rightX[0] + 2, rightX[1] - 5, rightX[2], rightX[3] };
        drawClippedShape(g, leftShadowX, leftShadowY, leftX, leftY, skinShadow);
        drawClippedShape(g, rightShadowX, leftShadowY, rightX, rightY, skinShadow);
        g.setColor(outline);
        outlinePolygon(g, leftX, leftY);
        outlinePolygon(g, rightX, rightY);
    }

    private void drawFeet(Graphics2D g, int dx, int dy, int spread) {
        int[] leftX = offset(new int[] { 226, 254, 257, 260, 258, 251, 240, 226, 217, 213, 214, 219 }, dx - spread);
        int[] leftY = offset(new int[] { 526, 526, 540, 550, 559, 566, 570, 570, 566, 558, 546, 536 }, dy);
        int[] rightX = mirror(leftX, 300 + dx);
        int[] rightY = leftY.clone();
        drawFilledShape(g, leftX, leftY, sock, outline);
        drawFilledShape(g, rightX, rightY, sock, outline);
        int[] leftShadowX = offset(new int[] { 244, 254, 258, 258, 251, 240, 226, 217, 223, 235 },
                dx - spread);
        int[] leftShadowY = offset(new int[] { 537, 542, 550, 558, 565, 569, 569, 565, 559, 550 }, dy);
        drawClippedShape(g, leftShadowX, leftShadowY, leftX, leftY, sockShadow);
        drawClippedShape(g, mirror(leftShadowX, 300 + dx), leftShadowY,
                rightX, rightY, sockShadow);
        g.setColor(outline);
        outlinePolygon(g, leftX, leftY);
        outlinePolygon(g, rightX, rightY);
    }

    private void drawAirLegs(Graphics2D g) {
        int[] leftLegX = { 214, 188, 158, 128, 98, 80, 81, 98, 128, 158, 188, 214, 230, 229 };
        int[] leftLegY = { 390, 393, 398, 404, 413, 420, 428, 435, 436, 433, 428, 420, 409, 398 };
        drawFilledShape(g, leftLegX, leftLegY, skin, outline);
        drawFilledShape(g, mirror(leftLegX, 300), leftLegY, skin, outline);
        int[] leftLegShadowX = { 82, 100, 130, 160, 190, 218, 226, 212, 184, 154, 124, 98 };
        int[] leftLegShadowY = { 421, 429, 434, 432, 427, 418, 409, 421, 429, 434, 436, 432 };
        int[] rightLegX = mirror(leftLegX, 300);
        drawClippedShape(g, leftLegShadowX, leftLegShadowY,
                leftLegX, leftLegY, skinShadow);
        drawClippedShape(g, mirror(leftLegShadowX, 300), leftLegShadowY,
                rightLegX, leftLegY, skinShadow);
        g.setColor(outline);
        outlinePolygon(g, leftLegX, leftLegY);
        outlinePolygon(g, rightLegX, leftLegY);
        int[] leftFootX = { 91, 87, 84, 78, 72, 65, 59, 54, 54, 58, 65, 72, 79, 86, 91, 88, 84, 80 };
        int[] leftFootY = { 416, 412, 406, 400, 394, 389, 389, 393, 400, 407, 415, 424, 432, 437, 438, 432, 424, 420 };
        int[] rightFootX = mirror(leftFootX, 300);
        drawFilledShape(g, leftFootX, leftFootY, sock, outline);
        drawFilledShape(g, rightFootX, leftFootY, sock, outline);
        int[] leftFootShadowX = { 55, 63, 73, 82, 90, 95, 92, 86, 78, 69, 61 };
        int[] leftFootShadowY = { 407, 417, 426, 434, 437, 436, 432, 436, 436, 430, 421 };
        drawClippedShape(g, leftFootShadowX, leftFootShadowY,
                leftFootX, leftFootY, sockShadow);
        drawClippedShape(g, mirror(leftFootShadowX, 300), leftFootShadowY,
                rightFootX, leftFootY, sockShadow);
        g.setColor(outline);
        outlinePolygon(g, leftFootX, leftFootY);
        outlinePolygon(g, rightFootX, leftFootY);
    }

    private void drawFilledShape(Graphics2D g, int[] xs, int[] ys, Color fill, Color edge) {
        xs = scaleCoordinates(xs);
        ys = scaleCoordinates(ys);
        int minY = ys[0];
        int maxY = ys[0];
        for (int y : ys) {
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y);
        }
        g.setColor(fill);
        int[] intersections = new int[xs.length];
        for (int y = minY; y <= maxY; y++) {
            int count = 0;
            for (int i = 0; i < xs.length; i++) {
                int next = (i + 1) % xs.length;
                if ((ys[i] <= y && y < ys[next]) || (ys[next] <= y && y < ys[i])) {
                    intersections[count++] = (int) Math.round(xs[i]
                            + (double) (y - ys[i]) * (xs[next] - xs[i]) / (ys[next] - ys[i]));
                }
            }
            for (int i = 1; i < count; i++) {
                int value = intersections[i];
                int j = i - 1;
                while (j >= 0 && intersections[j] > value) {
                    intersections[j + 1] = intersections[j];
                    j--;
                }
                intersections[j + 1] = value;
            }
            for (int i = 0; i + 1 < count; i += 2) {
                gs.bresenhamLine(g, intersections[i], y, intersections[i + 1] + 1, y);
            }
        }
        if (edge != null) {
            g.setColor(edge);
            drawScaledPolygon(g, xs, ys);
        }
    }

    private void drawClippedShape(Graphics2D g, int[] fillX, int[] fillY,
            int[] clipX, int[] clipY, Color color) {
        fillX = scaleCoordinates(fillX);
        fillY = scaleCoordinates(fillY);
        clipX = scaleCoordinates(clipX);
        clipY = scaleCoordinates(clipY);

        int minY = fillY[0];
        int maxY = fillY[0];
        for (int y : fillY) {
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y);
        }

        int[] fillIntersections = new int[fillX.length];
        int[] clipIntersections = new int[clipX.length];
        g.setColor(color);
        for (int y = minY; y <= maxY; y++) {
            int fillCount = 0;
            for (int i = 0; i < fillX.length; i++) {
                int next = (i + 1) % fillX.length;
                if ((fillY[i] <= y && y < fillY[next]) || (fillY[next] <= y && y < fillY[i])) {
                    fillIntersections[fillCount++] = (int) Math.round(fillX[i]
                            + (double) (y - fillY[i]) * (fillX[next] - fillX[i])
                                    / (fillY[next] - fillY[i]));
                }
            }
            for (int i = 1; i < fillCount; i++) {
                int value = fillIntersections[i];
                int j = i - 1;
                while (j >= 0 && fillIntersections[j] > value) {
                    fillIntersections[j + 1] = fillIntersections[j];
                    j--;
                }
                fillIntersections[j + 1] = value;
            }

            int clipCount = 0;
            for (int i = 0; i < clipX.length; i++) {
                int next = (i + 1) % clipX.length;
                if ((clipY[i] <= y && y < clipY[next]) || (clipY[next] <= y && y < clipY[i])) {
                    clipIntersections[clipCount++] = (int) Math.round(clipX[i]
                            + (double) (y - clipY[i]) * (clipX[next] - clipX[i])
                                    / (clipY[next] - clipY[i]));
                }
            }
            for (int i = 1; i < clipCount; i++) {
                int value = clipIntersections[i];
                int j = i - 1;
                while (j >= 0 && clipIntersections[j] > value) {
                    clipIntersections[j + 1] = clipIntersections[j];
                    j--;
                }
                clipIntersections[j + 1] = value;
            }

            for (int i = 0; i + 1 < fillCount; i += 2) {
                for (int j = 0; j + 1 < clipCount; j += 2) {
                    int left = Math.max(fillIntersections[i], clipIntersections[j]);
                    int right = Math.min(fillIntersections[i + 1], clipIntersections[j + 1]);
                    if (left <= right) {
                        gs.bresenhamLine(g, left, y, right + 1, y);
                    }
                }
            }
        }
    }

    private void solidRectangle(Graphics2D g, int left, int top, int rightEdge, int bottom, Color color) {
        left = scaleCoordinate(left);
        top = scaleCoordinate(top);
        rightEdge = scaleCoordinate(rightEdge);
        bottom = scaleCoordinate(bottom);
        g.setColor(color);
        for (int y = top; y <= bottom; y++) {
            gs.bresenhamLine(g, left, y, rightEdge + 1, y);
        }
    }

    private int scaleCoordinate(int value) {
        return (int) Math.round(value * ORIGINAL_SCALE);
    }

    private int[] scaleCoordinates(int[] values) {
        int[] result = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            result[i] = scaleCoordinate(values[i]);
        }
        return result;
    }

    private void drawLine(Graphics2D g, int x1, int y1, int x2, int y2) {
        int sx1 = scaleCoordinate(x1);
        int sy1 = scaleCoordinate(y1);
        int sx2 = scaleCoordinate(x2);
        int sy2 = scaleCoordinate(y2);
        gs.bresenhamLine(g, sx1, sy1, sx2, sy2);
        gs.bresenhamLine(g, sx1, sy1 + 1, sx2, sy2 + 1);
    }

    private void outlinePolygon(Graphics2D g, int[] xs, int[] ys) {
        int[] scaledX = scaleCoordinates(xs);
        int[] scaledY = scaleCoordinates(ys);
        drawScaledPolygon(g, scaledX, scaledY);
    }

    private void drawScaledPolygon(Graphics2D g, int[] xs, int[] ys) {
        gs.polygon(g, xs, ys, xs.length);
        gs.polygon(g, offset(xs, 1), ys, xs.length);
        gs.polygon(g, offset(xs, -1), ys, xs.length);
        gs.polygon(g, xs, offset(ys, 1), xs.length);
        gs.polygon(g, xs, offset(ys, -1), xs.length);
    }

    private void drawCurve(Graphics2D g, int x1, int y1, int x2, int y2,
            int x3, int y3, int x4, int y4) {
        int sx1 = scaleCoordinate(x1);
        int sy1 = scaleCoordinate(y1);
        int sx2 = scaleCoordinate(x2);
        int sy2 = scaleCoordinate(y2);
        int sx3 = scaleCoordinate(x3);
        int sy3 = scaleCoordinate(y3);
        int sx4 = scaleCoordinate(x4);
        int sy4 = scaleCoordinate(y4);
        gs.bezierCurve(g, sx1, sy1, sx2, sy2, sx3, sy3, sx4, sy4);
        gs.bezierCurve(g, sx1, sy1 + 1, sx2, sy2 + 1, sx3, sy3 + 1, sx4, sy4 + 1);
    }

    private int[] ellipseX(int center, int radius, int points) {
        int[] result = new int[points];
        for (int i = 0; i < points; i++) {
            result[i] = (int) Math.round(center + Math.cos(2.0 * Math.PI * i / points) * radius);
        }
        return result;
    }

    private int[] ellipseY(int center, int radius, int points) {
        int[] result = new int[points];
        for (int i = 0; i < points; i++) {
            result[i] = (int) Math.round(center + Math.sin(2.0 * Math.PI * i / points) * radius);
        }
        return result;
    }

    private int[] offset(int[] values, int amount) {
        int[] result = values.clone();
        for (int i = 0; i < result.length; i++) {
            result[i] += amount;
        }
        return result;
    }

    private int[] mirror(int[] values, int center) {
        int[] result = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            result[i] = center * 2 - values[i];
        }
        return result;
    }

    @Override
    public void run() {
        long lastTime = System.currentTimeMillis();
        long elapsedAccumulator = 0;
        boolean loop = false;
        while (!Thread.currentThread().isInterrupted()) {
            long currentTime = System.currentTimeMillis();
            long elapsedTime = currentTime - lastTime;
            lastTime = currentTime;
            elapsedAccumulator += elapsedTime;
            boolean changed = false;
            int currentFrameDuration = loop ? LOOP_FRAME_DURATION : FRAME_DURATION;
            while (elapsedAccumulator >= currentFrameDuration) {
                System.out.println("Frame index: " + frameIndex);
                System.out.println("Loop: " + loop);
                System.out.println("Check Loop: " + (frameIndex >= 5 && !loop));
                if (loop) {
                    if (frameIndex == 5) {
                        frameIndex = 4;
                    } else {
                        frameIndex = 5;
                    }
                }
                if (!loop)
                    frameIndex = (frameIndex + 1);
                if (frameIndex >= 5 && !loop) {
                    loop = true;
                }
                elapsedAccumulator -= currentFrameDuration;
                currentFrameDuration = loop ? LOOP_FRAME_DURATION : FRAME_DURATION;
                changed = true;
            }
            if (changed) {
                repaint();
            }
            try {
                Thread.sleep(5);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
