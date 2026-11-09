package sistemagestordefuncion.vista;

public class VentanaRegistro extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaRegistro.class.getName());

    /**
     * Creates new form VentanaRegistrar
     */
    public VentanaRegistro() {
        initComponents();
        agregarPlaceholder(textDNI, "8 digitos");
        agregarPlaceholder(txtColegiatura, " 6 digitos");
        btnRegistrar.addActionListener(e -> registrarMedico());
        // Botón de navegación añadido fuera del código generado por NetBeans.
        javax.swing.JButton volver = new javax.swing.JButton("Volver al menú principal");
        volver.addActionListener(e -> {
            new VentanaPrincipal().setVisible(true);
            dispose();
        });
        javax.swing.JPanel contenidoOriginal = new javax.swing.JPanel(new java.awt.BorderLayout());
        java.awt.Container original = getContentPane();
        setContentPane(contenidoOriginal);
        contenidoOriginal.add(original, java.awt.BorderLayout.CENTER);
        javax.swing.JPanel pie = new javax.swing.JPanel();
        pie.add(volver);
        contenidoOriginal.add(pie, java.awt.BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
    }

    private void agregarPlaceholder(
            javax.swing.JTextField campo, String texto) {

        campo.setText("");

        campo.setForeground(java.awt.Color.GRAY);
        campo.setText(texto);

        campo.addFocusListener(
                new java.awt.event.FocusAdapter() {

            @Override
            public void focusGained(
                    java.awt.event.FocusEvent evt) {

                if (campo.getText().equals(texto)) {
                    campo.setText("");
                    campo.setForeground(
                            java.awt.Color.BLACK);
                }
            }

            @Override
            public void focusLost(
                    java.awt.event.FocusEvent evt) {

                if (campo.getText().isEmpty()) {
                    campo.setForeground(
                            java.awt.Color.GRAY);
                    campo.setText(texto);
                }
            }
        }
        );
    }

    @SuppressWarnings("unchecked")
    private void registrarMedico() {
        try {
            // Registrar los datos del médico.
            sistemagestordefuncion.controlador.GestorDefuncion
                    .getInstancia().registrar(
                            txtCorreoElectronico.getText(),
                            new String(passRegistrar.getPassword()),
                            textDNI.getText(),
                            txtNombres.getText(),
                            txtApellidos.getText(),
                            txtColegiatura.getText(),
                            cmbEspecialidad.getSelectedItem().toString()
                    );

            // Mostrar mensaje de registro exitoso.
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Usuario registrado correctamente.",
                    "Registro exitoso",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE
            );

            // Permanecer en esta ventana.
            // El usuario decide cuándo volver al menú.
        } catch (IllegalArgumentException ex) {

            // Mostrar aviso si los datos no son válidos.
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validación",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void passRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        passRegistrar = new javax.swing.JPasswordField();
        txtCorreoElectronico = new javax.swing.JTextField();
        txtNombres = new javax.swing.JTextField();
        txtApellidos = new javax.swing.JTextField();
        lblRegistrarUsuario = new javax.swing.JLabel();
        lblCorreoElectronico = new javax.swing.JLabel();
        lblContraseña = new javax.swing.JLabel();
        lblNombres = new javax.swing.JLabel();
        lblApellidos = new javax.swing.JLabel();
        textDNI = new javax.swing.JTextField();
        lblDNI = new javax.swing.JLabel();
        lblEspecialidad = new javax.swing.JLabel();
        txtColegiatura = new javax.swing.JTextField();
        lblColegiatura = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        cmbEspecialidad = new javax.swing.JComboBox<>();

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Registrar Usuario ");

        txtCorreoElectronico.setText("@gmail.com");

        lblRegistrarUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblRegistrarUsuario.setText("REGISTRAR USUARIO ");

        lblCorreoElectronico.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCorreoElectronico.setText("Correo electrónico:");

        lblContraseña.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblContraseña.setText("Contraseña: ");

        lblNombres.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombres.setText("Nombres:");

        lblApellidos.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblApellidos.setText("Apellidos:");

        textDNI.setText("8 dígitos");

        lblDNI.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblDNI.setText("DNI:");

        lblEspecialidad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEspecialidad.setText("Especialidad:");

        txtColegiatura.setText("6 dígitos");

        lblColegiatura.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblColegiatura.setText("Colegiatura:");

        btnRegistrar.setText("Registrar");

        cmbEspecialidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Medicina Legal y Forense", "Anatomía Patológica", "Patología Forense", "Antropología Forense", "Odontología Forense", "Psiquiatría Forense", "Toxicología Forense" }));
        cmbEspecialidad.addActionListener(this::cmbEspecialidadActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(lblRegistrarUsuario)
                .addGap(0, 92, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(120, 120, 120)
                        .addComponent(btnRegistrar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(passRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblColegiatura)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtColegiatura, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lblCorreoElectronico)
                                        .addComponent(lblNombres)
                                        .addComponent(lblContraseña)
                                        .addComponent(lblApellidos)
                                        .addComponent(lblDNI)
                                        .addComponent(lblEspecialidad))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(16, 16, 16)
                                            .addComponent(txtCorreoElectronico, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txtNombres, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE)
                                                .addComponent(txtApellidos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE)
                                                .addComponent(textDNI, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE)
                                                .addComponent(cmbEspecialidad, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblRegistrarUsuario)
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCorreoElectronico, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCorreoElectronico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblContraseña)
                    .addComponent(passRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNombres))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblApellidos))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEspecialidad)
                    .addComponent(cmbEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDNI))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtColegiatura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblColegiatura))
                .addGap(18, 18, 18)
                .addComponent(btnRegistrar)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbEspecialidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEspecialidadActionPerformed


    }//GEN-LAST:event_cmbEspecialidadActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaRegistro().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cmbEspecialidad;
    private javax.swing.JList<String> jList1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblColegiatura;
    private javax.swing.JLabel lblContraseña;
    private javax.swing.JLabel lblCorreoElectronico;
    private javax.swing.JLabel lblDNI;
    private javax.swing.JLabel lblEspecialidad;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblRegistrarUsuario;
    private javax.swing.JPasswordField passRegistrar;
    private javax.swing.JTextField textDNI;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtColegiatura;
    private javax.swing.JTextField txtCorreoElectronico;
    private javax.swing.JTextField txtNombres;
    // End of variables declaration//GEN-END:variables

}
