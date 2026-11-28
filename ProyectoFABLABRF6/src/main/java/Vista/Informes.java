package Vista;
import Control.FabLab;
public class Informes extends javax.swing.JFrame {
    private FabLab myFabLab;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Informes.class.getName());
    public Informes(Menu myM) {
        initComponents();
        this.myFabLab = myM.getMyFabLab();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        cmbOpciones = new javax.swing.JComboBox<>();
        cmbAuxiliar = new javax.swing.JComboBox<>();
        btnInforme = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtSalida = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cmbOpciones.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>", "Informe de cursos", "Informe de inventario por espacio tecnologico", "Informe consolidado del FabLab" }));
        cmbOpciones.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {
                cmbOpcionesPopupMenuWillBecomeInvisible(evt);
            }
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {
                cmbOpcionesPopupMenuWillBecomeVisible(evt);
            }
        });
        cmbOpciones.addActionListener(this::cmbOpcionesActionPerformed);

        cmbAuxiliar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>" }));
        cmbAuxiliar.setEnabled(false);

        btnInforme.setText("Crear informe");
        btnInforme.addActionListener(this::btnInformeActionPerformed);

        txtSalida.setEditable(false);
        txtSalida.setColumns(20);
        txtSalida.setRows(5);
        jScrollPane1.setViewportView(txtSalida);

        jLabel1.setText("Informe: ");

        jLabel2.setText("Listado de opciones:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1)
                    .addComponent(btnInforme, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbAuxiliar, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbOpciones, 0, 560, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbOpciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbAuxiliar)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnInforme)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInformeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInformeActionPerformed
        String id = this.cmbAuxiliar.getSelectedItem().toString();        
        String validar = this.cmbOpciones.getSelectedItem().toString();
        if(validar.equals("Informe de cursos")){
            this.txtSalida.setText(this.myFabLab.buscarDatosG(id));
        }
        if(validar.equals("Informe de inventario por espacio tecnologico")){
            this.txtSalida.setText(this.myFabLab.informeInventario(id));
        }
        if(validar.equals("Informe consolidado del FabLab")){
            this.txtSalida.setText(this.myFabLab.informeConsolidados());
        }
    }//GEN-LAST:event_btnInformeActionPerformed

    private void cmbOpcionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbOpcionesActionPerformed
        
    }//GEN-LAST:event_cmbOpcionesActionPerformed

    private void cmbOpcionesPopupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {//GEN-FIRST:event_cmbOpcionesPopupMenuWillBecomeInvisible
        // TODO add your handling code here:
        String CursoSeleccionado = this.cmbOpciones.getSelectedItem().toString();
        if(CursoSeleccionado.equals("<NA>")){
            this.txtSalida.setText("Elija una opcion");
            return;
        }
        if(CursoSeleccionado.equals("Informe de cursos")){
            this.cmbAuxiliar.setEnabled(true);
            this.listarCursosP();
            return;
        }
        if(CursoSeleccionado.equals("Informe de inventario por espacio tecnologico")){
            this.cmbAuxiliar.setEnabled(true);
            this.ListarLaboratorios();
            return;
        }
        if(CursoSeleccionado.equals("Informe consolidado del FabLab")){
            this.cmbAuxiliar.setEnabled(false);
            return;
        }
        
    }//GEN-LAST:event_cmbOpcionesPopupMenuWillBecomeInvisible

    private void cmbOpcionesPopupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {//GEN-FIRST:event_cmbOpcionesPopupMenuWillBecomeVisible
        cmbAuxiliar.removeAllItems();
        cmbAuxiliar.addItem("<NA>");
    }//GEN-LAST:event_cmbOpcionesPopupMenuWillBecomeVisible

    private void listarCursosP() {
        cmbAuxiliar.removeAllItems();
        cmbAuxiliar.addItem("<NA>");
        for (String curso : this.myFabLab.listarCursosTotales()) {
            cmbAuxiliar.addItem(curso);
        }
    }
     private void ListarLaboratorios() {
        cmbAuxiliar.removeAllItems();
        cmbAuxiliar.addItem("<NA>");
        for (String laboratorio : this.myFabLab.listarLaboratoriosT()) {
            cmbAuxiliar.addItem(laboratorio);
        }
    }
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnInforme;
    private javax.swing.JComboBox<String> cmbAuxiliar;
    private javax.swing.JComboBox<String> cmbOpciones;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtSalida;
    // End of variables declaration//GEN-END:variables
}
