package Vista;
import Control.FabLab;

public class Menu extends javax.swing.JFrame {
    private FabLab myFabLab;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Menu.class.getName());

    public Menu() {
        this.myFabLab = new FabLab();
        initComponents();
        
    }
    public FabLab getMyFabLab() {
        return this.myFabLab;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        ConsultarInvetarioBtn = new javax.swing.JButton();
        RegistrarCursoBtn = new javax.swing.JButton();
        GenerarConciliacionBtn = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtInventario = new javax.swing.JTextArea();
        btnRegistrarCurso = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnInformes = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        ConsultarInvetarioBtn.setText("Asignar Recursos");
        ConsultarInvetarioBtn.addActionListener(this::ConsultarInvetarioBtnActionPerformed);

        RegistrarCursoBtn.setText("Registrarse a un curso");
        RegistrarCursoBtn.addActionListener(this::RegistrarCursoBtnActionPerformed);

        GenerarConciliacionBtn.setText("Entregar recursos");
        GenerarConciliacionBtn.addActionListener(this::GenerarConciliacionBtnActionPerformed);

        txtInventario.setEditable(false);
        txtInventario.setColumns(20);
        txtInventario.setRows(5);
        jScrollPane3.setViewportView(txtInventario);

        btnRegistrarCurso.setText("Registrar nuevo curso");
        btnRegistrarCurso.addActionListener(this::btnRegistrarCursoActionPerformed);

        jButton1.setText("Certificar y cerrar curso");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        btnInformes.setText("Consultar informes");
        btnInformes.addActionListener(this::btnInformesActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 581, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnInformes, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(RegistrarCursoBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ConsultarInvetarioBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(GenerarConciliacionBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRegistrarCurso, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnRegistrarCurso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(RegistrarCursoBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ConsultarInvetarioBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(GenerarConciliacionBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnInformes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarCursoActionPerformed
        // TODO add your handling code here:
        RegistrarCurso myRegistroCurso = new RegistrarCurso(this);
        myRegistroCurso.setVisible(true);
    }//GEN-LAST:event_btnRegistrarCursoActionPerformed

    private void RegistrarCursoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegistrarCursoBtnActionPerformed
        RegistrarParticipante_Inscripcion myRegistroParticipante = new RegistrarParticipante_Inscripcion(this);
        myRegistroParticipante.setVisible(true);
    }//GEN-LAST:event_RegistrarCursoBtnActionPerformed

    private void ConsultarInvetarioBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConsultarInvetarioBtnActionPerformed
        AsignarRecursos_IniciarCurso myAsignarRecurso = new AsignarRecursos_IniciarCurso(this);
        myAsignarRecurso.setVisible(true);    }//GEN-LAST:event_ConsultarInvetarioBtnActionPerformed

    private void GenerarConciliacionBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GenerarConciliacionBtnActionPerformed
        CerrarCurso myCerrarCurso = new CerrarCurso(this);
        myCerrarCurso.setVisible(true);
    }//GEN-LAST:event_GenerarConciliacionBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Certificacion myCertificacion = new Certificacion(this);
        myCertificacion.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnInformesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInformesActionPerformed
        Informes myInformes = new Informes(this);
        myInformes.setVisible(true);
    }//GEN-LAST:event_btnInformesActionPerformed

    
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
        java.awt.EventQueue.invokeLater(() -> new Menu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ConsultarInvetarioBtn;
    private javax.swing.JButton GenerarConciliacionBtn;
    private javax.swing.JButton RegistrarCursoBtn;
    private javax.swing.JButton btnInformes;
    private javax.swing.JButton btnRegistrarCurso;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea txtInventario;
    // End of variables declaration//GEN-END:variables
}
