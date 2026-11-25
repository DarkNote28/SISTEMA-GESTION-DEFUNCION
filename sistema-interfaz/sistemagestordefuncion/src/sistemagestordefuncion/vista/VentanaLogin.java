package sistemagestordefuncion.vista;

import sistemagestordefuncion.controlador.GestorDefuncion;

public class VentanaLogin extends javax.swing.JFrame {

    private final GestorDefuncion gestor;

    public VentanaLogin(GestorDefuncion gestor) {
        this.gestor = gestor;
        initComponents();
        getContentPane().setBackground(new java.awt.Color(238, 249, 254));
        for (java.awt.Component componente : getContentPane().getComponents()) {
            if (componente instanceof javax.swing.JLabel) {
                componente.setForeground(new java.awt.Color(23, 61, 82));
            }
            if (componente instanceof javax.swing.JButton) {
                javax.swing.JButton boton = (javax.swing.JButton) componente;
                boton.setBackground(new java.awt.Color(190, 235, 250));
                boton.setForeground(new java.awt.Color(23, 61, 82));
                boton.setFocusPainted(false);
            }
        }

        setLocationRelativeTo(null);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblIniciarSesion = new javax.swing.JLabel();
        lblCorreoEkectronico = new javax.swing.JLabel();
        txtCorreoElectronico = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        passIniciarSesion = new javax.swing.JPasswordField();
        btnIniciarUsuario = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Iniciar Sesión ");

        lblIniciarSesion.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblIniciarSesion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblIniciarSesion.setText("INICIAR SESIÓN");
        lblIniciarSesion.setToolTipText("");

        lblCorreoEkectronico.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCorreoEkectronico.setText("Correo electrónico: ");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Contraseña:");

        btnIniciarUsuario.setText("Iniciar Sesión");
        btnIniciarUsuario.addActionListener(this::btnIniciarUsuarioActionPerformed);

        btnVolver.setText("Volver Atrás");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblCorreoEkectronico)
                                .addComponent(jLabel1))
                            .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtCorreoElectronico)
                                    .addComponent(passIniciarSesion, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(btnIniciarUsuario))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(82, 82, 82)
                        .addComponent(lblIniciarSesion)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblIniciarSesion)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCorreoEkectronico)
                    .addComponent(txtCorreoElectronico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(passIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnIniciarUsuario)
                    .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIniciarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarUsuarioActionPerformed
        String correo = txtCorreoElectronico.getText().trim();

        String contraseña = new String(
                passIniciarSesion.getPassword()
        );

        if (correo.isEmpty() || contraseña.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Complete todos los campos."
            );
            return;
        }

        sistemagestordefuncion.modelo.Usuario usuario =
                gestor.autenticar(correo, contraseña);

        if (usuario == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Correo o contraseña incorrectos."
            );
            return;
        }

        new VentanaMedico(usuario.getMedico(), gestor).setVisible(true);

        this.dispose();
    }//GEN-LAST:event_btnIniciarUsuarioActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        // TODO add your handling code here:
        new VentanaPrincipal(gestor).setVisible(true);

        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIniciarUsuario;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblCorreoEkectronico;
    private javax.swing.JLabel lblIniciarSesion;
    private javax.swing.JPasswordField passIniciarSesion;
    private javax.swing.JTextField txtCorreoElectronico;
    // End of variables declaration//GEN-END:variables
}
