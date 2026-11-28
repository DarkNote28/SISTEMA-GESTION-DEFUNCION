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

public class DialogoCertificados {

    private final JFrame padre;
    private final Medico medico;
    private final GestorDefuncion gestor;

    public DialogoCertificados(JFrame padre, Medico medico, GestorDefuncion gestor) {
        this.padre = padre;
        this.medico = medico;
        this.gestor = gestor;
    }

    private void aviso(String mensaje) {
        EstiloMedico.aviso(padre, mensaje);
    }

    public void mostrar() {
        ArrayList<CertificadoMedico> lista = gestor.listarCertificados(medico);
        String[] columnas = {"N°", "DNI", "Fallecido", "Fecha de fallecimiento", "Causa"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tabla = new JTable(modelo);
        tabla.setAutoCreateRowSorter(true);
        tabla.setRowHeight(31);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setForeground(negro);
        tabla.setBackground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(celesteMedio);
        tabla.getTableHeader().setForeground(Color.BLACK);
        JTextField filtro = new JTextField(15);
        JLabel contador = new JLabel();
        Runnable actualizar = () -> {
            modelo.setRowCount(0);
            String busqueda = filtro.getText().trim();
            for (CertificadoMedico c : lista) {
                Fallecido f = c.getFallecido();
                if (busqueda.isEmpty() || f.getDni().contains(busqueda)) {
                    modelo.addRow(new Object[]{c.getIdCertificado(), f.getDni(),
                        f.getNombres() + " " + f.getApellidos(),
                        f.getFechaFallecimiento().format(formato), c.getCausaMuerte()});
                }
            }
            contador.setText("Certificados encontrados: " + modelo.getRowCount());
            contador.setForeground(negro);
        };
        filtro.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                actualizar.run();
            }

            public void removeUpdate(DocumentEvent e) {
                actualizar.run();
            }

            public void changedUpdate(DocumentEvent e) {
                actualizar.run();
            }
        });
        actualizar.run();
        JPanel encabezado = new JPanel(new BorderLayout(10, 8));
        encabezado.setBackground(fondo);
        JPanel busqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        busqueda.setBackground(fondo);
        JLabel lblBuscar = new JLabel("Buscar por DNI:");
        lblBuscar.setForeground(negro);
        busqueda.add(lblBuscar);
        busqueda.add(filtro);
        JButton limpiar = new JButton("Mostrar todos");
        limpiar.addActionListener(e -> filtro.setText(""));
        estiloBoton(limpiar);
        busqueda.add(limpiar);
        encabezado.add(busqueda, BorderLayout.NORTH);
        encabezado.add(contador, BorderLayout.SOUTH);
        JButton ver = new JButton("Ver certificado seleccionado");
        ver.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(padre, "Seleccione un certificado de la tabla.");
                return;
            }
            int id = (Integer) modelo.getValueAt(tabla.convertRowIndexToModel(fila), 0);
            for (CertificadoMedico c : lista) {
                if (c.getIdCertificado() == id) {
                    new DialogoDetalle(padre).mostrar(c);
                    break;
                }
            }
        });
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        panel.setBackground(fondo);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel cabeceraConsulta = new JPanel(new BorderLayout(0, 10));
        cabeceraConsulta.setBackground(fondo);
        JLabel tituloConsulta = new JLabel("MIS CERTIFICADOS", SwingConstants.LEFT);
        tituloConsulta.setForeground(negro);
        tituloConsulta.setFont(new Font("SansSerif", Font.BOLD, 22));
        cabeceraConsulta.add(tituloConsulta, BorderLayout.NORTH);
        cabeceraConsulta.add(encabezado, BorderLayout.CENTER);
        panel.add(cabeceraConsulta, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        acciones.setBackground(fondo);
        estiloBoton(ver);
        acciones.add(ver);
        JButton exportar = new JButton("Exportar seleccionado a TXT");
        exportar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) {
                aviso("Seleccione un certificado para exportar.");
                return;
            }
            int id = (Integer) modelo.getValueAt(tabla.convertRowIndexToModel(fila), 0);
            for (CertificadoMedico c : lista) {
                if (c.getIdCertificado() == id) {
                    exportarTxt(c);
                    break;
                }
            }
        });
        estiloBoton(exportar);
        acciones.add(exportar);
        panel.add(acciones, BorderLayout.SOUTH);
        panel.setPreferredSize(new Dimension(840, 430));
        JOptionPane.showMessageDialog(padre, panel, "Mis certificados", JOptionPane.PLAIN_MESSAGE);
    }

    private void exportarTxt(CertificadoMedico certificado) {
        JFileChooser selector = new JFileChooser();
        selector.setSelectedFile(new java.io.File("certificado_" + certificado.getIdCertificado() + ".txt"));
        if (selector.showSaveDialog(padre) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try (java.io.PrintWriter archivo = new java.io.PrintWriter(selector.getSelectedFile(), "UTF-8")) {
            archivo.println(detalle(certificado));
            JOptionPane.showMessageDialog(padre, "Archivo TXT guardado correctamente.");
        } catch (java.io.IOException e) {
            aviso("No se pudo guardar el TXT: " + e.getMessage());
        }
    }
}