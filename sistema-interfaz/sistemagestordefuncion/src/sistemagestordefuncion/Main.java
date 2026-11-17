package sistemagestordefuncion;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import sistemagestordefuncion.controlador.GestorDefuncion;
import sistemagestordefuncion.vista.VentanaPrincipal;

public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // Si falla, se usa el aspecto por defecto de Swing.
        }
        // Todo el código de Swing debe ejecutarse en el hilo de eventos (EDT).
        SwingUtilities.invokeLater(() -> {
            GestorDefuncion gestor = new GestorDefuncion();
            new VentanaPrincipal(gestor).setVisible(true);
        });
    }

}
