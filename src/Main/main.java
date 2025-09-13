package Main;

import javax.swing.*;

public class main {
    public static void main(String[] args) {

        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        gamePanel gp = new gamePanel();
        window.add(gp);
        window.pack();
        gp.launchGame();


        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

}
