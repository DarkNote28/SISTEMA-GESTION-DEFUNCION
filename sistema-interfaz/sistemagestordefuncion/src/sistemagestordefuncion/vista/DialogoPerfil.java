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

public class DialogoPerfil {

    private final JFrame padre;
    private final Medico medico;
    private final GestorDefuncion gestor;

    public DialogoPerfil(JFrame padre, Medico medico, GestorDefuncion gestor) {
        this.padre = padre;
        this.medico = medico;
        this.gestor = gestor;
    }

    private void aviso(String mensaje) {
        EstiloMedico.aviso(padre, mensaje);
    }

    public void mostrar() {
        JPanel perfil = new JPanel(new BorderLayout(12, 14));
        perfil.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        perfil.setBackground(fondo);
        JLabel cabecera = new JLabel("PERFIL DEL MÉDICO", SwingConstants.CENTER);
        cabecera.setFont(new Font("SansSerif", Font.BOLD, 21));
        cabecera.setForeground(negro);
        perfil.add(cabecera, BorderLayout.NORTH);
        JPanel campos = new JPanel(new GridLayout(0, 2, 12, 14));
        campos.setBackground(Color.WHITE);
        campos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 2),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        datoPerfil(campos, "DNI", medico.getDni());
        datoPerfil(campos, "Nombres", medico.getNombres());
        datoPerfil(campos, "Apellidos", medico.getApellidos());
        datoPerfil(campos, "Colegiatura (CMP)", medico.getColegiatura());
        datoPerfil(campos, "Especialidad", medico.getEspecialidad());
        datoPerfil(campos, "Certificados emitidos", String.valueOf(gestor.listarCertificados(medico).size()));
        perfil.add(campos, BorderLayout.CENTER);
        perfil.setPreferredSize(new Dimension(590, 360));
        JOptionPane.showMessageDialog(padre, perfil, "Mi perfil médico", JOptionPane.PLAIN_MESSAGE);
    }
}