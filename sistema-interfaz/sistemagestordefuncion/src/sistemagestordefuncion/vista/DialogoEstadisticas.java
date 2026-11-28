package sistemagestordefuncion.vista;

import java.awt.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import sistemagestordefuncion.modelo.*;
import sistemagestordefuncion.controlador.GestorDefuncion;
import static sistemagestordefuncion.vista.EstiloMedico.*;

public class DialogoEstadisticas {

    private final JFrame padre;
    private final Medico medico;
    private final GestorDefuncion gestor;

    public DialogoEstadisticas(JFrame padre, Medico medico, GestorDefuncion gestor) {
        this.padre = padre;
        this.medico = medico;
        this.gestor = gestor;
    }

    private void aviso(String mensaje) {
        EstiloMedico.aviso(padre, mensaje);
    }

    public void mostrar() {
        ArrayList<CertificadoMedico> lista = gestor.listarCertificados(medico);
        String[] lugares = {"Hospital", "Centro de salud", "Domicilio", "Vía pública", "Otro"};
        int[] cantidades = new int[lugares.length];
        for (CertificadoMedico c : lista) {
            String sitio = c.getFallecido().getSitioOcurrencia();
            for (int i = 0; i < lugares.length; i++) {
                if (lugares[i].equals(sitio)) {
                    cantidades[i]++;
                }
            }
        }
        JPanel grafico = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setFont(new Font("SansSerif", Font.BOLD, 14));
                g.setColor(azulOscuro);
                g.drawString("CERTIFICADOS POR SITIO DE OCURRENCIA", 24, 30);
                int maximo = 1;
                for (int n : cantidades) {
                    if (n > maximo) {
                        maximo = n;
                    }
                }
                for (int i = 0; i < lugares.length; i++) {
                    int y = 60 + i * 58;
                    g.setColor(azulOscuro);
                    g.drawString(lugares[i], 22, y + 22);
                    int ancho = cantidades[i] * 310 / maximo;
                    g.setColor(new Color(124, 209, 237));
                    g.fillRoundRect(155, y + 3, ancho, 30, 8, 8);
                    g.setColor(azulOscuro);
                    g.drawString(String.valueOf(cantidades[i]), 165 + ancho, y + 23);
                }
                g.drawString("Total de certificados: " + lista.size(), 24, 390);
            }
        };
        
        grafico.setPreferredSize(new Dimension(575, 430));
        grafico.setBackground(Color.WHITE);
        grafico.setBorder(BorderFactory.createLineBorder(borde, 2));
        JPanel ventana = new JPanel(new BorderLayout(0, 12));
        ventana.setBackground(fondo);
        ventana.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        JLabel encabezado = new JLabel("ESTADÍSTICAS DE CERTIFICADOS", SwingConstants.CENTER);
        encabezado.setForeground(negro);
        encabezado.setFont(new Font("SansSerif", Font.BOLD, 22));
        ventana.add(encabezado, BorderLayout.NORTH);
        ventana.add(grafico, BorderLayout.CENTER);
        JOptionPane.showMessageDialog(padre, ventana, "Estadísticas", JOptionPane.PLAIN_MESSAGE);
    }
}