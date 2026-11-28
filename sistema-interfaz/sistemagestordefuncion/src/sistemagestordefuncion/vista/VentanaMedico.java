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

public class VentanaMedico extends JFrame {

    private final Medico medico;
    private final GestorDefuncion gestor;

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
                "Registrar los datos del fallecido y emitir el certificado.", () -> new DialogoEmitir(this, medico, gestor).mostrar()));
        botones.add(crearBotonMenu("Mis certificados",
                "Buscar por DNI, ver los datos y exportar TXT.", () -> new DialogoCertificados(this, medico, gestor).mostrar()));
        botones.add(crearBotonMenu("Estadísticas",
                "Ver certificados por sitio de ocurrencia.", () -> new DialogoEstadisticas(this, medico, gestor).mostrar()));
        botones.add(crearBotonMenu("Mi perfil médico",
                "Consultar los datos del médico.", () -> new DialogoPerfil(this, medico, gestor).mostrar()));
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
}