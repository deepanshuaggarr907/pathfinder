import javax.swing.*;
import javax.swing.border.Border;

// Explicit awt imports — avoids java.awt.List clashing with java.util.List
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 *  Route Optimization Project
 * Original Author: Deepanshu Kumar Jindal
 * Uses Java Swing 
 * Algorithms: Dijkstra's (non-negative weights), Bellman-Ford (negative weights)
 */
public class RouteOptimization extends JFrame {

    // ─────────────────────── CONSTANTS ───────────────────────
    static final int NUM_CITIES = 16;

    // City circle centres 
    static final int[] CX = {30, 230, 430, 610, 110, 310, 510, 30, 230, 430, 610, 40, 190, 330, 470, 620};
    static final int[] CY = {50,  50,  50,  50, 180, 180, 180, 320, 320, 320, 320, 460, 460, 460, 460, 460};
    static final String[] CITY_NAMES = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P"};

    // ─────────────────────── ADJACENCY MATRICES ───────────────────────

    // Non-negative matrix used by Dijkstra's Algorithm
    static final int[][] ADJ_DIJKSTRA = {
        //A  B  C  D  E  F  G  H  I  J  K  L  M  N  O  P
        { 0, 5, 0, 0, 6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }, // A
        { 5, 0, 3, 0, 5, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }, // B
        { 0, 3, 0, 6, 0, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }, // C
        { 0, 0, 6, 0, 0, 0, 6, 0, 0, 0, 0, 0, 0, 0, 0, 0 }, // D
        { 6, 5, 0, 0, 0, 3, 0, 4, 3, 5, 0, 0, 0, 0, 0, 0 }, // E
        { 0, 3, 8, 0, 3, 0, 5, 0, 0, 3, 0, 0, 0, 0, 0, 0 }, // F
        { 0, 0, 0, 6, 0, 5, 0, 0, 0, 0, 4, 0, 0, 0, 0, 0 }, // G
        { 0, 0, 0, 0, 4, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0 }, // H
        { 0, 0, 0, 0, 3, 0, 0, 0, 0, 4, 0, 3, 5, 0, 0, 0 }, // I
        { 0, 0, 0, 0, 5, 3, 0, 0, 4, 0, 4, 0, 5, 4, 6, 0 }, // J
        { 0, 0, 0, 0, 0, 0, 4, 0, 0, 4, 0, 0, 0, 3, 4, 5 }, // K
        { 0, 0, 0, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 0 }, // L
        { 0, 0, 0, 0, 0, 0, 0, 0, 5, 5, 0, 2, 0, 2, 0, 0 }, // M
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 3, 0, 2, 0, 0, 0 }, // N
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 6, 4, 0, 0, 0, 0, 2 }, // O
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 0, 0, 0, 2, 0 }  // P
    };

    // General adjacency matrix (with a few extra long-range edges)
    static final int[][] ADJ_MATRIX = {
        //A  B  C  D  E  F  G  H  I  J  K  L  M  N   O  P
        { 0, 5, 0, 0, 6, 0, 0, 0, 0, 0, 0, 0, 0, 0,  0, 0 }, // A
        { 5, 0, 3, 0, 5, 3, 0, 0, 0, 0, 0, 0, 0, 0, 17, 0 }, // B
        { 0, 3, 0, 6, 0, 8, 0, 0, 0, 0, 0, 0, 0, 0,  0, 0 }, // C
        { 0, 0, 6, 0, 0, 0, 6, 0, 0, 0, 0, 0, 0, 0,  0, 0 }, // D
        { 6, 5, 0, 0, 0, 3, 0, 4, 3, 5, 0, 0, 0, 0,  0, 0 }, // E
        { 0, 3, 8, 0, 3, 0, 5, 0, 0, 3, 0, 0, 0, 0,  0, 0 }, // F
        { 0, 0, 0, 6, 0, 5, 0, 0, 0, 0, 4, 0, 0, 0,  0, 0 }, // G
        { 0, 0, 0, 0, 4, 0, 0, 0, 0, 0, 0, 3, 0, 0,  0, 0 }, // H
        { 0, 0, 0, 0, 3, 0, 0, 0, 0, 4, 0, 3, 5, 0, 15, 0 }, // I
        { 0, 0, 0, 0, 5, 3, 0, 0, 4, 0, 4, 0, 5, 4,  6, 0 }, // J
        { 0, 0, 0, 0, 0, 0, 4, 0, 0, 4, 0, 0, 0, 3,  4, 5 }, // K
        { 0, 0, 0, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0,  0, 0 }, // L
        { 0, 0, 0, 0, 0, 0, 0, 0, 5, 5, 0, 2, 0, 2,  0, 0 }, // M
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 3, 0, 2, 0,  0, 0 }, // N
        { 0,17, 0, 0, 0, 0, 0, 0, 0, 6, 4, 0, 0, 0,  0, 2 }, // O
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 0, 0, 0,  2, 0 }  // P
    };

    // Negative-weight matrix for Bellman-Ford Algorithm
    static final int[][] ADJ_BELLMAN = {
        //A  B   C   D  E  F   G  H  I  J  K  L  M   N  O   P
        { 0, 5,  0,  0, 6, 0,  0, 0, 0, 0, 0, 0, 0,  0, 0,  0 }, // A
        { 5, 0, -3,  0, 5, 3,  0, 0, 0, 0, 0, 0, 0,  0, 0,  0 }, // B
        { 0, 3,  0, -6, 0, 8,  0, 0, 0, 0, 0, 0, 0,  0, 0,  0 }, // C
        { 0, 0,  6,  0, 0, 0,  6, 0, 0, 0, 0, 0, 0,  0, 0,  0 }, // D
        { 6, 5,  0,  0, 0, 0,  0, 4, 3, 5, 0, 0, 0,  0, 0,  0 }, // E
        { 0, 3,  8,  0, 3, 0, -5, 0, 0, 3, 0, 0, 0,  0, 0,  0 }, // F
        { 0, 0,  0,  6, 0, 5,  0, 0, 0, 0, 4, 0, 0,  0, 0,  0 }, // G
        { 0, 0,  0,  0, 4, 0,  0, 0, 0, 0, 0,-3, 0,  0, 0,  0 }, // H
        { 0, 0,  0,  0, 3, 0,  0, 0, 0, 4, 0, 3, 5,  0, 0,  0 }, // I
        { 0, 0,  0,  0, 5, 3,  0, 0, 4, 0, 4, 0, 5, -4, 6,  0 }, // J
        { 0, 0,  0,  0, 0, 0,  4, 0, 0, 4, 0, 0, 0,  3, 4,  5 }, // K
        { 0, 0,  0,  0, 0, 0,  0, 3, 3, 0, 0, 0, 2,  0, 0,  0 }, // L
        { 0, 0,  0,  0, 0, 0,  0, 0, 5, 5, 0, 2, 0,  2, 0,  0 }, // M
        { 0, 0,  0,  0, 0, 0,  0, 0, 0, 4, 3, 0, 2,  0, 0,  0 }, // N
        { 0, 0,  0,  0, 0, 0,  0, 0, 0, 6, 4, 0, 0,  0, 0,  2 }, // O
        { 0, 0,  0,  0, 0, 0,  0, 0, 0, 0, 5, 0, 0,  0,-2,  0 }  // P
    };

    // ─────────────────────── SWING FIELDS ───────────────────────
    CardLayout cardLayout;
    JPanel     mainContainer;
    CityMapPanel cityMapPanel;
    JTextArea  consoleArea;
    JTextField inputField;

    // Interaction state machine
    int  state  = 0; // 0=menu  1=source  2=dest  3=continue?
    int  choice, source, destination;
    List<int[]>  pathEdges = new ArrayList<>();
    List<Integer> pathNodes = new ArrayList<>();

    // ─────────────────────── CONSTRUCTOR ───────────────────────
    public RouteOptimization() {
        setTitle("PathFinder - Route Optimization - Java");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        cardLayout     = new CardLayout();
        mainContainer  = new JPanel(cardLayout);

        mainContainer.add(createWelcomePanel(), "welcome");
        mainContainer.add(createAppPanel(),     "app");

        add(mainContainer);
        pack();
        setLocationRelativeTo(null);

        cardLayout.show(mainContainer, "welcome");
        // give keyboard focus to the welcome panel
        SwingUtilities.invokeLater(() -> mainContainer.getComponent(0).requestFocusInWindow());
    }

    // ─────────────────────── WELCOME PANEL ───────────────────────
    JPanel createWelcomePanel() {
        JPanel panel = new JPanel() {
            @Override public Dimension getPreferredSize() { return new Dimension(700, 650); }
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawWelcome((Graphics2D) g);
            }
        };
        panel.setBackground(new Color(0, 255, 255)); // CYAN
        panel.setFocusable(true);

        // "Press any key" or mouse click → show app
        panel.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { showApp(); }
        });
        panel.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) { showApp(); }
        });
        return panel;
    }

    void drawWelcome(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // "****** WELCOME ******"   (WHITE, settextstyle 3 size 5)
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 34));
        g.drawString("******** WELCOME ********", 70, 70);

        // "Route Optimization"   (RED, settextstyle 4 size 4)
        g.setColor(Color.RED);
        g.setFont(new Font("Serif", Font.ITALIC | Font.BOLD, 30));
        g.drawString("Route Optimization", 80, 130);

        // "Using Java and Graphics"
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("Using Java and Graphics", 120, 180);

        // Magenta divider line
        g.setColor(Color.MAGENTA);
        g.setStroke(new BasicStroke(2));
        g.drawLine(50, 215, 650, 215);

        // "CREATED BY:"
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        g.drawString("CREATED BY:", 20, 255);

        // Creator name  (YELLOW, large)
        g.setColor(Color.YELLOW);
        g.setFont(new Font("SansSerif", Font.BOLD, 36));
        g.drawString("Deepanshu Kumar Jindal", 80, 320);

        // Footer
        g.setColor(Color.RED);
        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        g.drawString("Press any key to continue...", 130, 440);
    }

    void showApp() {
        cardLayout.show(mainContainer, "app");
        showMenu();
        inputField.requestFocusInWindow();
    }

    // ─────────────────────── APP PANEL (MAP + CONSOLE) ───────────────────────
    JPanel createAppPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        cityMapPanel = new CityMapPanel();
        cityMapPanel.setPreferredSize(new Dimension(700, 520));
        panel.add(cityMapPanel, BorderLayout.CENTER);

        panel.add(buildConsole(), BorderLayout.SOUTH);
        return panel;
    }

    JPanel buildConsole() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.BLACK);
        panel.setPreferredSize(new Dimension(700, 130));

        // Output area
        consoleArea = new JTextArea(6, 60);
        consoleArea.setBackground(Color.BLACK);
        consoleArea.setForeground(new Color(0, 220, 0));
        consoleArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        consoleArea.setEditable(false);
        consoleArea.setLineWrap(true);
        consoleArea.setWrapStyleWord(false);

        JScrollPane scroll = new JScrollPane(consoleArea);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.BLACK);
        panel.add(scroll, BorderLayout.CENTER);

        // Input row
        JPanel inputRow = new JPanel(new BorderLayout());
        inputRow.setBackground(Color.BLACK);

        JLabel prompt = new JLabel("  > ");
        prompt.setForeground(new Color(0, 220, 0));
        prompt.setFont(new Font("Monospaced", Font.PLAIN, 13));
        prompt.setBackground(Color.BLACK);
        prompt.setOpaque(true);

        inputField = new JTextField();
        inputField.setBackground(new Color(15, 15, 15));
        inputField.setForeground(new Color(0, 220, 0));
        inputField.setFont(new Font("Monospaced", Font.PLAIN, 13));
        inputField.setCaretColor(new Color(0, 220, 0));
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 100, 0)),
                BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        inputField.addActionListener(e -> handleInput());

        JButton btn = new JButton("ENTER");
        btn.setBackground(new Color(0, 80, 0));
        btn.setForeground(new Color(0, 220, 0));
        btn.setFont(new Font("Monospaced", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 150, 0)),
                BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        btn.addActionListener(e -> handleInput());

        inputRow.add(prompt,     BorderLayout.WEST);
        inputRow.add(inputField, BorderLayout.CENTER);
        inputRow.add(btn,        BorderLayout.EAST);
        panel.add(inputRow, BorderLayout.SOUTH);

        return panel;
    }

    // ─────────────────────── CONSOLE OUTPUT HELPERS ───────────────────────
    void print(String s) {
        consoleArea.append(s);
        consoleArea.setCaretPosition(consoleArea.getDocument().getLength());
    }
    void println(String s) { print(s + "\n"); }

    // ─────────────────────── INTERACTION STATE MACHINE ───────────────────────
    void showMenu() {
        println("\nChoose an option:");
        println("1. Minimum Distance between two cities");
        println("2. Minimum Time Taken");
        print("Enter your choice (1 or 2): ");
        state = 0;
    }

    void handleInput() {
        String raw = inputField.getText().trim();
        inputField.setText("");

        switch (state) {

            case 0: // waiting for menu choice
                println(raw);
                try {
                    choice = Integer.parseInt(raw);
                    if (choice == 1 || choice == 2) {
                        print("\nEnter your source city (A-P): ");
                        state = 1;
                    } else {
                        println("Invalid choice! Please enter 1 or 2.");
                        showMenu();
                    }
                } catch (NumberFormatException ex) {
                    println("Invalid input! Please enter 1 or 2.");
                    showMenu();
                }
                break;

            case 1: // waiting for source city
                println(raw);
                if (!raw.isEmpty()) {
                    source = getCityIndex(raw.charAt(0));
                    if (source != -1) {
                        print("\nEnter your destination city (A-P): ");
                        state = 2;
                    } else {
                        println("Invalid source city! Enter a letter A through P.");
                        print("\nEnter your source city (A-P): ");
                    }
                }
                break;

            case 2: // waiting for destination city
                println(raw);
                if (!raw.isEmpty()) {
                    destination = getCityIndex(raw.charAt(0));
                    if (destination != -1) {
                        println("\nRunning Dijkstra's Algorithm...");
                        runDijkstra();
                        print("\nDo you want another ride? (Y/N): ");
                        state = 3;
                    } else {
                        println("Invalid destination city! Enter a letter A through P.");
                        print("\nEnter your destination city (A-P): ");
                    }
                }
                break;

            case 3: // continue?
                println(raw);
                if (raw.equalsIgnoreCase("Y")) {
                    // Clear path highlight and loop
                    pathEdges.clear();
                    pathNodes.clear();
                    cityMapPanel.clearPath();
                    cityMapPanel.repaint();
                    showMenu();
                } else {
                    println("\nThank you for using Route Optimization! Goodbye.");
                    inputField.setEnabled(false);
                }
                break;
        }
    }

    // ─────────────────────── DIJKSTRA'S ALGORITHM ───────────────────────
    
    void runDijkstra() {
        int[] dist   = new int[NUM_CITIES];
        int[] parent = new int[NUM_CITIES];
        Arrays.fill(dist,   Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        // Priority queue: {distance, city}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        dist[source] = 0;
        pq.offer(new int[]{0, source});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0], u = curr[1];
            if (d > dist[u]) continue;           // stale entry

            for (int v = 0; v < NUM_CITIES; v++) {
                if (ADJ_DIJKSTRA[u][v] != 0 && dist[u] != Integer.MAX_VALUE) {
                    int nd = dist[u] + ADJ_DIJKSTRA[u][v];
                    if (nd < dist[v]) {
                        dist[v]   = nd;
                        parent[v] = u;
                        pq.offer(new int[]{nd, v});
                    }
                }
            }
        }

        // ── Print results  ──
        char srcC = (char)('A' + source);
        char dstC = (char)('A' + destination);

        if (dist[destination] == Integer.MAX_VALUE) {
            println("No path exists from city " + srcC + " to city " + dstC);
            return;
        }

        println("Shortest distance from city " + srcC +
                " to city " + dstC +
                " is " + dist[destination]);

        // Reconstruct path 
        List<Integer> path = new ArrayList<>();
        for (int v = destination; v != -1; v = parent[v]) path.add(v);
        Collections.reverse(path);

        StringBuilder sb = new StringBuilder("Path: ");
        for (int i = 0; i < path.size(); i++) {
            sb.append((char)('A' + path.get(i)));
            if (i < path.size() - 1) sb.append(" -> ");
        }
        println(sb.toString());

        // ── Highlight path on the city map ──
        pathEdges.clear();
        pathNodes = new ArrayList<>(path);
        for (int i = 0; i < path.size() - 1; i++) {
            pathEdges.add(new int[]{path.get(i), path.get(i + 1)});
        }
        cityMapPanel.setPath(pathEdges, pathNodes);
        cityMapPanel.repaint();
    }

    // ─────────────────────── UTILITY ───────────────────────
    static int getCityIndex(char c) {
        c = Character.toUpperCase(c);
        return (c >= 'A' && c <= 'P') ? (c - 'A') : -1;
    }

    // ═══════════════════════════════════════════════════════
    //  CITY MAP PANEL  
    // ═══════════════════════════════════════════════════════
    class CityMapPanel extends JPanel {
        private List<int[]>   highlightEdges = new ArrayList<>();
        private List<Integer> highlightNodes = new ArrayList<>();

        CityMapPanel() { setBackground(Color.YELLOW); }

        void setPath(List<int[]> edges, List<Integer> nodes) {
            highlightEdges = new ArrayList<>(edges);
            highlightNodes = new ArrayList<>(nodes);
        }

        void clearPath() {
            highlightEdges.clear();
            highlightNodes.clear();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            g2.setColor(Color.RED);
            g2.setFont(new Font("SansSerif", Font.BOLD, 20));
            g2.drawString("CITY-MAP", 280, 20);

            // ── Draw all road connections  ──
            g2.setColor(new Color(60, 60, 60));
            g2.setStroke(new BasicStroke(2));
            drawAllEdges(g2);

            // ── Draw highlighted path edges (in blue, thicker) ──
            if (!highlightEdges.isEmpty()) {
                g2.setColor(new Color(0, 100, 220));
                g2.setStroke(new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                for (int[] e : highlightEdges) {
                    g2.drawLine(CX[e[0]], CY[e[0]], CX[e[1]], CY[e[1]]);
                }
            }

            // ── Draw city circles and labels ──
            for (int i = 0; i < NUM_CITIES; i++) {
                boolean inPath = highlightNodes.contains(i);
                int x = CX[i], y = CY[i];

                // Circle fill
                g2.setColor(inPath ? new Color(200, 230, 255) : Color.WHITE);
                g2.fillOval(x - 20, y - 20, 40, 40);

                // Circle border  
                g2.setStroke(new BasicStroke(inPath ? 3 : 2));
                g2.setColor(inPath ? new Color(0, 90, 200) : Color.RED);
                g2.drawOval(x - 20, y - 20, 40, 40);

                // City letter label
                g2.setColor(inPath ? new Color(0, 70, 170) : new Color(40, 40, 40));
                g2.setFont(new Font("SansSerif", Font.BOLD, 16));
                FontMetrics fm = g2.getFontMetrics();
                int sw = fm.stringWidth(CITY_NAMES[i]);
                g2.drawString(CITY_NAMES[i], x - sw / 2, y + 6);
            }
        }

        
        void drawAllEdges(Graphics2D g2) {
            g2.drawLine( 30,  50, 610,  50); // A─B─C─D  (top row)
            g2.drawLine(110, 180, 510, 180); // E─F─G    (mid row)
            g2.drawLine( 30,  50, 110, 180); // A─E
            g2.drawLine(230,  50, 110, 180); // B─E
            g2.drawLine(230,  50, 310, 180); // B─F
            g2.drawLine(430,  50, 310, 180); // C─F
            g2.drawLine(610,  50, 510, 180); // D─G
            g2.drawLine(230, 320, 610, 320); // I─J─K    (lower row)
            g2.drawLine(110, 180,  30, 320); // E─H
            g2.drawLine(110, 180, 230, 320); // E─I
            g2.drawLine(110, 180, 430, 320); // E─J
            g2.drawLine(310, 180, 430, 320); // F─J
            g2.drawLine(510, 180, 610, 320); // G─K
            g2.drawLine( 40, 460, 330, 460); // L─M─N    (bottom row)
            g2.drawLine(190, 460, 430, 320); // M─J
            g2.drawLine( 30, 320,  40, 460); // H─L
            g2.drawLine(230, 320,  40, 460); // I─L
            g2.drawLine(230, 320, 190, 460); // I─M
            g2.drawLine(430, 320, 330, 460); // J─N
            g2.drawLine(610, 320, 330, 460); // K─N
            g2.drawLine(610, 320, 470, 460); // K─O
            g2.drawLine(430, 320, 470, 460); // J─O
            g2.drawLine(470, 460, 620, 460); // O─P
            g2.drawLine(600, 310, 610, 450); // K─P  
        }
    }

    // ─────────────────────── ENTRY POINT ───────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RouteOptimization().setVisible(true));
    }
}
