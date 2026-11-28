
package Vista;
import Control.FabLab;
import java.util.ArrayList;

public class CerrarCurso extends javax.swing.JFrame {
        private FabLab myFabLab;
        private ArrayList<String[]> CRecursosTotales;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CerrarCurso.class.getName());

    public CerrarCurso(Menu myM) {
        initComponents();
        this.myFabLab=myM.getMyFabLab();
        this.CRecursosTotales = new ArrayList<>();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cmbCursos = new javax.swing.JComboBox<>();
        btnValidar = new javax.swing.JButton();
        cmbRecursos = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtSalida = new javax.swing.JTextArea();
        txtBestado = new javax.swing.JTextField();
        txtDañada = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtPerdida = new javax.swing.JTextField();
        btnDevolver = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtSalida2 = new javax.swing.JTextArea();
        btnCerrar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtSalida3 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Curso: ");

        cmbCursos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>" }));
        cmbCursos.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {
                cmbCursosPopupMenuWillBecomeVisible(evt);
            }
        });
        cmbCursos.addActionListener(this::cmbCursosActionPerformed);

        btnValidar.setText("Validar");
        btnValidar.addActionListener(this::btnValidarActionPerformed);

        cmbRecursos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<SELECCIONE UN RECURSO>" }));
        cmbRecursos.setEnabled(false);
        cmbRecursos.addActionListener(this::cmbRecursosActionPerformed);

        txtSalida.setEditable(false);
        txtSalida.setColumns(20);
        txtSalida.setRows(5);
        jScrollPane1.setViewportView(txtSalida);

        txtBestado.setEnabled(false);
        txtBestado.addActionListener(this::txtBestadoActionPerformed);

        txtDañada.setEnabled(false);

        jLabel2.setText("Cantidad buen estado:");

        jLabel3.setText("Cantidad Dañada:");

        jLabel4.setText("Cantidad Perdida");

        txtPerdida.setEnabled(false);
        txtPerdida.addActionListener(this::txtPerdidaActionPerformed);

        btnDevolver.setText("Devolver");
        btnDevolver.setEnabled(false);
        btnDevolver.addActionListener(this::btnDevolverActionPerformed);

        txtSalida2.setEditable(false);
        txtSalida2.setColumns(20);
        txtSalida2.setRows(1);
        jScrollPane2.setViewportView(txtSalida2);

        btnCerrar.setText("Entregar todos los recursos");
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);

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
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cmbRecursos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnDevolver, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtDañada)
                                    .addComponent(txtBestado)
                                    .addComponent(txtPerdida, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbCursos, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnValidar))
                            .addComponent(jScrollPane2))
                        .addContainerGap())))
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbCursos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnValidar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbRecursos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDevolver))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtBestado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtDañada)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtPerdida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCerrar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtPerdidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPerdidaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPerdidaActionPerformed

    private void cmbCursosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCursosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCursosActionPerformed

    private void cmbCursosPopupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {//GEN-FIRST:event_cmbCursosPopupMenuWillBecomeVisible
        this.listarCursosP();
    }//GEN-LAST:event_cmbCursosPopupMenuWillBecomeVisible

    private void cmbRecursosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRecursosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbRecursosActionPerformed

    private void btnValidarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValidarActionPerformed
        String CursoSeleccionado = this.cmbCursos.getSelectedItem().toString();
        if(CursoSeleccionado.equals("<NA>")){
            this.txtSalida.setText("INGRESE UN CURSO");
            return;
        }
        if(!CursoSeleccionado.equals("<NA>")){
            this.cmbRecursos.setEnabled(true);  
            this.btnDevolver.setEnabled(true);
            this.txtBestado.setEnabled(true);
            this.txtDañada.setEnabled(true);
            this.txtPerdida.setEnabled(true);
            this.txtSalida.setText(this.myFabLab.buscarDatosC(CursoSeleccionado, "EN_FORMACION"));
            this.cmbCursos.setEnabled(false);
       }
        this.ListarRecursos(CursoSeleccionado);
    }//GEN-LAST:event_btnValidarActionPerformed

    private void btnDevolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDevolverActionPerformed
        String recursoSeleccionado = this.cmbRecursos.getSelectedItem().toString();
        String curso = this.cmbCursos.getSelectedItem().toString();
        if(recursoSeleccionado.equals("<SELECCIONE UN RECURSO>")){
            this.txtSalida2.setText("NO HA SELECCIONADO UN RECURSO");
            return;
        }  
        String [] Recursos = new String [3];
        Recursos[0] = this.txtBestado.getText();
        Recursos[1] = this.txtDañada.getText();
        Recursos[2] = this.txtPerdida.getText();
        for (String CRecurso : Recursos) {
            int rr = 0;
            try {
                rr = Integer.parseInt(CRecurso);
            }catch (NumberFormatException e) {
                this.txtSalida2.setText("INGRESE UNA CANTIDAD VALIDA");
                return;
            }
        }
        if(!this.myFabLab.sumaCantidades(Recursos, recursoSeleccionado, curso)){
            this.txtSalida2.setText("LA SUMA DE LOS VALORES NO CONCUERDA CON LA CANTIDAD ENTREGADA DE ESTE RECURSO");
            return;
        }
        CRecursosTotales.add(new String[]{recursoSeleccionado, Recursos[0], Recursos[1], Recursos[2]});
        this.txtSalida2.setText("RECURSO AÑADIDO A LA COLA");
        this.cmbRecursos.removeItemAt(this.cmbRecursos.getSelectedIndex());
        this.cmbRecursos.setSelectedIndex(0);
        this.txtBestado.setText("");
        this.txtDañada.setText("");
        this.txtPerdida.setText("");
    }//GEN-LAST:event_btnDevolverActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        String curso = this.cmbCursos.getSelectedItem().toString();
        if (this.CRecursosTotales.isEmpty()) {
            this.txtSalida2.setText("NO HAY RECURSOS EN LA COLA");
            return;
        }
        String cad = "CIERRE DEL CURSO " + curso.split(" - ")[0] + "\n";
        double total = 0;
        for (int i = 0; i < this.CRecursosTotales.size(); i++){
            String[] rec = CRecursosTotales.get(i);
            int b = Integer.parseInt(rec[1]);
            int d = Integer.parseInt(rec[2]);
            int p = Integer.parseInt(rec[3]);
            cad += this.myFabLab.restarRecurso(rec[0], curso, b, d, p) + "\n";
            total += this.myFabLab.costoAfectacion(rec[0], d, p);
        }
        cad += "VALOR TOTAL AFECTACIÓN: $" + Math.round(total) + "\n" + "Curso: EN CERTIFICICACION" + "\n" + "Laboratorio: DISPONIBLE";
        this.txtSalida3.setText(cad);
        this.CRecursosTotales.clear();
        this.cmbCursos.setEnabled(true);
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void txtBestadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBestadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBestadoActionPerformed

    private void salidaLimpia(String str){
        this.txtSalida.setText(str);
    }
    
    private void salidaSucia(String str){
        String stri = "";
        if (this.txtSalida.getText().isEmpty()){
            stri = this.txtSalida.getText() + "[-]------------------------------------------------------[+]\n" + str;
        } else {
            stri = this.txtSalida.getText() + "\n" + "[-]------------------------------------------------------[+]\n" + str;
        }
        this.txtSalida.setText(stri);
    }
    
    private void listarCursosP() {
        cmbCursos.removeAllItems();
        cmbCursos.addItem("<NA>");
        for (String curso : this.myFabLab.listarCursosIniciados()) {
            cmbCursos.addItem(curso);
        }
    }
    
      private void ListarRecursos(String id){
        cmbRecursos.removeAllItems();
        cmbRecursos.addItem("<SELECCIONE UN RECURSO>");
        for (String recurso : this.myFabLab.listarRecursosCurso(id)) {
            this.cmbRecursos.addItem(recurso);
        } 
    }
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnDevolver;
    private javax.swing.JButton btnValidar;
    private javax.swing.JComboBox<String> cmbCursos;
    private javax.swing.JComboBox<String> cmbRecursos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField txtBestado;
    private javax.swing.JTextField txtDañada;
    private javax.swing.JTextField txtPerdida;
    private javax.swing.JTextArea txtSalida;
    private javax.swing.JTextArea txtSalida2;
    private javax.swing.JTextArea txtSalida3;
    // End of variables declaration//GEN-END:variables
}
