package sistemagestordefuncion.vista;

//Importacion de paquetes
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

public class VentanaMedico extends JFrame {

    private final Medico medico;
    private final GestorDefuncion gestor;
    private final CertificadoRepositorio repo;
    private final Color azul = new Color(24, 65, 110);
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public VentanaMedico(Medico medico, GestorDefuncion gestor) {

        this.medico = medico;
        this.gestor = gestor;
        this.repo = gestor.getCertificados();

        setTitle("Gestión de defunciones - Panel del médico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 480);
        setLocationRelativeTo(null);

        JPanel raiz = new JPanel(new BorderLayout(14, 14));
        raiz.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        raiz.setBackground(new Color(246, 249, 253));

        setContentPane(raiz);

        JLabel titulo = new JLabel(
                "GESTIÓN DE DEFUNCIONES",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("SansSerif", Font.BOLD, 23));
        titulo.setForeground(azul);

        raiz.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(5, 1, 12, 12));
        centro.setOpaque(false);

        centro.add(new JLabel(
                "Dr(a). " + medico.getNombres() + " "
                + medico.getApellidos() + "  |  "
                + medico.getEspecialidad(),
                SwingConstants.CENTER
        ));

        boton(centro, "Emitir certificado de defunción", () -> emitir());

        boton(centro, "Mis certificados / Buscar certificado",
                () -> consultarCertificados());

        boton(centro, "Mi perfil médico", () -> mostrarPerfil());

        boton(centro, "Cerrar sesión", () -> {
            new VentanaPrincipal(gestor).setVisible(true);
            dispose();
        });

        raiz.add(centro, BorderLayout.CENTER);
    }

