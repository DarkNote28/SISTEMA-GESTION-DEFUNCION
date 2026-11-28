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

public class DialogoEmitir {

    private final JFrame padre;
    private final Medico medico;
    private final GestorDefuncion gestor;

    public DialogoEmitir(JFrame padre, Medico medico, GestorDefuncion gestor) {
        this.padre = padre;
        this.medico = medico;
        this.gestor = gestor;
    }

    private void aviso(String mensaje) {
        EstiloMedico.aviso(padre, mensaje);
    }

    public void mostrar() {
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
                int op = JOptionPane.showOptionDialog(padre, datos,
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
                int op = JOptionPane.showOptionDialog(padre, lugar,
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

        int op = JOptionPane.showOptionDialog(padre, panel,
                "Ventana 3/3 - Revisar y emitir", JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE, null,
                new String[]{"Emitir certificado", "Anterior", "Cancelar"}, "Emitir certificado");
        if (op == 0) {
            CertificadoMedico c = gestor.emitirCertificado(medico, f, causa);
            JOptionPane.showMessageDialog(padre,
                    "Certificado emitido correctamente. N° " + c.getIdCertificado());
            return 0;
        }
        if (op == 1) {
            return 1;
        }
        return 2;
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

    private JTextField campo(JPanel panel, String etiqueta) {
        JTextField texto = new JTextField(22);
        texto.setFont(new Font("SansSerif", Font.PLAIN, 15));
        texto.setPreferredSize(new Dimension(220, 32));
        agregarFila(panel, etiqueta, texto);
        return texto;
    }
}