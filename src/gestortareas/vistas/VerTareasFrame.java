
package gestortareas.vistas;
import javax.swing.JOptionPane;
import Conexion.Conexiobase;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class VerTareasFrame extends javax.swing.JFrame {
   
    private String nombreUsuario;
    private int idUsuario; // ← agregar id
 
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VerTareasFrame.class.getName());
    
    public VerTareasFrame(String nombreUsuario, int idUsuario) {
    initComponents();
    this.nombreUsuario = nombreUsuario;
        this.idUsuario = idUsuario; // ← guardar id
        cargarTareas(); // ← cargar tareas del usuario
    }
    private void cargarTareas() {
        try {
            Conexiobase objetoConexion = new Conexiobase();
            Connection conexion = objetoConexion.establecerConexion();
 
            DefaultTableModel modelo = new DefaultTableModel() {
                public boolean isCellEditable(int r, int c) { return false; }
            };
            modelo.addColumn("ID");
            modelo.addColumn("Título");
            modelo.addColumn("Descripción");
            modelo.addColumn("Prioridad");
            modelo.addColumn("Estado");
            jtablatareas.setModel(modelo);
 
            // ← Filtrar solo las tareas del usuario logueado
            String consulta = "SELECT * FROM tareas WHERE usuario_id = ?";
            PreparedStatement ps = conexion.prepareStatement(consulta);
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
 
            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id");
                fila[1] = rs.getString("titulo");
                fila[2] = rs.getString("descripcion");
                fila[3] = rs.getString("prioridad");
                fila[4] = rs.getString("estado");
                modelo.addRow(fila);
            }
 
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }
    
    
    /**
   
     */
 
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtablatareas = new javax.swing.JTable();
        btnEditar = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        btnCompletar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 255));

        jLabel1.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 12)); // NOI18N
        jLabel1.setText("Todas las Tareas");

        jButton1.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 12)); // NOI18N
        jButton1.setText("Volver");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jtablatareas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "#", "Titulo", "Descripcion", "Propiedad", "Estado"
            }
        ));
        jScrollPane1.setViewportView(jtablatareas);
        jtablatareas.getAccessibleContext().setAccessibleName("jtablatareas");

        btnEditar.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 12)); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        jButton3.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 12)); // NOI18N
        jButton3.setText("Eliminar");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        btnCompletar.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 12)); // NOI18N
        btnCompletar.setText("Completar");
        btnCompletar.addActionListener(this::btnCompletarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCompletar)
                        .addGap(10, 10, 10)
                        .addComponent(jButton1))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 736, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 390, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditar)
                    .addComponent(jButton3)
                    .addComponent(jButton1)
                    .addComponent(btnCompletar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.getAccessibleContext().setAccessibleName("lblTitulo");
        jButton1.getAccessibleContext().setAccessibleName("btnVolver");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
int fila = jtablatareas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una tarea para editar.");
            return;
        }
        int id = (int) jtablatareas.getValueAt(fila, 0);
        new EditarTareaFrame(id, nombreUsuario, idUsuario).setVisible(true); // ← pasar id
        dispose();
       // TODO add your handling code here:
    }//GEN-LAST:event_btnEditarActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
int fila = jtablatareas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una tarea para eliminar.");
            return;
        }
        int id = (int) jtablatareas.getValueAt(fila, 0);
        String titulo = (String) jtablatareas.getValueAt(fila, 1);
        new EliminarTareaFrame(id, titulo, nombreUsuario, idUsuario).setVisible(true); // ← pasar id
        dispose();   // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    new MenuPrincipalFrame(nombreUsuario, idUsuario).setVisible(true); // ← pasar id
    dispose();     // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnCompletarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompletarActionPerformed
int fila = jtablatareas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una tarea para completar.");
            return;
        }
 
        String estado = (String) jtablatareas.getValueAt(fila, 4);
        if ("Completa".equals(estado) || "Completada".equals(estado)) {
            JOptionPane.showMessageDialog(this, "Esta tarea ya está completada.");
            return;
        }
 
        int id = (int) jtablatareas.getValueAt(fila, 0);
 
        try {
            Conexiobase objetoConexion = new Conexiobase();
            Connection conexion = objetoConexion.establecerConexion();
            String consulta = "UPDATE tareas SET estado=? WHERE id=?";
            PreparedStatement ps = conexion.prepareStatement(consulta);
            ps.setString(1, "Completa");
            ps.setInt(2, id);
            ps.execute();
 
            // Actualizar visualmente la tabla
            jtablatareas.setValueAt("Completa", fila, 4);
            JOptionPane.showMessageDialog(this, "¡Tarea marcada como completada!");
 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.toString());
        }
    }//GEN-LAST:event_btnCompletarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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
        java.awt.EventQueue.invokeLater(() -> new VerTareasFrame("", 0).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCompletar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jtablatareas;
    // End of variables declaration//GEN-END:variables
}