    private void boton(JPanel panel, String texto, Runnable accion) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 15));
        boton.setFocusPainted(false);
        boton.addActionListener(e -> accion.run());
        panel.add(boton);
    }

    private JTextField campo(JPanel panel, String etiqueta) {
        JTextField texto = new JTextField(20);
        panel.add(new JLabel(etiqueta));
        panel.add(texto);
        return texto;
    }

    // Primera etapa: datos del fallecido. No se guarda nada todavía.
    private void emitir() {
        JPanel datos = new JPanel(new GridLayout(0, 2, 9, 10));
        JTextField dni = campo(datos, "DNI del fallecido:");
        JTextField nombres = campo(datos, "Nombres:");
        JTextField apellidos = campo(datos, "Apellidos:");
        JSpinner nacimiento = crearCalendario();
        datos.add(new JLabel("Fecha de nacimiento:"));
        datos.add(nacimiento);
        JSpinner fallecimiento = crearCalendario();
        datos.add(new JLabel("Fecha de fallecimiento:"));
        datos.add(fallecimiento);
        JTextField hora = campo(datos, "Hora del deceso (HH:mm):");
        JComboBox<String> causa = new JComboBox<>(new String[]{
            "Seleccione una causa", "Enfermedad cardiovascular", "Enfermedad respiratoria",
            "Cáncer", "Enfermedad infecciosa", "Accidente", "Causa externa",
            "Causa indeterminada", "Otra (especificar)"
        });
        datos.add(new JLabel("Causa de muerte:"));
        datos.add(causa);
        JTextField otraCausa = new JTextField();
        otraCausa.setEnabled(false);
        datos.add(new JLabel("Especifique otra causa:"));
        datos.add(otraCausa);
        causa.addActionListener(e -> otraCausa.setEnabled("Otra (especificar)".equals(causa.getSelectedItem())));

        while (true) {
            int opcion = JOptionPane.showConfirmDialog(this, datos,
                    "Etapa 1 de 2 - Datos del fallecido", JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);
            if (opcion != JOptionPane.OK_OPTION) {
                return;
            }
            try {
                String numeroDni = dni.getText().trim();
                if (!numeroDni.matches("\\d{8}")) {
                    throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
                }
                if (repo.existePorDni(numeroDni)) {
                    throw new IllegalArgumentException("Ya existe un certificado para ese DNI.");
                }
                LocalDate fechaNacimiento = convertirFecha(nacimiento);
                LocalDate fechaFallecimiento = convertirFecha(fallecimiento);
                if (fechaFallecimiento.isBefore(fechaNacimiento)) {
                    throw new IllegalArgumentException("La fecha de fallecimiento no puede ser anterior al nacimiento.");
                }
                if (fechaFallecimiento.isAfter(LocalDate.now())) {
                    throw new IllegalArgumentException("La fecha de fallecimiento no puede ser futura.");
                }
                LocalTime horaDeceso;
                try {
                    horaDeceso = LocalTime.parse(hora.getText().trim());
                } catch (Exception ex) {
                    throw new IllegalArgumentException("Ingrese la hora con formato HH:mm, por ejemplo 14:30.");
                }
                if (fechaFallecimiento.equals(LocalDate.now()) && horaDeceso.isAfter(LocalTime.now())) {
                    throw new IllegalArgumentException("La hora de deceso no puede ser futura.");
                }
                String causaElegida = (String) causa.getSelectedItem();
                if (causa.getSelectedIndex() == 0) {
                    throw new IllegalArgumentException("Seleccione una causa de muerte.");
                }
                if ("Otra (especificar)".equals(causaElegida)) {
                    causaElegida = otraCausa.getText().trim();
                    if (causaElegida.isEmpty()) {
                        throw new IllegalArgumentException("Especifique la causa de muerte.");
                    }
                }
                Fallecido fallecido = new Fallecido(numeroDni, nombres.getText(),
                        apellidos.getText(), fechaNacimiento, fechaFallecimiento, horaDeceso);
                // Segunda etapa: revisar los datos y confirmar la emisión.
                if (confirmarCertificado(fallecido, causaElegida)) {
                    return;
                }
                // Si regresa de la segunda etapa, se conservan los datos ingresados.
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Revise los datos: " + ex.getMessage(),
                        "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private boolean confirmarCertificado(Fallecido fallecido, String causa) {
        JTextArea resumen = new JTextArea(15, 44);
        resumen.setEditable(false);
        resumen.setFont(new Font("Monospaced", Font.PLAIN, 13));
        resumen.setText("CERTIFICADO MÉDICO DE DEFUNCIÓN\n"
                + "==========================================\n"
                + "N° de certificado: " + repo.getSiguienteId() + " (por asignar)\n"
                + "Fecha de emisión: " + LocalDate.now().format(formato) + "\n"
                + "Médico responsable: " + medico.getNombres() + " " + medico.getApellidos() + "\n"
                + "CMP: " + medico.getColegiatura() + "\n"
                + "Especialidad: " + medico.getEspecialidad() + "\n\n"
                + "DATOS DEL FALLECIDO\n"
                + "DNI: " + fallecido.getDni() + "\n"
                + "Nombres: " + fallecido.getNombres() + " " + fallecido.getApellidos() + "\n"
                + "Nacimiento: " + fallecido.getFechaNacimiento().format(formato) + "\n"
                + "Fallecimiento: " + fallecido.getFechaFallecimiento().format(formato) + "\n"
                + "Hora: " + fallecido.getHoraDeceso() + "\n"
                + "Causa: " + causa + "\n");
        int respuesta = JOptionPane.showOptionDialog(this, new JScrollPane(resumen),
                "Etapa 2 de 2 - Revisar y emitir certificado",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null,
                new Object[]{"Emitir certificado", "Volver a corregir", "Cancelar"},
                "Emitir certificado");
        if (respuesta == 0) {
            try {
                if (repo.existePorDni(fallecido.getDni())) {
                    throw new IllegalArgumentException("Ya existe un certificado para este DNI.");
                }
                CertificadoMedico certificado = new CertificadoMedico(repo.generarId(),
                        LocalDate.now(), causa, medico, fallecido);
                repo.agregar(certificado);
                JOptionPane.showMessageDialog(this, "Certificado emitido correctamente. N° "
                        + certificado.getIdCertificado(), "Registro completado",
                        JOptionPane.INFORMATION_MESSAGE);
                return true;
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
            }
        }
        return respuesta == 2 || respuesta == JOptionPane.CLOSED_OPTION;
    }

    private JSpinner crearCalendario() {
        JSpinner calendario = new JSpinner(new SpinnerDateModel());
        calendario.setEditor(new JSpinner.DateEditor(calendario, "dd/MM/yyyy"));
        return calendario;
    }

    private LocalDate convertirFecha(JSpinner calendario) {
        try {
            calendario.commitEdit();
        } catch (java.text.ParseException e) {
            throw new IllegalArgumentException("Ingrese una fecha válida.");
        }
        java.util.Date fecha = (java.util.Date) calendario.getValue();
        return fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private String detalle(CertificadoMedico c) {
        Fallecido f = c.getFallecido();
        return "CERTIFICADO MÉDICO N° " + c.getIdCertificado()
                + "\nFecha de emisión: " + c.getFechaEmision().format(formato)
                + "\nCausa: " + c.getCausaMuerte()
                + "\nMédico: " + c.getMedico().getNombres() + " " + c.getMedico().getApellidos()
                + " (CMP " + c.getMedico().getColegiatura() + ")"
                + "\nDNI del fallecido: " + f.getDni()
                + "\nNombre: " + f.getNombres() + " " + f.getApellidos()
                + "\nNacimiento: " + f.getFechaNacimiento().format(formato)
                + "\nFallecimiento: " + f.getFechaFallecimiento().format(formato)
                + "\nHora: " + f.getHoraDeceso();
    }

    // Una única pantalla contiene el listado y la búsqueda por DNI.
    private void consultarCertificados() {
        ArrayList<CertificadoMedico> lista = repo.listarPorMedico(medico);
        String[] columnas = {"N°", "DNI", "Fallecido", "Fecha de fallecimiento", "Causa"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tabla = new JTable(modelo);
        tabla.setAutoCreateRowSorter(true);
        tabla.setRowHeight(26);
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
        JPanel busqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        busqueda.add(new JLabel("Buscar por DNI:"));
        busqueda.add(filtro);
        JButton limpiar = new JButton("Mostrar todos");
        limpiar.addActionListener(e -> filtro.setText(""));
        busqueda.add(limpiar);
        encabezado.add(busqueda, BorderLayout.NORTH);
        encabezado.add(contador, BorderLayout.SOUTH);
        JButton ver = new JButton("Ver certificado seleccionado");
        ver.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un certificado de la tabla.");
                return;
            }
            int id = (Integer) modelo.getValueAt(tabla.convertRowIndexToModel(fila), 0);
            for (CertificadoMedico c : lista) {
                if (c.getIdCertificado() == id) {
                    JTextArea texto = new JTextArea(detalle(c), 13, 42);
                    texto.setEditable(false);
                    JOptionPane.showMessageDialog(this, new JScrollPane(texto),
                            "Detalle del certificado", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
            }
        });
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.add(encabezado, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        panel.add(ver, BorderLayout.SOUTH);
        panel.setPreferredSize(new Dimension(800, 370));
        JOptionPane.showMessageDialog(this, panel, "Mis certificados y búsqueda",
                JOptionPane.PLAIN_MESSAGE);
    }

    private void mostrarPerfil() {
        JPanel perfil = new JPanel(new BorderLayout(12, 14));
        perfil.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        JLabel cabecera = new JLabel("PERFIL DEL MÉDICO", SwingConstants.CENTER);
        cabecera.setFont(new Font("SansSerif", Font.BOLD, 21));
        cabecera.setForeground(azul);
        perfil.add(cabecera, BorderLayout.NORTH);
        JPanel campos = new JPanel(new GridLayout(0, 2, 12, 14));
        datoPerfil(campos, "DNI", medico.getDni());
        datoPerfil(campos, "Nombres", medico.getNombres());
        datoPerfil(campos, "Apellidos", medico.getApellidos());
        datoPerfil(campos, "Colegiatura (CMP)", medico.getColegiatura());
        datoPerfil(campos, "Especialidad", medico.getEspecialidad());
        datoPerfil(campos, "Certificados emitidos", String.valueOf(repo.listarPorMedico(medico).size()));
        perfil.add(campos, BorderLayout.CENTER);
        perfil.setPreferredSize(new Dimension(520, 290));
        JOptionPane.showMessageDialog(this, perfil, "Mi perfil médico", JOptionPane.PLAIN_MESSAGE);
    }

    private void datoPerfil(JPanel panel, String etiqueta, String valor) {
        JLabel nombre = new JLabel(etiqueta + ":");
        nombre.setFont(new Font("SansSerif", Font.BOLD, 13));
        JTextField dato = new JTextField(valor);
        dato.setEditable(false);
        dato.setBackground(Color.WHITE);
        panel.add(nombre);
        panel.add(dato);
    }
}
