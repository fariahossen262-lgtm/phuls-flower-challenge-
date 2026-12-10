import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class PhulsFlowerChallenge extends JFrame {
    Color[] petals = new Color[8];
    boolean[] leaves = new boolean[2];
    Color center = null;
    boolean stem = false;
    Color selectedColor = Color.YELLOW;
    String selectedPart = "Petal";
    FlowerPanel flowerPanel;
    public PhulsFlowerChallenge() {
        setTitle("Phul's Flower Challenge");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        JLabel heading = new JLabel("Phul's Flower Challenge", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        add(heading, BorderLayout.NORTH);
        JPanel flowers = new JPanel(new GridLayout(1, 2, 12, 0));
        flowers.add(makeFlowerBox("SAMPLE TO COPY", true));
        JPanel creation = makeFlowerBox("YOUR CREATION", false);
        flowers.add(creation);
        add(flowers, BorderLayout.CENTER);
        JPanel controls = new JPanel(new FlowLayout());
        addTool(controls, "Yellow Petal", "Petal", Color.YELLOW);
        addTool(controls, "Pink Petal", "Petal", Color.PINK);
        addTool(controls, "Purple Petal", "Petal", new Color(180, 130, 230));
        addTool(controls, "Brown Center", "Center", new Color(130, 75, 35));
        addTool(controls, "Green Leaf", "Leaf", new Color(45, 145, 65));
        addTool(controls, "Green Stem", "Stem", new Color(45, 145, 65));
        JButton submit = new JButton("Submit Flower");
        submit.addActionListener(e -> showScore());
        controls.add(submit);
        JButton reset = new JButton("Reset");
        reset.addActionListener(e -> {
            petals = new Color[8];
            leaves = new boolean[2];
            center = null;
            stem = false;
            flowerPanel.repaint();
        });
        controls.add(reset);
        add(controls, BorderLayout.SOUTH);
    }
    JPanel makeFlowerBox(String title, boolean sample) {
        JPanel box = new JPanel(new BorderLayout());
        box.setBorder(BorderFactory.createTitledBorder(title));
        FlowerPanel panel = new FlowerPanel(sample);
        box.add(panel, BorderLayout.CENTER);
        if (!sample) flowerPanel = panel;
        return box;
    }
    void addTool(JPanel panel, String text, String part, Color color) {
        JButton button = new JButton(text);
        button.addActionListener(e -> {
            selectedPart = part;
            selectedColor = color;
        });
        panel.add(button);
    }
    void showScore() {
        int score = 0;
        for (Color p : petals) if (Color.YELLOW.equals(p)) score += 6;
        for (boolean leaf : leaves) if (leaf) score += 10;
        if (new Color(130, 75, 35).equals(center)) score += 15;
        if (stem) score += 17;
        JOptionPane.showMessageDialog(this,
                "Your score: " + score + " / 100\nKeep practising your flower design!");
    }
    class FlowerPanel extends JPanel {
        boolean sample;
        int[][] petalXY = {{190,65},{236,94},{255,140},{236,186},
                {190,210},{144,186},{125,140},{144,94}};
        FlowerPanel(boolean sample) {
            this.sample = sample;
            setBackground(Color.WHITE);
            addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    if (FlowerPanel.this.sample) return;
                    int x = e.getX(), y = e.getY();
                    if (selectedPart.equals("Petal")) {
                        for (int i = 0; i < 8; i++)
                            if (distance(x, y, petalXY[i][0], petalXY[i][1]) < 32)
                                petals[i] = selectedColor;
                    } else if (selectedPart.equals("Center")) {
                        if (distance(x, y, 190, 140) < 30) center = selectedColor;
                    } else if (selectedPart.equals("Leaf")) {
                        if (distance(x, y, 140, 270) < 35) leaves[0] = true;
                        if (distance(x, y, 240, 270) < 35) leaves[1] = true;
                    } else if (selectedPart.equals("Stem")) {
                        if (x > 170 && x < 210 && y > 205 && y < 345) stem = true;
                    }
                    repaint();
                }
            });
        }
        int distance(int x1, int y1, int x2, int y2) {
            return (int)Math.hypot(x1 - x2, y1 - y2);
        }
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setStroke(new BasicStroke(3));
            g2.setColor(sample ? new Color(45,145,65) :
                    (stem ? new Color(45,145,65) : Color.LIGHT_GRAY));
            g2.drawLine(190, 205, 190, 345);
            drawLeaf(g2, 140, 270, sample || leaves[0]);
            drawLeaf(g2, 240, 270, sample || leaves[1]);
            for (int i = 0; i < 8; i++) {
                Color c = sample ? Color.YELLOW : petals[i];
                g2.setColor(c == null ? new Color(235,235,235) : c);
                g2.fillOval(petalXY[i][0]-19, petalXY[i][1]-30, 38, 60);
                g2.setColor(Color.GRAY);
                g2.drawOval(petalXY[i][0]-19, petalXY[i][1]-30, 38, 60);
            }
            g2.setColor(sample ? new Color(130,75,35) :
                    (center == null ? new Color(235,235,235) : center));
            g2.fillOval(160, 110, 60, 60);
            g2.setColor(Color.GRAY);
            g2.drawOval(160, 110, 60, 60);
            g2.setColor(Color.DARK_GRAY);
            g2.drawString(sample ? "Copy this flower" : "Choose tools below, then click parts", 35, 385);
        }
        void drawLeaf(Graphics2D g, int x, int y, boolean visible) {
            g.setColor(visible ? new Color(45,145,65) : new Color(235,235,235));
            g.fillOval(x-28, y-13, 56, 26);
            g.setColor(Color.GRAY);
            g.drawOval(x-28, y-13, 56, 26);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PhulsFlowerChallenge().setVisible(true));
    }
}
