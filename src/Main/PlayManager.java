package Main;


import java.awt.*;

public class PlayManager {
    public int WIDTH = 360;
    public int HEIGHT = 600;
    public static int left_x;
    public static int righ_x;
    public static int top_y;
    public static int bottom_y;


    public PlayManager(int panelWidth) {
        left_x = (panelWidth / 2) - (WIDTH / 2);
        righ_x = left_x + WIDTH;
        top_y = 50;
        bottom_y = top_y + HEIGHT;
    }

    public void update() {

    }

    public void draw (Graphics2D g2d, int ballSpeed, int collision, int boardSpeed, boolean gameOver)
    {
        g2d.setColor(Color.white);
        g2d.setStroke(new BasicStroke(4f));
        g2d.drawRect(left_x - 4, top_y - 4, WIDTH + 8, HEIGHT + 8);

        int  x = righ_x + 100;
        int  y = bottom_y - 200;
        g2d.drawRect(x, y, 200, 200);
        g2d.setFont(new Font("Arial", Font.PLAIN, 20));
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2d.drawString("Ball Speed" , x + 20, y + 60);
        g2d.drawString(String.valueOf(Math.abs(ballSpeed)) , x + 175, y + 60);
        g2d.drawString("Board Speed" , x + 20, y + 100);
        g2d.drawString(String.valueOf(boardSpeed) , x + 175, y + 100);
        g2d.drawString("Score" , x + 20, y + 150);
        g2d.drawString(String.valueOf(collision) , x + 175, y + 150);
        g2d.drawString("Press A and D for movement." , (x - 50), (y / 6));
        if (gameOver) {
            g2d.drawString("Press R to reset." , x + 20, y - 150);
        }
    }


}
