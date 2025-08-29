package brik;

import java.awt.*;

public class MapG {
    public int[][] map;
    public int brikw;
    public int brickh;

    public MapG(int row, int col) {
        map = new int[row][col];
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                map[i][j] = 1;
            }
        }
        brikw = 540 / col;
        brickh = 150 / row;
    }

    public void draw(Graphics2D g) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                if (map[i][j] > 0) {
                    g.setColor(Color.BLUE);
                    g.fillRect(j * brikw + 80, i * brickh + 50, brikw, brickh);

                    g.setStroke(new BasicStroke(3));
                    g.setColor(Color.black);
                    g.drawRect(j * brikw + 80, i * brickh + 50, brikw, brickh);
                }
            }
        }
    }

    public void setbrickval(int val, int row, int col) {
        map[row][col] = val;
    }
}
