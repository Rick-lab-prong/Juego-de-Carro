package beachbuggyy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GameFrame extends JFrame {
    private String carro1Url, carro2Url, modo;
    private JLabel lblCarro1, lblCarro2;
    private int x1 = 50, x2 = 50, y1 = 200, y2 = 400;
    private Timer timer;
    private ArrayList<Obstacle> obstacles = new ArrayList<>();
    private Random random = new Random();
    private JPanel panel;

    public GameFrame(String carro1Url, String carro2Url, String modo) {
        this.carro1Url = carro1Url;
        this.carro2Url = carro2Url;
        this.modo = modo;

        this.setTitle("Beach Buggy - Esquiva Obstáculos");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);

        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                for (Obstacle o : obstacles) o.draw(g);
            }
        };
        panel.setBounds(0, 0, 800, 600);
        panel.setBackground(Color.pink);
        panel.setLayout(null);
        this.add(panel);

        lblCarro1 = createCarLabel(carro1Url);
        lblCarro1.setBounds(x1, y1, 100, 50);
        panel.add(lblCarro1);

        lblCarro2 = createCarLabel(carro2Url);
        lblCarro2.setBounds(x2, y2, 100, 50);
        panel.add(lblCarro2);

        // Teclado jugador 1 y jugador 2 si es humano
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                // Jugador 1: flechas arriba/abajo
                if(key == KeyEvent.VK_UP && y1 > 0) y1 -= 10;
                if(key == KeyEvent.VK_DOWN && y1 < panel.getHeight() - 50) y1 += 10;

                // Jugador 2 humano
                if(modo.equals("Jugador vs Jugador")) {
                    if(key == KeyEvent.VK_W && y2 > 0) y2 -= 10;
                    if(key == KeyEvent.VK_S && y2 < panel.getHeight() - 50) y2 += 10;
                }

                lblCarro1.setBounds(x1, y1, 100, 50);
                lblCarro2.setBounds(x2, y2, 100, 50);
            }
        });

        setFocusable(true);
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        startGame();
    }

    private JLabel createCarLabel(String url) {
        JLabel lbl = new JLabel();
        try {
            ImageIcon icon = new ImageIcon(new URL(url));
            Image img = icon.getImage().getScaledInstance(100, 50, Image.SCALE_SMOOTH);
            lbl.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lbl.setText("Carro");
        }
        return lbl;
    }

    private void startGame() {
        timer = new Timer(50, e -> {
            // Generar obstáculos aleatorios
            if(random.nextInt(100) < 10) obstacles.add(new Obstacle(panel.getHeight(), panel.getWidth()));

            // Actualizar obstáculos
            Iterator<Obstacle> it = obstacles.iterator();
            while(it.hasNext()) {
                Obstacle o = it.next();
                o.update();
                if(o.getX() + o.getWidth() < 0) it.remove();
            }

            // IA del PC si modo es "Jugador vs PC"
            if(modo.equals("Jugador vs PC")) {
                // Buscar el obstáculo más cercano a x2
                Obstacle peligro = null;
                int minDist = Integer.MAX_VALUE;
                for(Obstacle o : obstacles) {
                    if(o.getX() < x2 + 150 && o.getX() + o.getWidth() > x2) { // Obstáculo cercano
                        int distY = Math.abs((y2 + 25) - (o.getY() + o.getHeight()/2));
                        if(distY < minDist) {
                            minDist = distY;
                            peligro = o;
                        }
                    }
                }
                // Mover PC para esquivar
                if(peligro != null) {
                    if(y2 + 25 < peligro.getY()) y2 -= 5;
                    else if(y2 + 25 > peligro.getY() + peligro.getHeight()) y2 += 5;
                }
                // Limitar dentro de la pantalla
                if(y2 < 0) y2 = 0;
                if(y2 > panel.getHeight() - 50) y2 = panel.getHeight() - 50;

                lblCarro2.setBounds(x2, y2, 100, 50);
            }

            panel.repaint();

            // Colisiones
            for(Obstacle o : obstacles) {
                if(checkCollision(x1, y1, lblCarro1.getWidth(), lblCarro1.getHeight(), o)) {
                    endGame("Jugador 2 gana!");
                    return;
                }
                if(checkCollision(x2, y2, lblCarro2.getWidth(), lblCarro2.getHeight(), o)) {
                    endGame("Jugador 1 gana!");
                    return;
                }
            }
        });
        timer.start();
    }

    private boolean checkCollision(int x, int y, int w, int h, Obstacle o) {
        Rectangle carro = new Rectangle(x, y, w, h);
        Rectangle obstaculo = new Rectangle(o.getX(), o.getY(), o.getWidth(), o.getHeight());
        return carro.intersects(obstaculo);
    }

    private void endGame(String mensaje) {
        timer.stop();
        int opcion = JOptionPane.showConfirmDialog(this, mensaje + "\n¿Quieres jugar de nuevo?", "Fin del juego", JOptionPane.YES_NO_OPTION);
        if(opcion == JOptionPane.YES_OPTION) new Ventanaprincipal().setVisible(true);

        dispose();
    }
}
