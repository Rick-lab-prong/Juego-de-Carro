package beachbuggyy;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;


/**
 *
 * @author DANILO
 */
public class Ventanaprincipal extends javax.swing.JFrame {
    private Map<String, String> carrosJugador1;
    private Map<String, String> carrosJugador2;

    private JPanel panelJuego;  // Panel donde se dibuja la carrera
    private Obstacle obstaculo; // Objeto de obstáculo

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Ventanaprincipal.class.getName());

    /**
     * Creates new form Ventanaprincipal
     */
    public Ventanaprincipal() {
    initComponents();
    setTitle("Carrera entre jugadores");
    setLocationRelativeTo(null); // centrar ventana

    // Texto inicial SIN null


 // Jugador 1
carrosJugador1 = new HashMap<>();
carrosJugador1.put("Rez", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQuk3p32XSR0pbBP0mYER0tPiwyoafv_Ph0X0xFBYY65GUCSgBO9dGtt9odlY1pXhVE70A&usqp=CAU");
carrosJugador1.put("Leilani", "https://i.pinimg.com/736x/27/1d/05/271d054dee74431f73c7bacf2be8fa56.jpg");
carrosJugador1.put("Beat Bot", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTuaWfm0-C_1Khmebnimz95N04CcXzWL8XPdZr3wEF6Wu6jD5sMpVqJdyYCPAQ0SEtckyM&usqp=CAU");
carrosJugador1.put("DiscoJimmy", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ05fYlaRZNnZ-a7fDRuSbE_nob-vL9xWYTf13Nx9aCkzfAQ1Zga6yXABbHzS0pWauoaRk&usqp=CAU");

// Jugador 2
carrosJugador2 = new HashMap<>();
carrosJugador2.put("Rez", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQuk3p32XSR0pbBP0mYER0tPiwyoafv_Ph0X0xFBYY65GUCSgBO9dGtt9odlY1pXhVE70A&usqp=CAU");
carrosJugador2.put("Mc Skelli", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTm6OJmtdMXI8-DWVYW84UBNhJoi04YwrO4RZVxO9W81up0HtrJnOlcH9kyApZ37_LrSJM&usqp=CAU");
carrosJugador2.put("Beat Bot", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTuaWfm0-C_1Khmebnimz95N04CcXzWL8XPdZr3wEF6Wu6jD5sMpVqJdyYCPAQ0SEtckyM&usqp=CAU");
carrosJugador2.put("DiscoJimmy", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ05fYlaRZNnZ-a7fDRuSbE_nob-vL9xWYTf13Nx9aCkzfAQ1Zga6yXABbHzS0pWauoaRk&usqp=CAU");
carrosJugador2.put("Bzorp", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQIlJpADEMhgaEEggxutUfeSumI2-W0M6rvY9aASvCOtt6OLzNJS2Zn6j_fgazU34PUjm0&usqp=CAU");
carrosJugador2.put("McSkelly", "https://media.istockphoto.com/id/664207132/vector/red-beach-buggy.jpg?s=612x612&w=0&k=20&c=Dp9Zpwr6plmp41734_FhirS12s_craz4HthG4Rr4_yk=");
 
       Carro.removeAllItems();
        for (String nombre : carrosJugador1.keySet()) Carro.addItem(nombre);

        jComboBox3.removeAllItems();
        for (String nombre : carrosJugador2.keySet()) jComboBox3.addItem(nombre);

        jComboBox2.removeAllItems();
        jComboBox2.addItem("Jugador vs Jugador");
        jComboBox2.addItem("Jugador vs PC");
    }
     
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Carro = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jComboBox3 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Modo de juego ");

        jLabel2.setText("Jugador 1");

        jLabel3.setText("Jugador 2");

        Carro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Carro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CarroActionPerformed(evt);
            }
        });

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox3ActionPerformed(evt);
            }
        });

        jButton1.setText("Iniciar Juego ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(68, 68, 68)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Carro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(143, 143, 143)
                        .addComponent(jButton1)))
                .addContainerGap(143, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(Carro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(59, 59, 59)
                .addComponent(jButton1)
                .addContainerGap(67, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

    iniciarCarrera();
}
    private void iniciarCarrera() {

    String jugador1Nombre = (String) Carro.getSelectedItem();
    String jugador2Nombre = (String) jComboBox3.getSelectedItem();
    String modo = (String) jComboBox2.getSelectedItem();

    if (jugador1Nombre == null || jugador2Nombre == null) {
        JOptionPane.showMessageDialog(this, "Selecciona un carro para ambos jugadores");
        return;
    }

    String urlJugador1 = carrosJugador1.get(jugador1Nombre);
    String urlJugador2 = carrosJugador2.get(jugador2Nombre);

    System.out.println("Modo: " + modo);
    System.out.println("Jugador 1: " + jugador1Nombre + " - URL: " + urlJugador1);
    System.out.println("Jugador 2: " + jugador2Nombre + " - URL: " + urlJugador2);

    // 🚀 Abrir la ventana del juego
    new GameFrame(urlJugador1, urlJugador2, modo);

    // (Opcional) cerrar el menú principal si ya no lo necesitas
    // this.dispose();

     JOptionPane.showMessageDialog(this,
                "Modo: " + modo +
                        "\nJugador 1: " + jugador1Nombre +
                        "\nJugador 2: " + jugador2Nombre
        );
 iniciarJuegoEnPanel();
    }//GEN-LAST:event_jButton1ActionPerformed
 

    private void iniciarJuegoEnPanel() {
        if (panelJuego != null) remove(panelJuego); // Eliminar panel anterior si existe

        panelJuego = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Dibujar obstáculos
                if (obstaculo != null) obstaculo.draw(g);
                // Dibujar carros de ejemplo
                g.setColor(Color.BLUE);
                g.fillRect(50, 200, 50, 50); // Jugador 1
                g.setColor(Color.GREEN);
                g.fillRect(50, 300, 50, 50); // Jugador 2
            }
        };

        panelJuego.setPreferredSize(new Dimension(850, 400));
        add(panelJuego);
        revalidate();
        repaint();

        obstaculo = new Obstacle(400, 850); // Alto y ancho como el panel


        Timer timer = new Timer(30, e -> {
            obstaculo.update();
            panelJuego.repaint();
        });
        timer.start();
    }

    private void CarroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CarroActionPerformed
 //String carroJugador1 = (String) jComboBox1.getSelectedItem();
        //JOptionPane.showMessageDialog(this, "Jugador 1 ha seleccionado: " + carroJugador1);
    // TODO add your handling code here:
   // TODO add your handling code here:z
    }//GEN-LAST:event_CarroActionPerformed

    private void jComboBox3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox3ActionPerformed

        //String carroJugador2 = (String) jComboBox3.getSelectedItem();
        //JOptionPane.showMessageDialog(this, "Jugador 2 ha seleccionado: " + carroJugador2);
    
    // Mostrar mensaje indicando la elección

// TODO add your handling code here:
    }//GEN-LAST:event_jComboBox3ActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
   // Capturar la selección del Jugador 1
    String carroJugador1 = (String) jComboBox2.getSelectedItem();
    
    // Capturar el modo de juego (Jugador vs Jugador o Jugador vs PC)
    String modoJuego = (String) Carro.getSelectedItem();
    
    if (modoJuego.equals("Jugador vs Jugador")) {
        JOptionPane.showMessageDialog(this, "Modo: Jugador vs Jugador\nJugador 1 ha seleccionado: " + carroJugador1);
    } else if (modoJuego.equals("Jugador vs PC")) {
        JOptionPane.showMessageDialog(this, "Modo: Jugador vs PC\nJugador 1 ha seleccionado: " + carroJugador1);
        
        // Opcional: seleccionar automáticamente un carro para la PC
        String carroPC = "Ferrari"; // ejemplo, puedes hacerlo aleatorio
        JOptionPane.showMessageDialog(this, "La PC ha seleccionado: " + carroPC);
    }

    // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Ventanaprincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> Carro;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    // End of variables declaration//GEN-END:variables
}
