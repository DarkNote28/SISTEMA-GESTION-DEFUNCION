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
        java.awt.Color tinta = new java.awt.Color(22, 52, 68);
        javax.swing.UIManager.put("Label.foreground", tinta);
        javax.swing.UIManager.put("Button.foreground", tinta);
        javax.swing.UIManager.put("Button.background", new java.awt.Color(185, 234, 250));
        javax.swing.UIManager.put("TextField.background", java.awt.Color.WHITE);
        javax.swing.UIManager.put("ComboBox.background", java.awt.Color.WHITE);
        javax.swing.UIManager.put("TextArea.foreground", tinta);
        javax.swing.UIManager.put("Table.foreground", tinta);
        javax.swing.UIManager.put("Table.background", java.awt.Color.WHITE);
        javax.swing.UIManager.put("TextField.foreground", tinta);
        javax.swing.UIManager.put("ComboBox.foreground", tinta);
        javax.swing.UIManager.put("Panel.background", new java.awt.Color(242, 251, 255));
        javax.swing.UIManager.put("OptionPane.background", new java.awt.Color(242, 251, 255));
        // Todo el código de Swing debe ejecutarse en el hilo de eventos (EDT).
        SwingUtilities.invokeLater(() -> {
            GestorDefuncion gestor = new GestorDefuncion();
            new VentanaPrincipal(gestor).setVisible(true);
        });
    }

}
