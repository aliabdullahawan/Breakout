package Main;


import Audio.Audio;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class gamePanel  extends JPanel implements Runnable{

    public int width = 1080;
    public int height = 720;

    Thread gameThread;
    PlayManager playM;
    movementHandler moveH = new movementHandler();
    Audio audio =  new Audio();

    final int fps = 55;

    int play_x = width / 2;
    int play_y = height - 150;
    int ball_x = play_x;
    int ball_y = height - 600;

    int speed = 5;
    int collision = 0;
    int ballSpeedX = 3;
    int ballSpeedY = 3;

    boolean gameOver = false;
    int go = 0;




    public gamePanel() {
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.black);
        this.setLayout(null);
        playM = new PlayManager(width);
        this.addKeyListener(moveH);
        this.setFocusable(true);
    }

    public void launchGame(){
        gameThread = new Thread(this);
        gameThread.start();
        audio.playAudio(1, true);
        audio.musicLoop();
    }

    public void update() {
        Audio audio3 = new Audio();
        ball_x += ballSpeedX;
        ball_y += ballSpeedY;

        Rectangle paddle = new Rectangle(play_x, play_y, 50, 3);
        Rectangle ball = new Rectangle(ball_x, ball_y, 5, 5);

        if (ball.intersects(paddle)) {
            audio3.playAudio(5, true);
            audio3.playAudio(5, false);
            ballSpeedY = -ballSpeedY;
            ball_y = play_y - 5;
            collision++;
            if (collision % 8 == 0) {
                if (ballSpeedX > 0) ballSpeedX++;
                else ballSpeedX--;

                if (ballSpeedY > 0) ballSpeedY++;
                else ballSpeedY--;
            }
            if(collision % 9 == 0){
                speed++;
            }
        }
        if (ball_x <= (width / 2) - (playM.WIDTH / 2)) {
            audio3.playAudio(4, true);
            audio3.playAudio(4, false);
            ball_x = (width / 2) - (playM.WIDTH / 2); // keep inside
            ballSpeedX = -ballSpeedX;
        }

        if (ball_x  >= (width / 2) + (playM.WIDTH / 2)) {
            audio3.playAudio(4, true);
            audio3.playAudio(4, false);
            ball_x = (width / 2) + (playM.WIDTH / 2);
            ballSpeedX = -ballSpeedX;
        }

        if (ball_y <= playM.top_y) {
            audio3.playAudio(4, true);
            audio3.playAudio(4, false);
            ball_y = playM.top_y;
            ballSpeedY = -ballSpeedY;
        }

        if (ball_y >= playM.bottom_y) {
            audio.MusicStop();
            ball_y = playM.bottom_y;
            ballSpeedX = ballSpeedY = 0;
            gameOver = true;
        }

        playM.update();
        if(go == 0){
            if (moveH.left_pressed && play_x >= (width / 2) - (playM.WIDTH / 2)) {
                play_x -= speed;
            }
            else if (moveH.right_pressed && play_x <= ((width / 2) + (playM.WIDTH / 2)) - 50) {
                play_x += speed;
            }
        }
        if (moveH.reset && gameOver) {
            play_x = width / 2;
            play_y = height - 150;
            ball_x = play_x;
            ball_y = height - 600;

            speed = 5;
            collision = 0;
            ballSpeedX = 3;
            ballSpeedY = 3;
            gameOver = false;
            go = 0;
            audio.MusicStop();
            audio.playAudio(1, true);
            audio.musicLoop();
        }
    }

    public void paintComponent(Graphics g){
        Audio audio2 = new Audio();
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        playM.draw(g2d, ballSpeedX, collision, speed, gameOver);
        g2d.setColor(Color.white);
        g2d.fillRect(play_x, play_y, 50, 3);
        g2d.setColor(Color.white);
        g2d.drawRect(ball_x, ball_y, 5, 5);
        if (gameOver) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", width / 2 - 100, height / 2);
            if(go == 0){
                audio2.playAudio(2, true);
                go = 1;
            }
        }

    }

    @Override
    public void run() {
        double drawInterval = 1000000000 / fps;
        double nextDrawTime = System.nanoTime();

        while (gameThread != null){
            update();
            repaint();
            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime /= 1000000;
                if (remainingTime < 0) {
                    remainingTime = 0;
                }
                Thread.sleep((long) remainingTime);
                nextDrawTime +=  drawInterval;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
