import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
public class RacingTrack extends JPanel implements ActionListener {
    private Timer timer;
    private int car1X = 50, car1Y = 310;
    private int car2X = 40, car2Y = 320;
    private int car3X = 30, car3Y = 330;
    private int[][] trackPoints = {
        {50, 300}, {150, 300}, {250, 250}, {400, 250},
        {500, 300}, {600, 300}, {700, 250}
    };
    public RacingTrack() {
        timer = new Timer(100, this);
        timer.start();
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(new Color(34, 139, 34)); 
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(new Color(50, 50, 50)); 
        g2.setStroke(new BasicStroke(40));
        for (int i = 0; i < trackPoints.length - 1; i++) {
            g2.drawLine(trackPoints[i][0], trackPoints[i][1],
                        trackPoints[i + 1][0], trackPoints[i + 1][1]);
        }
        g2.setColor(Color.WHITE);
        float[] dash = {10f, 10f};
        g2.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, dash, 0));
        for (int i = 0; i < trackPoints.length - 1; i++) {
            g2.drawLine(trackPoints[i][0], trackPoints[i][1],
                        trackPoints[i + 1][0], trackPoints[i + 1][1]);
        }
        g2.setStroke(new BasicStroke(1));
        g2.setColor(Color.YELLOW);
        for (int[] point : trackPoints) {
            g2.fillOval(point[0] - 5, point[1] - 5, 10, 10);
        }
        g2.setColor(Color.RED);
        g2.fillRect(car1X, car1Y, 20, 10);
        g2.setColor(Color.BLUE);
        g2.fillRect(car2X, car2Y, 20, 10);
        g2.setColor(Color.ORANGE);
        g2.fillRect(car3X, car3Y, 20, 10);
        drawTrees(g2);
    }
    private void drawTrees(Graphics2D g2) {
        for (int[] point : trackPoints) {
            drawTree(g2, point[0] - 40, point[1] - 50);
            drawTree(g2, point[0] + 40, point[1] - 50);
        }
    }
    private void drawTree(Graphics2D g2, int x, int y) {
        g2.setColor(Color.GREEN);
        g2.fillOval(x, y, 20, 20);
        g2.setColor(new Color(101, 67, 33));
        g2.fillRect(x + 8, y + 15, 4, 10);
    }
    public void actionPerformed(ActionEvent e) {
        if (car1X < 700) {
            car1X += 5;
            car1Y = getInterpolatedY(car1X);
            car2X += 5;
            car2Y = getInterpolatedY(car2X);
            car3X += 5;
            car3Y = getInterpolatedY(car3X);
            repaint();
        }
    }
    private int getInterpolatedY(int x) {
        for (int i = 0; i < trackPoints.length - 1; i++) {
            int x1 = trackPoints[i][0], y1 = trackPoints[i][1];
            int x2 = trackPoints[i + 1][0], y2 = trackPoints[i + 1][1];
            if (x >= x1 && x <= x2) {
                double ratio = (double) (x - x1) / (x2 - x1);
                return (int) (y1 + ratio * (y2 - y1));
            }
        }
        return 300;
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("2D Racing TrackStylish Road with 3 Cars & Trees");
        RacingTrack panel = new RacingTrack();
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.setVisible(true);
    }
}
