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

public final class EstiloMedico {

    public static final Color azulOscuro = new Color(10, 82, 145);
    public static final Color celesteClaro = Color.WHITE;
    public static final Color celesteMedio = new Color(10, 82, 145);
    public static final Color borde = new Color(10, 82, 145);
    public static final Color fondo = Color.WHITE;
    public static final Color negro = Color.BLACK;
    public static final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private EstiloMedico() {
    }

    public static JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setForeground(negro);
        l.setFont(new Font("SansSerif", Font.BOLD, 14));
        return l;
    }

    public static void aviso(Component padre, String mensaje) {
        JOptionPane.showMessageDialog(padre, mensaje, "Revise los datos", JOptionPane.WARNING_MESSAGE);
    }

    public static JSpinner crearCalendario() {
        JSpinner calendario = new JSpinner(new SpinnerDateModel());
        calendario.setEditor(new JSpinner.DateEditor(calendario, "dd/MM/yyyy"));
        calendario.setFont(new Font("SansSerif", Font.PLAIN, 15));
        return calendario;
    }

    public static LocalDate convertirFecha(JSpinner calendario) {
        try {
            calendario.commitEdit();
        } catch (java.text.ParseException e) {
            throw new IllegalArgumentException("Ingrese una fecha válida.");
        }
        java.util.Date fecha = (java.util.Date) calendario.getValue();
        return fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static void prepararCombo(JComboBox<?> combo) {
        combo.setPreferredSize(new Dimension(240, 32));
        combo.setFont(new Font("SansSerif", Font.PLAIN, 15));
        combo.setBackground(Color.WHITE);
    }

    public static void agregarFila(JPanel panel, String texto, JComponent componente) {
        GridBagConstraints gbc = new GridBagConstraints();
        int fila = panel.getComponentCount() / 2;
        gbc.insets = new Insets(9, 5, 9, 6);
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(etiqueta(texto), gbc);

        gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 5, 9, 5);
        gbc.gridx = 1;
        gbc.gridy = fila;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        if (componente instanceof JTextField) {
            ((JTextField) componente).setPreferredSize(new Dimension(240, 32));
            ((JTextField) componente).setFont(new Font("SansSerif", Font.PLAIN, 15));
        } else if (componente instanceof JComboBox) {
            prepararCombo((JComboBox<?>) componente);
        } else if (componente instanceof JSpinner) {
            componente.setPreferredSize(new Dimension(240, 32));
        }
        panel.add(componente, gbc);
    }

    public static JPanel crearPanelPaso(String titulo, String subtitulo) {
        JPanel principal = new JPanel(new BorderLayout(0, 14));
        principal.setPreferredSize(new Dimension(860, 470));
        principal.setBackground(fondo);

        JPanel encabezado = new JPanel(new GridLayout(2, 1, 0, 3));
        encabezado.setBackground(celesteClaro);
        encabezado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 2),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        JLabel t = new JLabel(titulo);
        t.setFont(new Font("SansSerif", Font.BOLD, 22));
        t.setForeground(azulOscuro);
        JLabel s = new JLabel(subtitulo);
        s.setFont(new Font("SansSerif", Font.PLAIN, 14));
        s.setForeground(azulOscuro);
        encabezado.add(t);
        encabezado.add(s);
        principal.add(encabezado, BorderLayout.NORTH);
        return principal;
    }

    public static JPanel crearFormularioDosColumnas() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 2),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)));
        return form;
    }

    public static JPanel crearGrupo(String nombre, JPanel contenido) {
        JPanel grupo = new JPanel(new BorderLayout(0, 8));
        grupo.setBackground(Color.WHITE);
        grupo.setBorder(BorderFactory.createLineBorder(borde, 2));
        JLabel titulo = new JLabel("  " + nombre);
        titulo.setOpaque(true);
        titulo.setBackground(celesteMedio);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 15));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 8, 10, 8));
        grupo.add(titulo, BorderLayout.NORTH);
        grupo.add(contenido, BorderLayout.CENTER);
        return grupo;
    }

    // Presenta el resumen dentro de una tarjeta; el texto largo no se corta.
    public static JPanel panelResumen(String titulo, String[][] datos) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 9));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 2),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)));
        JLabel encabezado = new JLabel("  " + titulo);
        encabezado.setOpaque(true);
        encabezado.setBackground(celesteMedio);
        encabezado.setForeground(negro);
        encabezado.setFont(new Font("SansSerif", Font.BOLD, 15));
        tarjeta.add(encabezado, BorderLayout.NORTH);

        JTextArea informacion = new JTextArea();
        informacion.setFont(new Font("SansSerif", Font.PLAIN, 14));
        informacion.setForeground(negro);
        informacion.setBackground(Color.WHITE);
        informacion.setEditable(false);
        informacion.setLineWrap(true);
        informacion.setWrapStyleWord(true);
        StringBuilder texto = new StringBuilder();
        for (String[] dato : datos) {
            texto.append(dato[0]).append(":  ").append(dato[1] == null ? "" : dato[1]).append("\n");
        }
        informacion.setText(texto.toString());
        JScrollPane barra = new JScrollPane(informacion);
        barra.setBorder(null);
        barra.getVerticalScrollBar().setUnitIncrement(12);
        tarjeta.add(barra, BorderLayout.CENTER);
        return tarjeta;
    }

    public static JPanel crearSeccionDetalle(String titulo, String[][] datos) {
        JPanel bloque = new JPanel(new BorderLayout(0, 0));
        bloque.setBackground(Color.WHITE);
        bloque.setAlignmentX(Component.LEFT_ALIGNMENT);
        bloque.setBorder(BorderFactory.createLineBorder(new Color(180, 202, 218), 1));
        bloque.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        JLabel encabezado = new JLabel("  " + titulo);
        encabezado.setOpaque(true);
        encabezado.setBackground(azulOscuro);
        encabezado.setForeground(Color.WHITE);
        encabezado.setFont(new Font("SansSerif", Font.BOLD, 15));
        encabezado.setBorder(BorderFactory.createEmptyBorder(9, 8, 9, 8));
        bloque.add(encabezado, BorderLayout.NORTH);

        JPanel cuerpo = new JPanel(new GridBagLayout());
        cuerpo.setBackground(Color.WHITE);
        cuerpo.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        for (int i = 0; i < datos.length; i++) {
            JLabel nombre = new JLabel(datos[i][0] + ":");
            nombre.setForeground(Color.BLACK);
            nombre.setFont(new Font("SansSerif", Font.BOLD, 14));
            GridBagConstraints etiqueta = new GridBagConstraints();
            etiqueta.gridx = 0;
            etiqueta.gridy = i;
            etiqueta.anchor = GridBagConstraints.NORTHWEST;
            etiqueta.insets = new Insets(5, 4, 5, 16);
            cuerpo.add(nombre, etiqueta);

            JTextArea valor = new JTextArea(datos[i][1] == null ? "" : datos[i][1]);
            valor.setEditable(false);
            valor.setLineWrap(true);
            valor.setWrapStyleWord(true);
            valor.setOpaque(false);
            valor.setFont(new Font("SansSerif", Font.PLAIN, 14));
            valor.setForeground(Color.BLACK);
            valor.setBorder(null);
            GridBagConstraints dato = new GridBagConstraints();
            dato.gridx = 1;
            dato.gridy = i;
            dato.weightx = 1;
            dato.fill = GridBagConstraints.HORIZONTAL;
            dato.anchor = GridBagConstraints.NORTHWEST;
            dato.insets = new Insets(5, 4, 5, 4);
            cuerpo.add(valor, dato);
        }
        bloque.add(cuerpo, BorderLayout.CENTER);
        return bloque;
    }

    public static void estiloBoton(JButton boton) {
        boton.setFont(new Font("SansSerif", Font.BOLD, 13));
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(220, 241, 251));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 1),
                BorderFactory.createEmptyBorder(8, 11, 8, 11)));
    }

    public static void datoPerfil(JPanel panel, String etiqueta, String valor) {
        JLabel nombre = new JLabel(etiqueta + ":");
        nombre.setFont(new Font("SansSerif", Font.BOLD, 13));
        nombre.setForeground(negro);
        JTextField dato = new JTextField(valor);
        dato.setEditable(false);
        dato.setBackground(Color.WHITE);
        dato.setFont(new Font("SansSerif", Font.PLAIN, 13));
        dato.setForeground(negro);
        panel.add(nombre);
        panel.add(dato);
    }

    public static String detalle(CertificadoMedico c) {
        Fallecido f = c.getFallecido();
        return "CERTIFICADO MÉDICO DE DEFUNCIÓN (ACADÉMICO) N° " + c.getIdCertificado()
                + "\nFecha de emisión: " + c.getFechaEmision().format(formato)
                + "\nMédico: " + c.getMedico().getNombres() + " " + c.getMedico().getApellidos()
                + " (CMP " + c.getMedico().getColegiatura() + ")"
                + "\nDNI: " + f.getDni()
                + "\nNombre: " + f.getNombres() + " " + f.getApellidos()
                + "\nSexo: " + f.getSexo()
                + "\nNacionalidad: " + f.getNacionalidad()
                + "\nEdad al fallecer: " + f.getEdadFallecimiento()
                + "\nNacimiento: " + f.getFechaNacimiento().format(formato)
                + "\nFallecimiento: " + f.getFechaFallecimiento().format(formato)
                + "\nHora: " + f.getHoraDeceso()
                + "\nDepartamento: " + f.getDepartamento()
                + "\nProvincia: " + f.getProvincia()
                + "\nDistrito: " + f.getDistrito()
                + "\nSitio de ocurrencia: " + f.getSitioOcurrencia()
                + "\nDirección: " + f.getDireccion()
                + "\nCausa: " + c.getCausaMuerte();
    }
}