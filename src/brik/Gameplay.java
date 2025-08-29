package brik;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gameplay extends JPanel implements KeyListener, ActionListener {

    private boolean play = false;
    private int score = 0;
    private int totalBricks = 21;

    private Timer timer;
    private int delay = 8;

    private int playerX = 310;

    private int ballposX = 120;
    private int ballposY = 350;
    private int ballDirX = -1;
    private int ballDirY = -2;
    private MapG map;

    private Color paddleColor = Color.RED;

    public Gameplay() {
        map = new MapG(3, 7);
        totalBricks = map.map.length * map.map[0].length;
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(delay, this);
        timer.start();
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.black);
        g.fillRect(1, 1, 692, 592);

        map.draw((Graphics2D) g);
        g.setColor(Color.white);
        g.fillRect(0, 0, 3, 592);
        g.fillRect(0, 0, 692, 3);
        g.fillRect(692, 0, 3, 592);

        g.setColor(Color.white);
        g.setFont(new Font("Times New Roman", Font.BOLD, 20));
        g.drawString("Score : " + score, 550, 30);

        g.setColor(paddleColor);
        g.fillRect(playerX, 550, 100, 8);

        g.setColor(Color.ORANGE);
        g.fillOval(ballposX, ballposY, 20, 20);

        if (totalBricks <= 0) {
            play = false;
            ballDirX = 0;
            ballDirY = 0;
            g.setColor(Color.cyan);
            g.setFont(new Font("Times New Roman", Font.BOLD, 25));
            g.drawString("You Won! Score: " + score, 190, 300);
            g.setFont(new Font("Times New Roman", Font.BOLD, 20));
            g.drawString("Press Enter to Restart", 230, 350);
        }

        if (ballposY > 570) {
            play = false;
            ballDirX = 0;
            ballDirY = 0;
            g.setColor(Color.cyan);
            g.setFont(new Font("Times New Roman", Font.BOLD, 25));
            g.drawString("Heyy You lose, Score: " + score, 170, 300);
            g.setFont(new Font("Times New Roman", Font.BOLD, 20));
            g.drawString("Press Enter to Restart", 230, 350);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (play) {
            if (new Rectangle(ballposX, ballposY, 20, 20).intersects(new Rectangle(playerX, 550, 100, 8))) {
                ballDirY = -ballDirY;
                paddleColor = Color.GREEN;
            }

            A: for (int i = 0; i < map.map.length; i++) {
                for (int j = 0; j < map.map[0].length; j++) {
                    if (map.map[i][j] > 0) {
                        int brickX = j * map.brikw + 80;
                        int brickY = i * map.brickh + 50;
                        int brickwi = map.brikw;
                        int brickhi = map.brickh;

                        Rectangle brikRect = new Rectangle(brickX, brickY, brickwi, brickhi);
                        Rectangle ballRec = new Rectangle(ballposX, ballposY, 20, 20);

                        if (ballRec.intersects(brikRect)) {
                            map.setbrickval(0, i, j);
                            totalBricks--;
                            score += 5;

                            if (ballposX + 19 < brikRect.x || ballposX + 1 >= brikRect.x + brikRect.width) {
                                ballDirX = -ballDirX;
                            } else {
                                ballDirY = -ballDirY;
                            }
                            break A;
                        }
                    }
                }
            }

            ballposX += ballDirX;
            ballposY += ballDirY;

            if (ballposX < 0) {
                ballDirX = -ballDirX;
            }
            if (ballposY < 0) {
                ballDirY = -ballDirY;
            }
            if (ballposX > 670) {
                ballDirX = -ballDirX;
            }
        }
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            if (playerX >= 600) {
                playerX = 600;
            } else {
                moveRight();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            if (playerX <= 10) {
                playerX = 10;
            } else {
                moveLeft();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!play) {
                restart();
            }
        }
    }

    private void restart() {
        play = true;
        ballposX = 120;
        ballposY = 350;
        ballDirX = -1;
        ballDirY = -2;
        playerX = 310;
        score = 0;
        map = new MapG(3, 7);
        totalBricks = map.map.length * map.map[0].length;
        paddleColor = Color.RED;
        repaint();
    }

    public void moveRight() {
        play = true;
        playerX += 20;
    }

    public void moveLeft() {
        play = true;
        playerX -= 20;
    }
}
