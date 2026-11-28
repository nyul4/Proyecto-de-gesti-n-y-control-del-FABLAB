package Vista;
import Control.FabLab;

public class RegistrarParticipante_Inscripcion extends javax.swing.JFrame {
    private FabLab myFabLab;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegistrarParticipante_Inscripcion.class.getName());

    public RegistrarParticipante_Inscripcion(Menu myM) {
        initComponents();
        this.myFabLab = myM.getMyFabLab();
        this.listarCursos();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPasswordField1 = new javax.swing.JPasswordField();
        jInternalFrame1 = new javax.swing.JInternalFrame();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNombrePart = new javax.swing.JTextField();
        txtId = new javax.swing.JTextField();
        txtTelefonoPart = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtCorreoPart = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cmbComunidad = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        cmbPoblacion = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtOrganizacion = new javax.swing.JTextField();
        btnValidar = new javax.swing.JButton();
        cmbCurso = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtSalida = new javax.swing.JTextArea();
        btnInscribirAlCurso = new javax.swing.JButton();

        jPasswordField1.setText("jPasswordField1");

        jInternalFrame1.setVisible(true);

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Nombre:");

        jLabel2.setText("Identificacion:");

        jLabel3.setText("Telefono:");

        txtNombrePart.setEnabled(false);

        txtId.addActionListener(this::txtIdActionPerformed);

        txtTelefonoPart.setEnabled(false);
        txtTelefonoPart.addActionListener(this::txtTelefonoPartActionPerformed);

        jLabel4.setText("Correo:");

        txtCorreoPart.setEnabled(false);
        txtCorreoPart.addActionListener(this::txtCorreoPartActionPerformed);

        jLabel5.setText("Comunidad perteneciente: ");
        jLabel5.setToolTipText("");

        cmbComunidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>", "Docente UFPS", "Estudiante UFPS" }));
        cmbComunidad.setEnabled(false);

        jLabel6.setText("Grupo poblacional: ");

        cmbPoblacion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "General", "Vulnerable", "Empresarial" }));
        cmbPoblacion.setEnabled(false);

        jLabel7.setText("Organizacion: ");

        txtOrganizacion.setEnabled(false);
        txtOrganizacion.addActionListener(this::txtOrganizacionActionPerformed);

        btnValidar.setText("Validar participante");
        btnValidar.addActionListener(this::btnValidarActionPerformed);

        cmbCurso.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>" }));
        cmbCurso.setEnabled(false);
        cmbCurso.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {
                cmbCursoPopupMenuWillBecomeVisible(evt);
            }
        });
        cmbCurso.addActionListener(this::cmbCursoActionPerformed);

        jLabel8.setText("Curso seleccionado: ");

        txtSalida.setEditable(false);
        txtSalida.setColumns(20);
        txtSalida.setRows(5);
        jScrollPane1.setViewportView(txtSalida);

        btnInscribirAlCurso.setText("Inscribir al curso seleccionado");
        btnInscribirAlCurso.setEnabled(false);
        btnInscribirAlCurso.addActionListener(this::btnInscribirAlCursoActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3))
                        .addGap(101, 101, 101)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTelefonoPart)
                            .addComponent(txtCorreoPart)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel7))
                        .addGap(74, 74, 74)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtOrganizacion)
                            .addComponent(txtNombrePart)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel8)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtId, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnValidar, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(cmbPoblacion, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbComunidad, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbCurso, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jScrollPane1)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnInscribirAlCurso)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnValidar)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(cmbPoblacion, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbComunidad)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtOrganizacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombrePart, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtTelefonoPart)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtCorreoPart, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnInscribirAlCurso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTelefonoPartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoPartActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoPartActionPerformed

    private void txtCorreoPartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCorreoPartActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCorreoPartActionPerformed

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void btnValidarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValidarActionPerformed
        // TODO add your handling code here:
        String id = this.txtId.getText().trim();
        if(id.isEmpty()){
            this.salidaSucia("INGRESE SU IDENTIFICACION");
            return;
        }
        if(this.myFabLab.validarId(id)){
            this.cmbCurso.setEnabled(true);
            this.salidaSucia("PARTICIPANTE ENCONTRADO");
            this.btnInscribirAlCurso.setEnabled(true);
            this.cmbPoblacion.setEnabled(false);
            this.cmbComunidad.setEnabled(false);
            this.txtOrganizacion.setEnabled(false);
            this.txtNombrePart.setEnabled(false);
            this.txtTelefonoPart.setEnabled(false);
            this.txtCorreoPart.setEnabled(false);
        } else {
            this.cmbCurso.setEnabled(true);
            this.cmbPoblacion.setEnabled(true);
            this.cmbComunidad.setEnabled(true);
            this.txtOrganizacion.setEnabled(true);
            this.txtNombrePart.setEnabled(true);
            this.txtTelefonoPart.setEnabled(true);
            this.txtCorreoPart.setEnabled(true);
            this.btnInscribirAlCurso.setEnabled(true);
            this.salidaSucia("PARTICIPANTE NO ENCONTRADO, POR FAVOR REGISTRESE ANTES DE CONTINUAR");
        }
        this.listarCursos();
    }//GEN-LAST:event_btnValidarActionPerformed

    private void btnInscribirAlCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInscribirAlCursoActionPerformed
        // TODO add your handling code here:
        String cursoSeleccionado = this.cmbCurso.getSelectedItem().toString();
        String poblacion = this.cmbPoblacion.getSelectedItem().toString();
        String comunidad = this.cmbComunidad.getSelectedItem().toString();
        String organizacion = this.txtOrganizacion.getText().trim();
        String nombre = this.txtNombrePart.getText().trim();
        String telefono = this.txtTelefonoPart.getText().trim();
        String correo = this.txtCorreoPart.getText().trim();
        String id = this.txtId.getText().trim();
        
        if (cursoSeleccionado.equals("<NA>")){
            this.salidaSucia("SELECCIONE EL CURSO PARA PODER REGISTRARSE");
            return;
        }
        boolean existe = this.myFabLab.validarId(id);
        if (!existe && (organizacion.isEmpty() || nombre.isEmpty() || telefono.isEmpty()
                || correo.isEmpty() || poblacion.equals("<NA>") || comunidad.equals("<NA>"))){
            this.salidaSucia("FALTAN DATOS POR LLENAR PARA REGISTRAR EL PARTICIPANTE");
            return;
        }
        this.salidaSucia(this.myFabLab.inscribirNuevoOExistente(cursoSeleccionado, id, poblacion,
                comunidad, organizacion, nombre, telefono, correo)[0]);
        if(this.myFabLab.inscribirNuevoOExistente(cursoSeleccionado, id, poblacion,
                comunidad, organizacion, nombre, telefono, correo)[1].equals("1")){
            this.cmbPoblacion.setEnabled(false);
            this.cmbComunidad.setEnabled(false);
            this.txtOrganizacion.setEnabled(false);
            this.txtNombrePart.setEnabled(false);
            this.txtTelefonoPart.setEnabled(false);
            this.txtCorreoPart.setEnabled(false);
            this.cmbPoblacion.setSelectedIndex(0);
            this.cmbComunidad.setSelectedIndex(0);
            this.txtOrganizacion.setText("");
            this.txtNombrePart.setText("");
            this.txtTelefonoPart.setText("");
            this.txtCorreoPart.setText("");
            this.txtId.setText("");
        }
        this.listarCursos();
    }//GEN-LAST:event_btnInscribirAlCursoActionPerformed

    private void txtOrganizacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtOrganizacionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtOrganizacionActionPerformed

    private void cmbCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCursoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCursoActionPerformed

    private void cmbCursoPopupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {//GEN-FIRST:event_cmbCursoPopupMenuWillBecomeVisible
        this.listarCursos();
    }//GEN-LAST:event_cmbCursoPopupMenuWillBecomeVisible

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
    
    private void listarCursos(){
        this.cmbCurso.removeAllItems();
        this.cmbCurso.addItem("<NA>");
        for (String curso : this.myFabLab.listarCursosActivosConCupo()){
            this.cmbCurso.addItem(curso);
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnInscribirAlCurso;
    private javax.swing.JButton btnValidar;
    private javax.swing.JComboBox<String> cmbComunidad;
    private javax.swing.JComboBox<String> cmbCurso;
    private javax.swing.JComboBox<String> cmbPoblacion;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtCorreoPart;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombrePart;
    private javax.swing.JTextField txtOrganizacion;
    private javax.swing.JTextArea txtSalida;
    private javax.swing.JTextField txtTelefonoPart;
    // End of variables declaration//GEN-END:variables
}
