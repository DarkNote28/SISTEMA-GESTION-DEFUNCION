package sistemagestordefuncion.vista;
import java.awt.*;
import java.time.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import sistemagestordefuncion.modelo.*;
import sistemagestordefuncion.controlador.GestorDefuncion;
public class VentanaMedico extends JFrame {
 private final Medico medico;
 private final CertificadoRepositorio repo=GestorDefuncion.getInstancia().getCertificados();
 private final Color azul=new Color(24,65,110);
 public VentanaMedico(Medico medico){
  this.medico=medico;
  setTitle("Gestión de defunciones - Panel del médico");setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  setSize(700,510);setLocationRelativeTo(null);
  JPanel raiz=new JPanel(new BorderLayout(14,14));raiz.setBorder(BorderFactory.createEmptyBorder(25,30,25,30));raiz.setBackground(new Color(246,249,253));setContentPane(raiz);
  JLabel titulo=new JLabel("GESTIÓN DE DEFUNCIONES",SwingConstants.CENTER);titulo.setFont(new Font("SansSerif",Font.BOLD,23));titulo.setForeground(azul);raiz.add(titulo,BorderLayout.NORTH);
  JPanel centro=new JPanel(new GridLayout(6,1,10,10));centro.setOpaque(false);
  JLabel nombre=new JLabel("Dr(a). "+medico.getNombres()+" "+medico.getApellidos()+"  |  "+medico.getEspecialidad(),SwingConstants.CENTER);centro.add(nombre);
  boton(centro,"Emitir certificado de defunción",()->emitir());
  boton(centro,"Listar mis certificados",()->listar());
  boton(centro,"Buscar certificado por DNI",()->buscar());
  boton(centro,"Ver mis datos",()->datos());
  boton(centro,"Cerrar sesión",()->{new VentanaPrincipal().setVisible(true);dispose();});
  raiz.add(centro,BorderLayout.CENTER);
 }
 private void boton(JPanel p,String texto,Runnable accion){JButton b=new JButton(texto);b.setFont(new Font("SansSerif",Font.PLAIN,15));b.setFocusPainted(false);b.addActionListener(e->accion.run());p.add(b);}
 private JTextField campo(JPanel panel,String etiqueta,String valor){JTextField t=new JTextField(valor,18);panel.add(new JLabel(etiqueta));panel.add(t);return t;}
 
private void emitir() {

    JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));

    JTextField dni = campo(panel,
            "DNI del fallecido:", "");

    JTextField nombres = campo(panel,
            "Nombres:", "");

    JTextField apellidos = campo(panel,
            "Apellidos:", "");

    JSpinner nacimiento = crearCalendario();
    panel.add(new JLabel("Fecha de nacimiento:"));
    panel.add(nacimiento);

    JSpinner fallecimiento = crearCalendario();
    panel.add(new JLabel("Fecha de fallecimiento:"));
    panel.add(fallecimiento);

    JTextField hora = campo(panel,
            "Hora deceso (HH:MM):", "");

    JTextField causa = campo(panel,
            "Causa de muerte:", "");

    while (true) {

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Emitir certificado",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (respuesta != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String d = dni.getText().trim();

            if (!d.matches("\\d{8}")) {
                throw new IllegalArgumentException(
                        "El DNI debe tener 8 dígitos.");
            }

            if (repo.existePorDni(d)) {
                throw new IllegalArgumentException(
                        "Ya existe un certificado para ese DNI.");
            }

            LocalDate fechaNac = convertirFecha(nacimiento);
            LocalDate fechaFall = convertirFecha(fallecimiento);

            if (fechaFall.isBefore(fechaNac)) {
                throw new IllegalArgumentException(
                        "La fecha de fallecimiento no puede "
                        + "ser anterior al nacimiento.");
            }

            if (fechaFall.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException(
                        "La fecha de fallecimiento no puede ser futura.");
            }

            if (causa.getText().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Ingrese la causa de muerte.");
            }

            Fallecido f = new Fallecido(
                    d,
                    nombres.getText(),
                    apellidos.getText(),
                    fechaNac,
                    fechaFall,
                    LocalTime.parse(hora.getText().trim())
            );

            CertificadoMedico certificado =
                    new CertificadoMedico(
                            repo.generarId(),
                            LocalDate.now(),
                            causa.getText(),
                            medico,
                            f
                    );

            repo.agregar(certificado);

            JOptionPane.showMessageDialog(this,
                    "Certificado emitido correctamente. N° "
                    + certificado.getIdCertificado());

            return;

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Revise los datos: " + ex.getMessage(),
                    "Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}



private JSpinner crearCalendario() {

    JSpinner calendario = new JSpinner(
            new SpinnerDateModel()
    );

    JSpinner.DateEditor editor =
            new JSpinner.DateEditor(
                    calendario, "dd/MM/yyyy"
            );

    calendario.setEditor(editor);

    return calendario;
}

private LocalDate convertirFecha(JSpinner calendario) {

    java.util.Date fecha =
            (java.util.Date) calendario.getValue();

    return fecha.toInstant()
            .atZone(java.time.ZoneId.systemDefault())
            .toLocalDate();
}


 private String detalle(CertificadoMedico c){Fallecido f=c.getFallecido();return "Certificado N° "+c.getIdCertificado()+"\nEmisión: "+c.getFechaEmision()+"\nCausa: "+c.getCausaMuerte()+"\nMédico: "+c.getMedico().getNombres()+" "+c.getMedico().getApellidos()+" (CMP "+c.getMedico().getColegiatura()+")\nDNI fallecido: "+f.getDni()+"\nNombre: "+f.getNombres()+" "+f.getApellidos()+"\nNacimiento: "+f.getFechaNacimiento()+"\nFallecimiento: "+f.getFechaFallecimiento()+"\nHora: "+f.getHoraDeceso();}
 private void listar(){
  java.util.ArrayList<CertificadoMedico> lista=repo.listarPorMedico(medico);
  if(lista.isEmpty()){JOptionPane.showMessageDialog(this,"Todavía no has emitido certificados.");return;}
  String[] columnas={"N°","DNI","Fallecido","Fecha fallecimiento","Causa"};DefaultTableModel m=new DefaultTableModel(columnas,0){public boolean isCellEditable(int r,int c){return false;}};
  for(CertificadoMedico c:lista)m.addRow(new Object[]{c.getIdCertificado(),c.getFallecido().getDni(),c.getFallecido().getNombres()+" "+c.getFallecido().getApellidos(),c.getFallecido().getFechaFallecimiento(),c.getCausaMuerte()});
  JTable tabla=new JTable(m);tabla.setAutoCreateRowSorter(true);tabla.setRowHeight(26);
  JButton detalle=new JButton("Ver certificado seleccionado");
  detalle.addActionListener(e->{int fila=tabla.getSelectedRow();if(fila<0){JOptionPane.showMessageDialog(this,"Selecciona una fila.");return;}int id=(Integer)m.getValueAt(tabla.convertRowIndexToModel(fila),0);for(CertificadoMedico c:lista)if(c.getIdCertificado()==id){JOptionPane.showMessageDialog(this,detalle(c));break;}});
  JPanel p=new JPanel(new BorderLayout(5,5));p.add(new JScrollPane(tabla),BorderLayout.CENTER);p.add(detalle,BorderLayout.SOUTH);p.setPreferredSize(new Dimension(750,330));JOptionPane.showMessageDialog(this,p,"Mis certificados",JOptionPane.PLAIN_MESSAGE);
 }
 private void buscar(){String dni=JOptionPane.showInputDialog(this,"DNI del fallecido (8 dígitos):");if(dni==null)return;dni=dni.trim();if(!dni.matches("\\d{8}")){JOptionPane.showMessageDialog(this,"El DNI debe tener 8 dígitos.");return;}CertificadoMedico c=repo.buscarPorDni(dni);JOptionPane.showMessageDialog(this,c==null?"No existe certificado para ese DNI.":detalle(c));}
 private void datos(){JOptionPane.showMessageDialog(this,"DNI: "+medico.getDni()+"\nNombres: "+medico.getNombres()+"\nApellidos: "+medico.getApellidos()+"\nColegiatura: "+medico.getColegiatura()+"\nEspecialidad: "+medico.getEspecialidad(),"Mis datos",JOptionPane.INFORMATION_MESSAGE);}
}
