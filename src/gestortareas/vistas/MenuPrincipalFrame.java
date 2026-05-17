
package gestortareas.vistas;

public class MenuPrincipalFrame extends javax.swing.JFrame {
    String nombreUsuario;
    int idUsuario;
    
     public MenuPrincipalFrame(String nombreUsuario, int idUsuario) {
        initComponents();
        this.nombreUsuario = nombreUsuario;
        this.idUsuario = idUsuario; // ← guardar id
        lblBienvenida.setText("Bienvenido, " + nombreUsuario + "!");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        btnVerTareas = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnPendientes = new javax.swing.JButton();
        btnCompletadas = new javax.swing.JButton();
        btnNuevaTarea = new javax.swing.JButton();
        lblBienvenida = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(271, 0, -1, -1));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnVerTareas.setBackground(new java.awt.Color(204, 204, 255));
        btnVerTareas.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnVerTareas.setText("Ver Tareas");
        btnVerTareas.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        btnVerTareas.addActionListener(this::btnVerTareasActionPerformed);
        jPanel1.add(btnVerTareas, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 110, 30));
        btnVerTareas.getAccessibleContext().setAccessibleName("btnVerTareas");

        btnBuscar.setBackground(new java.awt.Color(204, 204, 255));
        btnBuscar.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnBuscar.setText("Buscar");
        btnBuscar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);
        jPanel1.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 270, 110, 30));
        btnBuscar.getAccessibleContext().setAccessibleName("btnBuscar");

        btnPendientes.setBackground(new java.awt.Color(204, 204, 255));
        btnPendientes.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnPendientes.setText("Pendientes");
        btnPendientes.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        btnPendientes.addActionListener(this::btnPendientesActionPerformed);
        jPanel1.add(btnPendientes, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 230, 110, 30));
        btnPendientes.getAccessibleContext().setAccessibleName("btnPendientes");

        btnCompletadas.setBackground(new java.awt.Color(204, 204, 255));
        btnCompletadas.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnCompletadas.setText("Completadas");
        btnCompletadas.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        btnCompletadas.addActionListener(this::btnCompletadasActionPerformed);
        jPanel1.add(btnCompletadas, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 190, 110, 30));
        btnCompletadas.getAccessibleContext().setAccessibleName("btnCompletadas");

        btnNuevaTarea.setBackground(new java.awt.Color(204, 204, 255));
        btnNuevaTarea.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnNuevaTarea.setText("Nueva Tarea");
        btnNuevaTarea.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        btnNuevaTarea.addActionListener(this::btnNuevaTareaActionPerformed);
        jPanel1.add(btnNuevaTarea, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, 110, 30));
        btnNuevaTarea.getAccessibleContext().setAccessibleName("btnNuevaTarea");

        lblBienvenida.setBackground(new java.awt.Color(102, 153, 255));
        lblBienvenida.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        lblBienvenida.setText("¡Bienvenido!, [nombre]");
        jPanel1.add(lblBienvenida, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 50, 340, 30));
        lblBienvenida.getAccessibleContext().setAccessibleName("lblBienvenida");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/images/Fondo Menu.jpg"))); // NOI18N
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 570, 350));

        jButton1.setText("Cerrar Cesion");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 360, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 760, 440));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 210, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 230, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 210, 230));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevaTareaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaTareaActionPerformed
        new NuevaTareaFrame2(nombreUsuario, idUsuario).setVisible(true);
        dispose();
    }//GEN-LAST:event_btnNuevaTareaActionPerformed

    private void btnCompletadasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompletadasActionPerformed
        new TareasCompletadasFrame(nombreUsuario, idUsuario).setVisible(true); // ← pasar id
        dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnCompletadasActionPerformed

    private void btnPendientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPendientesActionPerformed
         new TareasPendientesFrame(nombreUsuario, idUsuario).setVisible(true); // ← pasar id
        dispose();      // TODO add your handling code here:
    }//GEN-LAST:event_btnPendientesActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        new BuscarTareaFrame(nombreUsuario, idUsuario).setVisible(true); // ← pasar id
        dispose();     // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnVerTareasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerTareasActionPerformed
        new VerTareasFrame(nombreUsuario, idUsuario).setVisible(true); // ← pasar id
        dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnVerTareasActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
 new LoginFrame().setVisible(true);
        dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuPrincipalFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new MenuPrincipalFrame("", 0).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCompletadas;
    private javax.swing.JButton btnNuevaTarea;
    private javax.swing.JButton btnPendientes;
    private javax.swing.JButton btnVerTareas;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel lblBienvenida;
    // End of variables declaration//GEN-END:variables
}
