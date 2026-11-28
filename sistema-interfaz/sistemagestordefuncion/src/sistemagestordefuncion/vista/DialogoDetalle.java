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

public class DialogoDetalle {

    private final JFrame padre;

    public DialogoDetalle(JFrame padre) {
        this.padre = padre;
    }

    public void mostrar(CertificadoMedico certificado) {
        Fallecido f = certificado.getFallecido();
        JDialog ventana = new JDialog(padre, "Detalle del certificado médico", true);
        ventana.setSize(920, 740);
        ventana.setMinimumSize(new Dimension(760, 580));
        ventana.setLocationRelativeTo(padre);
        ventana.setLayout(new BorderLayout(0, 12));

        JPanel cabecera = new JPanel(new GridLayout(2, 1, 0, 6));
        cabecera.setBackground(celesteMedio);
        cabecera.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        JLabel titulo = new JLabel("CERTIFICADO MÉDICO DE DEFUNCIÓN");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        JLabel subtitulo = new JLabel("N° " + certificado.getIdCertificado() + "  |  Documento académico");
        subtitulo.setForeground(Color.WHITE);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 15));
        cabecera.add(titulo);
        cabecera.add(subtitulo);
        ventana.add(cabecera, BorderLayout.NORTH);

        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setBackground(Color.WHITE);
        contenido.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        contenido.add(crearSeccionDetalle("INFORMACIÓN DEL CERTIFICADO", new String[][]{
            {"Número", String.valueOf(certificado.getIdCertificado())},
            {"Fecha de emisión", certificado.getFechaEmision().format(formato)},
            {"Causa de muerte", certificado.getCausaMuerte()}
        }));
        contenido.add(Box.createVerticalStrut(12));
        contenido.add(crearSeccionDetalle("INFORMACIÓN DEL FALLECIDO", new String[][]{
            {"DNI", f.getDni()},
            {"Nombres y apellidos", f.getNombres() + " " + f.getApellidos()},
            {"Sexo", f.getSexo()},
            {"Nacionalidad", f.getNacionalidad()},
            {"Edad", f.getEdadFallecimiento() + " años"},
            {"Fecha de nacimiento", f.getFechaNacimiento().format(formato)}
        }));
        contenido.add(Box.createVerticalStrut(12));
        contenido.add(crearSeccionDetalle("INFORMACIÓN DEL FALLECIMIENTO", new String[][]{
            {"Fecha", f.getFechaFallecimiento().format(formato)},
            {"Hora", f.getHoraDeceso().toString()},
            {"Departamento", f.getDepartamento()},
            {"Provincia", f.getProvincia()},
            {"Distrito", f.getDistrito()},
            {"Sitio de ocurrencia", f.getSitioOcurrencia()},
            {"Dirección", f.getDireccion()}
        }));
        contenido.add(Box.createVerticalStrut(12));
        contenido.add(crearSeccionDetalle("INFORMACIÓN DEL MÉDICO", new String[][]{
            {"Médico", certificado.getMedico().getNombres() + " " + certificado.getMedico().getApellidos()},
            {"DNI", certificado.getMedico().getDni()},
            {"CMP", certificado.getMedico().getColegiatura()},
            {"Especialidad", certificado.getMedico().getEspecialidad()}
        }));

        JScrollPane desplazamiento = new JScrollPane(contenido);
        desplazamiento.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        desplazamiento.getVerticalScrollBar().setUnitIncrement(18);
        ventana.add(desplazamiento, BorderLayout.CENTER);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        acciones.setBackground(Color.WHITE);
        JButton cerrar = new JButton("Cerrar");
        estiloBoton(cerrar);
        cerrar.addActionListener(e -> ventana.dispose());
        acciones.add(cerrar);
        ventana.add(acciones, BorderLayout.SOUTH);
        ventana.setVisible(true);
    }
}