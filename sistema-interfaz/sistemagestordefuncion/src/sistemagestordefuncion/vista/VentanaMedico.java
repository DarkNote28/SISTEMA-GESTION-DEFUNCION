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

public class VentanaMedico extends JFrame {

    private final Medico medico;
    private final GestorDefuncion gestor;
    private final Color azulOscuro = new Color(10, 82, 145);
    private final Color celesteClaro = Color.WHITE;
    private final Color celesteMedio = new Color(10, 82, 145);
    private final Color borde = new Color(10, 82, 145);
    private final Color fondo = Color.WHITE;
    private final Color negro = Color.BLACK;
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public VentanaMedico(Medico medico, GestorDefuncion gestor) {
        this.medico = medico;
        this.gestor = gestor;

        setTitle("Gestión de defunciones - Panel del médico (uso académico)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(890, 730);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel raiz = new JPanel(new BorderLayout(0, 12));
        raiz.setBackground(fondo);
        raiz.setBorder(BorderFactory.createEmptyBorder(16, 28, 16, 28));
        setContentPane(raiz);

        raiz.add(crearCabecera(), BorderLayout.NORTH);
        raiz.add(crearCentro(), BorderLayout.CENTER);

        JLabel pie = new JLabel("Proyecto académico de Programación Orientada a Objetos", SwingConstants.CENTER);
        pie.setForeground(negro);
        pie.setFont(new Font("SansSerif", Font.PLAIN, 13));
        raiz.add(pie, BorderLayout.SOUTH);
    }

    private JPanel crearCabecera() {
        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setBackground(celesteMedio);
        cabecera.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 2),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)));

        JLabel titulo = new JLabel("GESTIÓN DE DEFUNCIONES", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 27));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("SISTEMA DE CERTIFICADOS MÉDICOS - USO ACADÉMICO", SwingConstants.CENTER);
        subtitulo.setForeground(Color.WHITE);
        subtitulo.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel usuario = new JLabel("Dr(a). " + medico.getNombres() + " " + medico.getApellidos()
                + "  |  " + medico.getEspecialidad(), SwingConstants.CENTER);
        usuario.setForeground(Color.WHITE);
        usuario.setFont(new Font("SansSerif", Font.PLAIN, 16));

        JPanel textos = new JPanel(new GridLayout(3, 1, 0, 7));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);
        textos.add(usuario);
        cabecera.add(textos, BorderLayout.CENTER);

        return cabecera;
    }

    // Panel médico: cinco opciones visibles sin cortar los botones.
    private JPanel crearCentro() {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 10));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 2),
                BorderFactory.createEmptyBorder(12, 32, 12, 32)));

        JPanel titulos = new JPanel(new GridLayout(2, 1, 0, 3));
        titulos.setBackground(Color.WHITE);
        JLabel titulo = new JLabel("PANEL DEL MÉDICO", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setForeground(azulOscuro);
        JLabel subtitulo = new JLabel("Seleccione una opción para continuar", SwingConstants.CENTER);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(negro);
        titulos.add(titulo);
        titulos.add(subtitulo);
        tarjeta.add(titulos, BorderLayout.NORTH);

        JPanel botones = new JPanel(new GridLayout(5, 1, 0, 9));
        botones.setBackground(Color.WHITE);
        botones.add(crearBotonMenu("Emitir certificado de defunción",
                "Registrar los datos del fallecido y emitir el certificado.", () -> emitir()));
        botones.add(crearBotonMenu("Mis certificados",
                "Buscar por DNI, ver los datos y exportar TXT.", () -> consultarCertificados()));
        botones.add(crearBotonMenu("Estadísticas",
                "Ver certificados por sitio de ocurrencia.", () -> mostrarEstadisticas()));
        botones.add(crearBotonMenu("Mi perfil médico",
                "Consultar los datos del médico.", () -> mostrarPerfil()));
        botones.add(crearBotonMenu("Cerrar sesión",
                "Volver al menú principal.", () -> {
                    new VentanaPrincipal(gestor).setVisible(true);
                    dispose();
                }));
        tarjeta.add(botones, BorderLayout.CENTER);
        return tarjeta;
    }

    private JPanel crearBotonMenu(String titulo, String descripcion, Runnable accion) {
        JPanel contenedor = new JPanel(new BorderLayout(0, 3));
        contenedor.setBackground(Color.WHITE);
        contenedor.setBorder(BorderFactory.createEmptyBorder(2, 3, 2, 3));

        JButton boton = new JButton(titulo);
        boton.setFont(new Font("SansSerif", Font.BOLD, 16));
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(220, 241, 251));
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setHorizontalAlignment(SwingConstants.CENTER);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 1),
                BorderFactory.createEmptyBorder(7, 12, 7, 12)));
        boton.addActionListener(e -> accion.run());

        JLabel detalle = new JLabel(descripcion, SwingConstants.CENTER);
        detalle.setForeground(negro);
        detalle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        contenedor.add(boton, BorderLayout.CENTER);
        contenedor.add(detalle, BorderLayout.SOUTH);
        return contenedor;
    }

    private JTextField campo(JPanel panel, String etiqueta) {
        JTextField texto = new JTextField(22);
        texto.setFont(new Font("SansSerif", Font.PLAIN, 15));
        texto.setPreferredSize(new Dimension(220, 32));
        agregarFila(panel, etiqueta, texto);
        return texto;
    }

    private void emitir() {
        JPanel datos = crearPanelPaso(
                "1 DE 3  |  DATOS PERSONALES DEL FALLECIDO",
                "Complete la identificación básica del fallecido.");
        JPanel formDatos = crearFormularioDosColumnas();
        JTextField dni = campo(formDatos, "DNI (8 dígitos):");
        JTextField nombres = campo(formDatos, "Nombres:");
        JTextField apellidos = campo(formDatos, "Apellidos:");
        JSpinner nacimiento = crearCalendario();
        agregarFila(formDatos, "Fecha de nacimiento:", nacimiento);
        JComboBox<String> sexo = new JComboBox<>(new String[]{"Seleccione", "Masculino", "Femenino"});
        prepararCombo(sexo);
        agregarFila(formDatos, "Sexo:", sexo);
        JComboBox<String> nacionalidad = new JComboBox<>(new String[]{"Seleccione", "Peruana", "Extranjera"});
        prepararCombo(nacionalidad);
        agregarFila(formDatos, "Nacionalidad:", nacionalidad);
        datos.add(crearGrupo("IDENTIFICACIÓN", formDatos), BorderLayout.CENTER);
        datos.setPreferredSize(new Dimension(900, 480));
        datos.add(crearPanelAyudaPaso1(), BorderLayout.EAST);

        JPanel lugar = crearPanelPaso(
                "2 DE 3  |  DATOS DEL FALLECIMIENTO",
                "Registre la información del fallecimiento y la causa de muerte.");
        JPanel columnasLugar = new JPanel(new GridLayout(1, 2, 16, 0));
        columnasLugar.setOpaque(false);
        JPanel formLugar = crearFormularioDosColumnas();
        JPanel formCausa = crearFormularioDosColumnas();
        JSpinner fallecimiento = crearCalendario();
        agregarFila(formLugar, "Fecha de fallecimiento:", fallecimiento);
        JTextField hora = new JTextField(10);
        hora.setFont(new Font("SansSerif", Font.PLAIN, 15));
        agregarFila(formLugar, "Hora del deceso (HH:mm):", hora);
        JTextField departamento = new JTextField();
        departamento.setFont(new Font("SansSerif", Font.PLAIN, 15));
        agregarFila(formLugar, "Departamento:", departamento);
        JTextField provincia = new JTextField();
        provincia.setFont(new Font("SansSerif", Font.PLAIN, 15));
        agregarFila(formLugar, "Provincia:", provincia);
        JTextField distrito = new JTextField();
        distrito.setFont(new Font("SansSerif", Font.PLAIN, 15));
        agregarFila(formLugar, "Distrito:", distrito);
        JComboBox<String> sitio = new JComboBox<>(new String[]{
            "Seleccione", "Hospital", "Centro de salud", "Domicilio", "Vía pública", "Otro"
        });
        prepararCombo(sitio);
        agregarFila(formCausa, "Sitio de ocurrencia:", sitio);
        JTextField direccion = new JTextField();
        direccion.setFont(new Font("SansSerif", Font.PLAIN, 15));
        agregarFila(formCausa, "Dirección:", direccion);
        JComboBox<String> causa = new JComboBox<>(new String[]{
            "Seleccione una causa", "Enfermedad cardiovascular", "Enfermedad respiratoria",
            "Cáncer", "Enfermedad infecciosa", "Accidente", "Causa externa",
            "Causa indeterminada", "Otra (especificar)"
        });
        prepararCombo(causa);
        agregarFila(formCausa, "Causa de muerte:", causa);
        JTextField otraCausa = new JTextField();
        otraCausa.setFont(new Font("SansSerif", Font.PLAIN, 15));
        otraCausa.setEnabled(false);
        agregarFila(formCausa, "Especificar otra causa:", otraCausa);
        causa.addActionListener(e -> otraCausa.setEnabled(causa.getSelectedIndex() == 8));
        columnasLugar.add(crearGrupo("FECHA Y UBICACIÓN", formLugar));
        columnasLugar.add(crearGrupo("SITIO Y CAUSA DE MUERTE", formCausa));
        lugar.add(columnasLugar, BorderLayout.CENTER);
        lugar.setPreferredSize(new Dimension(1040, 510));

        int paso = 1;
        while (true) {
            if (paso == 1) {
                int op = JOptionPane.showOptionDialog(this, datos,
                        "Ventana 1/3 - Datos personales", JOptionPane.DEFAULT_OPTION,
                        JOptionPane.PLAIN_MESSAGE, null,
                        new String[]{"Siguiente", "Cancelar"}, "Siguiente");
                if (op != 0) {
                    return;
                }
                try {
                    new Persona(dni.getText(), nombres.getText(), apellidos.getText());
                    if (sexo.getSelectedIndex() == 0 || nacionalidad.getSelectedIndex() == 0) {
                        throw new IllegalArgumentException("Seleccione sexo y nacionalidad.");
                    }
                    if (convertirFecha(nacimiento).isAfter(LocalDate.now())) {
                        throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura.");
                    }
                    paso = 2;
                } catch (IllegalArgumentException ex) {
                    aviso(ex.getMessage());
                }
            } else {
                int op = JOptionPane.showOptionDialog(this, lugar,
                        "Ventana 2/3 - Datos del fallecimiento", JOptionPane.DEFAULT_OPTION,
                        JOptionPane.PLAIN_MESSAGE, null,
                        new String[]{"Anterior", "Revisar datos", "Cancelar"}, "Revisar datos");
                if (op == 0) {
                    paso = 1;
                    continue;
                }
                if (op != 1) {
                    return;
                }
                try {
                    LocalTime horaDeceso;
                    try {
                        horaDeceso = LocalTime.parse(hora.getText().trim());
                    } catch (Exception ex) {
                        throw new IllegalArgumentException("La hora debe tener formato HH:mm. Ejemplo: 14:30.");
                    }
                    if (sitio.getSelectedIndex() == 0) {
                        throw new IllegalArgumentException("Seleccione el sitio de ocurrencia.");
                    }
                    if (causa.getSelectedIndex() == 0) {
                        throw new IllegalArgumentException("Seleccione la causa de muerte.");
                    }
                    String causaElegida = String.valueOf(causa.getSelectedItem());
                    if (causa.getSelectedIndex() == 8) {
                        causaElegida = otraCausa.getText().trim();
                        if (causaElegida.isEmpty()) {
                            throw new IllegalArgumentException("Especifique la causa de muerte.");
                        }
                    }
                    Fallecido f = gestor.crearFallecido(dni.getText(), nombres.getText(),
                            apellidos.getText(), convertirFecha(nacimiento),
                            convertirFecha(fallecimiento), horaDeceso);
                    f.setSexo(String.valueOf(sexo.getSelectedItem()));
                    f.setNacionalidad(String.valueOf(nacionalidad.getSelectedItem()));
                    f.setDepartamento(departamento.getText());
                    f.setProvincia(provincia.getText());
                    f.setDistrito(distrito.getText());
                    f.setSitioOcurrencia(String.valueOf(sitio.getSelectedItem()));
                    f.setDireccion(direccion.getText());
                    int resultado = confirmarCertificado(f, causaElegida);
                    if (resultado == 0 || resultado == 2) {
                        return;
                    }
                } catch (IllegalArgumentException ex) {
                    aviso(ex.getMessage());
                }
            }
        }
    }

    private int confirmarCertificado(Fallecido f, String causa) {
        JPanel panel = crearPanelPaso(
                "3 DE 3  |  REVISIÓN Y EMISIÓN DEL CERTIFICADO",
                "Verifique la información antes de emitir el certificado.");
        JPanel centro = new JPanel(new GridLayout(2, 2, 12, 12));
        centro.setOpaque(false);
        centro.add(panelResumen("DATOS DEL FALLECIDO", new String[][]{
            {"DNI", f.getDni()},
            {"Nombres", f.getNombres() + " " + f.getApellidos()},
            {"Nacimiento", f.getFechaNacimiento().format(formato)},
            {"Edad", f.getEdadFallecimiento() + " años"},
            {"Sexo", f.getSexo()},
            {"Nacionalidad", f.getNacionalidad()}
        }));
        centro.add(panelResumen("DATOS DEL FALLECIMIENTO", new String[][]{
            {"Fecha", f.getFechaFallecimiento().format(formato)},
            {"Hora", f.getHoraDeceso().toString()},
            {"Departamento", f.getDepartamento()},
            {"Provincia", f.getProvincia()},
            {"Distrito", f.getDistrito()},
            {"Sitio", f.getSitioOcurrencia()},
            {"Dirección", f.getDireccion()},
            {"Causa", causa}
        }));
        centro.add(panelResumen("MÉDICO CERTIFICADOR", new String[][]{
            {"Médico", "Dr(a). " + medico.getNombres() + " " + medico.getApellidos()},
            {"DNI", medico.getDni()},
            {"CMP", medico.getColegiatura()},
            {"Especialidad", medico.getEspecialidad()}
        }));
        centro.add(panelResumen("INFORMACIÓN DEL CERTIFICADO", new String[][]{
            {"N° de certificado", String.valueOf(gestor.getSiguienteIdCertificado())},
            {"Fecha de emisión", LocalDate.now().format(formato)}
        }));
        panel.add(centro, BorderLayout.CENTER);
        panel.setPreferredSize(new Dimension(1010, 610));

        int op = JOptionPane.showOptionDialog(this, panel,
                "Ventana 3/3 - Revisar y emitir", JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE, null,
                new String[]{"Emitir certificado", "Anterior", "Cancelar"}, "Emitir certificado");
        if (op == 0) {
            CertificadoMedico c = gestor.emitirCertificado(medico, f, causa);
            JOptionPane.showMessageDialog(this,
                    "Certificado emitido correctamente. N° " + c.getIdCertificado());
            return 0;
        }
        if (op == 1) {
            return 1;
        }
        return 2;
    }

    private JPanel crearPanelPaso(String titulo, String subtitulo) {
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

    private JPanel crearFormularioDosColumnas() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 2),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)));
        return form;
    }

    private void agregarFila(JPanel panel, String texto, JComponent componente) {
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

    private void prepararCombo(JComboBox<?> combo) {
        combo.setPreferredSize(new Dimension(240, 32));
        combo.setFont(new Font("SansSerif", Font.PLAIN, 15));
        combo.setBackground(Color.WHITE);
    }

    private JPanel crearPanelAyudaPaso1() {
        JPanel ayuda = new JPanel(new BorderLayout(0, 10));
        ayuda.setPreferredSize(new Dimension(230, 0));
        ayuda.setBackground(celesteClaro);
        ayuda.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 2),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        JLabel titulo = new JLabel("Información");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        titulo.setForeground(azulOscuro);
        JTextArea texto = new JTextArea("En este paso registre los datos personales del fallecido.\n\n"
                + "Luego, en la siguiente ventana, completará la información del fallecimiento y la causa de muerte.");
        texto.setEditable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setFont(new Font("SansSerif", Font.PLAIN, 14));
        texto.setForeground(negro);
        texto.setBackground(celesteClaro);
        ayuda.add(titulo, BorderLayout.NORTH);
        ayuda.add(texto, BorderLayout.CENTER);
        return ayuda;
    }

    // Presenta el resumen dentro de una tarjeta; el texto largo no se corta.
    private JPanel panelResumen(String titulo, String[][] datos) {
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

    private JPanel crearGrupo(String nombre, JPanel contenido) {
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

    private JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setForeground(negro);
        l.setFont(new Font("SansSerif", Font.BOLD, 14));
        return l;
    }

    private void aviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Revise los datos", JOptionPane.WARNING_MESSAGE);
    }

    private JSpinner crearCalendario() {
        JSpinner calendario = new JSpinner(new SpinnerDateModel());
        calendario.setEditor(new JSpinner.DateEditor(calendario, "dd/MM/yyyy"));
        calendario.setFont(new Font("SansSerif", Font.PLAIN, 15));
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

    private void consultarCertificados() {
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
                JOptionPane.showMessageDialog(this, "Seleccione un certificado de la tabla.");
                return;
            }
            int id = (Integer) modelo.getValueAt(tabla.convertRowIndexToModel(fila), 0);
            for (CertificadoMedico c : lista) {
                if (c.getIdCertificado() == id) {
                    mostrarCertificadoGrande(c);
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
        JOptionPane.showMessageDialog(this, panel, "Mis certificados", JOptionPane.PLAIN_MESSAGE);
    }

    // Ventana amplia para consultar todo el certificado sin texto cortado.
    private void mostrarCertificadoGrande(CertificadoMedico certificado) {
        Fallecido f = certificado.getFallecido();
        JDialog ventana = new JDialog(this, "Detalle del certificado médico", true);
        ventana.setSize(920, 740);
        ventana.setMinimumSize(new Dimension(760, 580));
        ventana.setLocationRelativeTo(this);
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

    private JPanel crearSeccionDetalle(String titulo, String[][] datos) {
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

    private void exportarTxt(CertificadoMedico certificado) {
        JFileChooser selector = new JFileChooser();
        selector.setSelectedFile(new java.io.File("certificado_" + certificado.getIdCertificado() + ".txt"));
        if (selector.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try (java.io.PrintWriter archivo = new java.io.PrintWriter(selector.getSelectedFile(), "UTF-8")) {
            archivo.println(detalle(certificado));
            JOptionPane.showMessageDialog(this, "Archivo TXT guardado correctamente.");
        } catch (java.io.IOException e) {
            aviso("No se pudo guardar el TXT: " + e.getMessage());
        }
    }

    private void mostrarEstadisticas() {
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
        JOptionPane.showMessageDialog(this, ventana, "Estadísticas", JOptionPane.PLAIN_MESSAGE);
    }

    private void mostrarPerfil() {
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
        JOptionPane.showMessageDialog(this, perfil, "Mi perfil médico", JOptionPane.PLAIN_MESSAGE);
    }

    private void estiloBoton(JButton boton) {
        boton.setFont(new Font("SansSerif", Font.BOLD, 13));
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(220, 241, 251));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borde, 1),
                BorderFactory.createEmptyBorder(8, 11, 8, 11)));
    }

    private void datoPerfil(JPanel panel, String etiqueta, String valor) {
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
}
