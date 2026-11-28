
package Vista;
import Control.FabLab;
public class AsignarRecursos_IniciarCurso extends javax.swing.JFrame {
    private FabLab myFabLab;

    public AsignarRecursos_IniciarCurso(Menu myM) {
        initComponents();
        this.myFabLab = myM.getMyFabLab();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        cmbCursos = new javax.swing.JComboBox<>();
        btnValidar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtSalida = new javax.swing.JTextArea();
        cmbRecursos = new javax.swing.JComboBox<>();
        txtCantidadRecurso = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        btnIniciarCurso = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtSalida2 = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtSalida3 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setText("Curso:");

        cmbCursos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<SELECCIONE UN CURSO>" }));
        cmbCursos.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {
                cmbCursosPopupMenuWillBecomeVisible(evt);
            }
        });
        cmbCursos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cmbCursosMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cmbCursosMouseEntered(evt);
            }
        });
        cmbCursos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbCursosActionPerformed(evt);
            }
        });

        btnValidar.setText("Validar ");
        btnValidar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnValidarActionPerformed(evt);
            }
        });

        txtSalida.setEditable(false);
        txtSalida.setColumns(20);
        txtSalida.setRows(5);
        jScrollPane1.setViewportView(txtSalida);

        cmbRecursos.setEnabled(false);
        cmbRecursos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRecursosActionPerformed(evt);
            }
        });

        txtCantidadRecurso.setEnabled(false);
        txtCantidadRecurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCantidadRecursoActionPerformed(evt);
            }
        });

        btnAgregar.setText("Agregar");
        btnAgregar.setEnabled(false);
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnIniciarCurso.setText("INICIAR CURSO");
        btnIniciarCurso.setEnabled(false);
        btnIniciarCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarCursoActionPerformed(evt);
            }
        });

        txtSalida2.setEditable(false);
        txtSalida2.setColumns(20);
        txtSalida2.setRows(5);
        jScrollPane2.setViewportView(txtSalida2);

        txtSalida3.setEditable(false);
        txtSalida3.setColumns(20);
        txtSalida3.setRows(5);
        jScrollPane3.setViewportView(txtSalida3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnIniciarCurso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbCursos, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnValidar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 155, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cmbRecursos, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCantidadRecurso, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbCursos, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnValidar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbRecursos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantidadRecurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnIniciarCurso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbCursosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCursosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCursosActionPerformed

    private void btnValidarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValidarActionPerformed
        String CursoSeleccionado =  cmbCursos.getSelectedItem().toString();
        if (CursoSeleccionado.equals("<SELECCIONE UN CURSO>")) {
            this.txtSalida.setText("NO HA SELECCIONADO CURSO");
            return;
        }    

        if(!CursoSeleccionado.equals("<SELECCIONE UN CURSO>")){
          this.cmbRecursos.setEnabled(true);
          this.btnAgregar.setEnabled(true);
          this.btnIniciarCurso.setEnabled(true);
          this.txtCantidadRecurso.setEnabled(true);
          this.txtSalida.setText(this.myFabLab.buscarDatosC(CursoSeleccionado, "PROGRAMADO"));
        }
          this.ListarRecursos(CursoSeleccionado);
    }//GEN-LAST:event_btnValidarActionPerformed

    private void cmbRecursosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRecursosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbRecursosActionPerformed

    private void txtCantidadRecursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCantidadRecursoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCantidadRecursoActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        String RecursoSeleccionado = cmbRecursos.getSelectedItem().toString();
        String curso = this.cmbCursos.getSelectedItem().toString();
        if(RecursoSeleccionado.equals("<SELECCIONE UN RECURSO>")){
            this.txtSalida2.setText("NO HA SELECCIONADO UN RECURSO");
            return;
        }
        int CRecursos;       
        try {
            CRecursos = Integer.parseInt(txtCantidadRecurso.getText());
        } catch (NumberFormatException e) {
            txtSalida2.setText("INGRESE UNA CANTIDAD VALIDA");
            return;
        }
        if(CRecursos <= 0){
            this.txtSalida2.setText("CANTIDAD INVALIDA");
            return;
        }
        String resultado = this.myFabLab.AgregarRecurso(RecursoSeleccionado, CRecursos, curso);
        if (resultado.equals("NO HAY SUFICIENTES RECURSOS DISPONIBLES")){
            txtSalida2.setText(resultado);
            return;
        }
        txtSalida2.setText(resultado);
        this.ListarRecursos(cmbCursos.getSelectedItem().toString()); 
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnIniciarCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarCursoActionPerformed
        String CSeleccionado = cmbCursos.getSelectedItem().toString();
        String resultado = this.myFabLab.buscarDatosCF(CSeleccionado);
        txtSalida3.setText(resultado);
    }//GEN-LAST:event_btnIniciarCursoActionPerformed

    private void cmbCursosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmbCursosMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCursosMouseClicked

    private void cmbCursosMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmbCursosMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCursosMouseEntered

    private void cmbCursosPopupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {//GEN-FIRST:event_cmbCursosPopupMenuWillBecomeVisible
        // TODO add your handling code here:
        this.listarCursosP();
    }//GEN-LAST:event_cmbCursosPopupMenuWillBecomeVisible

  private void listarCursosP() {
    cmbCursos.removeAllItems();
    cmbCursos.addItem("<SELECCIONE UN CURSO>");

    for (String curso : this.myFabLab.listarCursosProgramados()) {
        cmbCursos.addItem(curso);
    }
}
  private void ListarRecursos(String RecC){
  cmbRecursos.removeAllItems();
      cmbRecursos.addItem("<SELECCIONE UN RECURSO>");
    for (String recurso : this.myFabLab.ListarRecursos(RecC)) {
        this.cmbRecursos.addItem(recurso);
    }
  
  }

  
  
  
  
  
  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnIniciarCurso;
    private javax.swing.JButton btnValidar;
    private javax.swing.JComboBox<String> cmbCursos;
    private javax.swing.JComboBox<String> cmbRecursos;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField txtCantidadRecurso;
    private javax.swing.JTextArea txtSalida;
    private javax.swing.JTextArea txtSalida2;
    private javax.swing.JTextArea txtSalida3;
    // End of variables declaration//GEN-END:variables
}
