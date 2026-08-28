import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class Shinchan extends JPanel implements Runnable {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 800;
    private static final double ORIGINAL_SCALE = 4.0 / 3.0;
    private static final int FRAME_DURATION = 1000;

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
        drawRaisedArms(g, 0, 0, 0);
        drawEars(g, 160, 437, 253, 22, 22);
        drawLegs(g, 0, 0, -8);
        drawShirt(g, 0, 0);

        int[] headX = { 300, 276, 252, 228, 207, 189, 175, 165, 160, 160, 165, 175, 189, 207,
                228, 252, 276, 300, 324, 348, 372, 393, 411, 425, 435, 440, 440, 435, 425,
                411, 393, 372, 348, 324 };
        int[] headY = { 123 + 30, 124 + 30, 127 + 30, 133 + 30, 143 + 30, 157 + 30, 173 + 30, 194 + 30, 217 + 30,
                240 + 30, 263 + 30, 281 + 30, 293 + 30, 298 + 30,
                299 + 30, 299 + 30, 299 + 30, 299 + 30, 299 + 30, 299 + 30, 298 + 30, 293 + 30, 281 + 30, 263 + 30,
                240 + 30, 217 + 30, 194 + 30, 173 + 30, 157 + 30,
                143 + 30, 133 + 30, 127 + 30, 124 + 30, 123 + 30 };
        for (int i = 0; i < headX.length; i++) {
            headX[i] = 300 + (headX[i] - 300) * 106 / 100;
            headY[i] = 210 + (headY[i] - 210) * 108 / 100;
        }
        drawFilledShape(g, headX, headY, hair, outline);

        drawShorts(g, 0, 0, 0);
        drawFeet(g, 0, 0, -7);
    }

    private void left(Graphics2D g) {
        drawRaisedArms(g, 0, 54, 6);
        drawLegs(g, -8, 0, -13);
        drawShirt(g, 0, 0);
        // drawHead(g, 300, 258, 130, 89);
        drawEars(g, 157, 443, 247, 23, 34);
        int[] headX = { 300, 276, 252, 228, 207, 189, 175, 165, 160, 160, 165, 175, 189, 207,
                228, 252, 276, 300, 324, 348, 372, 393, 411, 425, 435, 440, 440, 435, 425,
                411, 393, 372, 348, 324 };
        int[] headY = { 123 + 45, 124 + 45, 127 + 45, 133 + 45, 143 + 45, 157 + 45, 173 + 45, 194 + 45, 217 + 45,
                240 + 45, 263 + 45, 281 + 45, 293 + 45, 298 + 45,
                299 + 45, 299 + 45, 299 + 45, 299 + 45, 299 + 45, 299 + 45, 298 + 45, 293 + 45, 281 + 45, 263 + 45,
                240 + 45, 217 + 45, 194 + 45, 173 + 45, 157 + 45,
                143 + 45, 133 + 45, 127 + 45, 124 + 45, 123 + 45 };
        for (int i = 0; i < headX.length; i++) {
            headX[i] = 300 + (headX[i] - 300) * 106 / 100;
            headY[i] = 210 + (headY[i] - 210) * 108 / 100;
        }
        drawFilledShape(g, headX, headY, hair, outline);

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
        drawFeet(g, -7, 0, -9);
    }

    private void right(Graphics2D g) {
        drawRaisedArms(g, 2, 24, -8);
        drawLegs(g, 2, 0, -14);
        drawShirt(g, 0, 0);
        drawEars(g, 157, 443, 247, 23, 34);
        int[] headX = { 300, 276, 252, 228, 207, 189, 175, 165, 160, 160, 165, 175, 189, 207,
                228, 252, 276, 300, 324, 348, 372, 393, 411, 425, 435, 440, 440, 435, 425,
                411, 393, 372, 348, 324 };
        int[] headY = { 123 + 45, 124 + 45, 127 + 45, 133 + 45, 143 + 45, 157 + 45, 173 + 45, 194 + 45, 217 + 45,
                240 + 45, 263 + 45, 281 + 45, 293 + 45, 298 + 45,
                299 + 45, 299 + 45, 299 + 45, 299 + 45, 299 + 45, 299 + 45, 298 + 45, 293 + 45, 281 + 45, 263 + 45,
                240 + 45, 217 + 45, 194 + 45, 173 + 45, 157 + 45,
                143 + 45, 133 + 45, 127 + 45, 124 + 45, 123 + 45 };
        for (int i = 0; i < headX.length; i++) {
            headX[i] = 300 + (headX[i] - 300) * 106 / 100;
            headY[i] = 210 + (headY[i] - 210) * 108 / 100;
        }
        drawFilledShape(g, headX, headY, hair, outline);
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
        drawEars(g, 162, 423, 306, 22, 31);
        drawLegs(g, -2, 12, -15);
        int[] shirtX = { 184, 216, 250, 300, 350, 384, 416, 402, 372, 336, 300, 264, 228, 198 };
        int[] shirtY = { 342, 336, 333, 334, 333, 336, 342, 367, 388, 399, 402, 399, 388, 367 };

        int[] headX = { 300, 276, 252, 228, 207, 189, 175, 165, 160, 160, 165, 175, 189, 207,
                228, 252, 276, 300, 324, 348, 372, 393, 411, 425, 435, 440, 440, 435, 425,
                411, 393, 372, 348, 324 };
        int[] headY = { 123 + 45, 124 + 45, 127 + 45, 133 + 45, 143 + 45, 157 + 45, 173 + 45, 194 + 45, 217 + 45,
                240 + 45, 263 + 45, 281 + 45, 293 + 45, 298 + 45,
                299 + 45, 299 + 45, 299 + 45, 299 + 45, 299 + 45, 299 + 45, 298 + 45, 293 + 45, 281 + 45, 263 + 45,
                240 + 45, 217 + 45, 194 + 45, 173 + 45, 157 + 45,
                143 + 45, 133 + 45, 127 + 45, 124 + 45, 123 + 45 };
        for (int i = 0; i < headX.length; i++) {
            headX[i] = 300 + (headX[i] - 300) * 106 / 100;
            headY[i] = 210 + (headY[i] - 210) * 108 / 100;
        }
        drawFilledShape(g, headX, headY, hair, outline);

        drawFilledShape(g, shirtX, shirtY, shirt, outline);
        int[] shirtShadowX = { 176, 205, 240, 275, 300, 325, 360, 395, 424,
                410, 378, 340, 300, 260, 222, 190 };
        int[] shirtShadowY = { 356, 369, 385, 396, 399, 396, 385, 369, 356,
                387, 399, 405, 408, 405, 399, 387 };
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
        drawLine(g, 300, 341, 300, 374);
        drawLine(g, 300, 456, 300, 489);
        drawFeet(g, -3, 2, -29);
    }

    private void air(Graphics2D g) {
        drawAirLegs(g);
        drawEars(g, 157, 443, 247, 23, 34);
        int[] headX = { 300, 276, 252, 228, 207, 189, 175, 165, 160, 160, 165, 175, 189, 207,
                228, 252, 276, 300, 324, 348, 372, 393, 411, 425, 435, 440, 440, 435, 425,
                411, 393, 372, 348, 324 };
        int[] headY = { 123, 124, 127, 133, 143, 157, 173, 194, 217, 240, 263, 281, 293, 298,
                299, 299, 299, 299, 299, 299, 298, 293, 281, 263, 240, 217, 194, 173, 157,
                143, 133, 127, 124, 123 };
        for (int i = 0; i < headX.length; i++) {
            headX[i] = 300 + (headX[i] - 300) * 106 / 100;
            headY[i] = 210 + (headY[i] - 210) * 108 / 100;
        }
        drawFilledShape(g, headX, headY, hair, outline);
        int[] leftSleeveX = { 200, 184, 167, 149, 131, 113, 96, 86, 82, 85, 94, 105, 128, 152, 176, 194, 202 };
        int[] leftSleeveY = { 289, 284, 277, 269, 261, 252, 245, 245, 252, 264, 278, 284, 302, 322, 333, 320, 289 };
        int[] rightSleeveX = mirror(leftSleeveX, 300);
        drawFilledShape(g, leftSleeveX, leftSleeveY, shirt, outline);
        drawFilledShape(g, rightSleeveX, leftSleeveY, shirt, outline);
        int[] leftSleeveShadowX = { 86, 94, 110, 130, 152, 176, 194, 186, 166, 145, 122, 103 };
        int[] leftSleeveShadowY = { 258, 274, 289, 304, 321, 331, 318, 309, 296, 282, 268, 254 };
        drawClippedShape(g, leftSleeveShadowX, leftSleeveShadowY,
                leftSleeveX, leftSleeveY, shirtShadow);
        drawClippedShape(g, mirror(leftSleeveShadowX, 300), leftSleeveShadowY,
                rightSleeveX, leftSleeveY, shirtShadow);
        g.setColor(outline);
        outlinePolygon(g, leftSleeveX, leftSleeveY);
        outlinePolygon(g, rightSleeveX, leftSleeveY);
        int[] leftHandX = { 95, 91, 89, 89, 90, 92, 90, 88, 84, 79, 75, 73, 73, 75, 79, 84, 89, 94, 97, 98 };
        int[] leftHandY = { 246, 245, 242, 237, 232, 227, 222, 216, 211, 208, 208, 211, 217, 224, 232, 242, 250, 257,
                259, 254 };
        int[] rightHandX = mirror(leftHandX, 300);
        drawFilledShape(g, leftHandX, leftHandY, skin, outline);
        drawFilledShape(g, rightHandX, leftHandY, skin, outline);
        int[] leftHandShadowX = { 75, 79, 85, 91, 96, 97, 93, 87, 81, 77 };
        int[] leftHandShadowY = { 232, 241, 249, 255, 256, 251, 257, 258, 252, 243 };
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
        int[] shadowX = { 95, 120, 155, 190, 222, 248, 270, 300, 330, 352, 378, 410, 445, 480,
                505, 490, 450, 408, 370, 340, 318, 300, 282, 260, 230, 192, 150, 110 };
        int[] shadowY = { 386, 413, 442, 460, 463, 451, 432, 448, 432, 451, 463, 460, 442, 413,
                386, 438, 460, 472, 478, 470, 458, 466, 458, 470, 478, 472, 460, 438 };
        drawClippedShape(g, shadowX, shadowY, shortsX, shortsY, shortsShadow);
        g.setColor(outline);
        outlinePolygon(g, shortsX, shortsY);
        drawLine(g, 300, 292, 300, 321);
    }

    private void drawRaisedArms(Graphics2D g, int dx, int dy, int spread) {
        int[] leftHandX = offset(new int[] { 104, 96, 92, 93, 99, 107, 115, 119, 117, 111 }, dx - spread);
        int[] leftHandY = offset(new int[] { 277, 273, 265, 255, 247, 246, 252, 262, 272, 279 }, dy);
        int[] rightHandX = mirror(leftHandX, 300 + dx);
        int[] rightHandY = leftHandY.clone();
        drawFilledShape(g, leftHandX, leftHandY, skin, outline);
        drawFilledShape(g, rightHandX, rightHandY, skin, outline);
        int[] leftHandShadowX = offset(new int[] { 95, 101, 109, 116, 118, 115, 109, 101 }, dx - spread);
        int[] leftHandShadowY = offset(new int[] { 266, 270, 273, 271, 267, 274, 278, 276 }, dy);
        drawClippedShape(g, leftHandShadowX, leftHandShadowY,
                leftHandX, leftHandY, skinShadow);
        drawClippedShape(g, mirror(leftHandShadowX, 300 + dx), leftHandShadowY,
                rightHandX, rightHandY, skinShadow);
        g.setColor(outline);
        outlinePolygon(g, leftHandX, leftHandY);
        outlinePolygon(g, rightHandX, rightHandY);
        int[] leftX = offset(new int[] { 110, 137, 173, 210, 247, 276, 264, 238, 207, 173, 141 }, dx - spread);
        int[] leftY = offset(new int[] { 265, 275, 292, 312, 329, 344, 371, 366, 351, 329, 300 }, dy);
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
        int[] xs = offset(new int[] { 180, 202, 229, 258, 283, 300, 317, 342, 371, 398, 420,
                413, 400, 379, 354, 327, 300, 273, 246, 221, 200, 187 }, dx);
        int[] ys = offset(new int[] { 318, 315, 313, 315, 319, 324, 319, 315, 313, 315, 318,
                319, 351, 374, 388, 395, 398, 395, 388, 374, 351, 319 }, dy);
        drawFilledShape(g, xs, ys, shirt, outline);
        int[] shadeX = offset(new int[] { 170, 193, 225, 260, 290, 300, 310, 340, 375, 407, 430,
                420, 392, 360, 325, 300, 275, 240, 208, 180 }, dx);
        int[] shadeY = offset(new int[] { 323, 342, 362, 379, 389, 392, 389, 379, 362, 342, 323,
                365, 389, 401, 405, 407, 405, 401, 389, 365 }, dy);
        drawClippedShape(g, shadeX, shadeY, xs, ys, shirtShadow);
        g.setColor(outline);
        outlinePolygon(g, xs, ys);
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
        drawLine(g, 300 + dx, 366 + dy, 300 + dx, 394 + dy);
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
        int[] xs = offset(new int[] { 165, 180, 195, 205, 218, 230, 241, 250, 257, 262, 268, 276, 288,
                300, 312, 324, 332, 338, 343, 350, 359, 370, 382, 395, 405, 415,
                420, 435, 430, 411, 396, 375, 353, 332, 314, 300, 286, 268, 247, 225, 204, 189, 170 }, dx);
        int[] ys = offset(new int[] { 452, 459, 466, 472, 476, 477, 474, 468, 460, 455, 461, 467, 472,
                475, 472, 467, 461, 455, 460, 468, 474, 477, 476, 472, 466, 459,
                466, 452, 480, 481, 485, 487, 486, 482, 487, 482, 486, 487, 485, 481, 475, 480, 470 }, dy);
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
        int[] leftFootX = { 94, 89, 82, 73, 63, 53, 45, 41, 41, 45, 53, 64, 76, 87, 94, 90, 85, 81 };
        int[] leftFootY = { 409, 404, 397, 389, 381, 375, 372, 375, 383, 395, 408, 421, 433, 439, 440, 432, 421, 414 };
        int[] rightFootX = mirror(leftFootX, 300);
        drawFilledShape(g, leftFootX, leftFootY, sock, outline);
        drawFilledShape(g, rightFootX, leftFootY, sock, outline);
        int[] leftFootShadowX = { 44, 52, 63, 75, 86, 93, 89, 80, 69, 57, 49 };
        int[] leftFootShadowY = { 394, 407, 420, 431, 438, 437, 432, 438, 438, 430, 416 };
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
            while (elapsedAccumulator >= FRAME_DURATION) {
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
                elapsedAccumulator -= FRAME_DURATION;
                changed = true;
            }
            if (changed) {
                repaint();
            }
            try {
                Thread.sleep(10);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
