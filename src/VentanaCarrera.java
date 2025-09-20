import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class VentanaCarrera extends JFrame {

    private JLabel lblCarro1, lblCarro2;

    public VentanaCarrera(String urlCarro1, String urlCarro2) {
        setTitle("Carrera de Carros");
        setSize(800, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Carro 1
        lblCarro1 = crearCarro(urlCarro1);
        lblCarro1.setBounds(50, 200, 100, 50);
        add(lblCarro1);

        // Carro 2
        lblCarro2 = crearCarro(urlCarro2);
        lblCarro2.setBounds(50, 300, 100, 50);
        add(lblCarro2);

        setVisible(true);
    }

    VentanaCarrera(String jugador1Nombre, String jugador2Nombre, String urlJugador1, String urlJugador2) {
    }

    private JLabel crearCarro(String url) {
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
}
