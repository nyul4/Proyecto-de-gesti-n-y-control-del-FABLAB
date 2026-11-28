
package Vista;
import Control.FabLab;
import java.util.ArrayList;

public class Certificacion extends javax.swing.JFrame {
    private FabLab myFabLab;
    private ArrayList<String[]> InformacionPart;
    private ArrayList<String> listaCertificados;
    private ArrayList<String[]> notaPart;
    private String[] datos;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Certificacion.class.getName());

    public Certificacion(Menu myM) {
        initComponents();
        this.myFabLab=myM.getMyFabLab();
        this.InformacionPart = new ArrayList<>();
        this.listaCertificados  = new ArrayList<>();
        this.notaPart = new ArrayList<>();
        this.datos = new String[5];
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmbCurso = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        btnValidar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtSalida = new javax.swing.JTextArea();
        cmbParticipante = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtNota = new javax.swing.JTextField();
        txtPorcentaje = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnCertificar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtSalida2 = new javax.swing.JTextArea();
        btnCerrar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtSalida3 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cmbCurso.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>" }));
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

        jLabel1.setText("Curso:");

        btnValidar.setText("Validar");
        btnValidar.addActionListener(this::btnValidarActionPerformed);

        txtSalida.setEditable(false);
        txtSalida.setColumns(20);
        txtSalida.setRows(5);
        jScrollPane1.setViewportView(txtSalida);

        cmbParticipante.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>" }));
        cmbParticipante.setEnabled(false);
        cmbParticipante.addActionListener(this::cmbParticipanteActionPerformed);

        jLabel2.setText("Participante:");

        txtNota.setEnabled(false);

        txtPorcentaje.setEnabled(false);

        jLabel3.setText("Nota final:");

        jLabel4.setText("Porcentaje asistencia:");

        jLabel5.setText("%");

        btnCertificar.setText("Certificar");
        btnCertificar.setEnabled(false);
        btnCertificar.addActionListener(this::btnCertificarActionPerformed);

        txtSalida2.setEditable(false);
        txtSalida2.setColumns(20);
        txtSalida2.setRows(1);
        jScrollPane2.setViewportView(txtSalida2);

        btnCerrar.setText("Cerrar curso");
        btnCerrar.setEnabled(false);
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
                    .addComponent(jScrollPane3)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(cmbCurso, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnValidar, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 84, Short.MAX_VALUE)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(layout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(cmbParticipante, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txtNota, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(86, 86, 86))))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtPorcentaje, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(btnCertificar)
                                    .addComponent(btnCerrar))
                                .addGap(0, 205, Short.MAX_VALUE)))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(btnValidar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbParticipante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPorcentaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCertificar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCerrar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 209, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCursoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCursoActionPerformed

    private void cmbCursoPopupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {//GEN-FIRST:event_cmbCursoPopupMenuWillBecomeVisible
        // TODO add your handling code here:
        this.Listarcurso();
    }//GEN-LAST:event_cmbCursoPopupMenuWillBecomeVisible

    private void btnValidarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValidarActionPerformed
        String CursoSeleccionado = this.cmbCurso.getSelectedItem().toString();
        if(CursoSeleccionado.equals("<NA>")){
            this.txtSalida.setText("INGRESE UN CURSO");
            return;
        }
        this.txtSalida.setText(this.myFabLab.buscarDatosC(CursoSeleccionado, "EN CERTIFICACION"));
        this.cmbCurso.setEnabled(false);
        this.listarPart();
        this.txtNota.setEnabled(true);
        this.txtPorcentaje.setEnabled(true);
        this.btnCertificar.setEnabled(true);
        this.cmbParticipante.setEnabled(true);
        this.btnValidar.setEnabled(false);
        this.txtSalida2.setText("");
        this.txtSalida3.setText("");
    }//GEN-LAST:event_btnValidarActionPerformed

    private void btnCertificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCertificarActionPerformed
        String participante = this.cmbParticipante.getSelectedItem().toString();
        String curso = this.cmbCurso.getSelectedItem().toString();
        if(participante.equals("<NA>")){
            this.txtSalida2.setText("SELECCIONE UN PARTICIPANTE");
            return;
        }
        String [] datosPart = new String [2];
        datosPart[0] = this.txtNota.getText();
        datosPart[1] = this.txtPorcentaje.getText();
        for (String Datos : datosPart) {
            double rr = 0;
            try {
                rr = Double.parseDouble(Datos);
            }catch (NumberFormatException e) {
                this.txtSalida2.setText("INGRESE UNA CANTIDAD VALIDA");
                return;
            }
        }
        if(Double.parseDouble(datosPart[0]) > 5 || Double.parseDouble(datosPart[0]) < 0 || Double.parseDouble(datosPart[1]) > 100 || Double.parseDouble(datosPart[1]) < 0){
            this.txtSalida2.setText("INGRESE UNA CANTIDAD VALIDA");
            return;
        }
        this.InformacionPart.add(new String[]{participante, datosPart[0], datosPart[1]});
        this.txtSalida2.setText("PARTICIPANTE AÑADIDO A LA LISTA");
        this.cmbParticipante.removeItemAt(this.cmbParticipante.getSelectedIndex());
        this.cmbParticipante.setSelectedIndex(0);
        this.txtNota.setText("");
        this.txtPorcentaje.setText("");
        this.notaPart.add(new String[]{participante, datosPart[0], datosPart[1]});
        listaCertificados.add(this.participanteCertificado(participante, Double.parseDouble(datosPart[0]), Double.parseDouble(datosPart[1])));
        if(this.cmbParticipante.getItemCount() == 1){
            this.btnCerrar.setEnabled(true);
        }      
    }//GEN-LAST:event_btnCertificarActionPerformed

    private void cmbParticipanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbParticipanteActionPerformed

    }//GEN-LAST:event_cmbParticipanteActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        String curso = this.cmbCurso.getSelectedItem().toString();
        this.txtSalida2.setText("");
        datos = this.myFabLab.inscribirCertificados(listaCertificados, curso, notaPart);
        this.txtSalida3.setText("CURSO : " + datos[0] + "\n" +
                listarCertificados() + "\n" +
                "Inscritos: " + datos[1] + " | Certificados: " + datos[2] + " | No certificados: " + datos[3] + "\n" +
                "Porcentaje certificados: " + datos[4]);
        this.cmbCurso.setEnabled(true);
        this.txtNota.setEnabled(false);
        this.txtPorcentaje.setEnabled(false);
        this.btnCertificar.setEnabled(false);
        this.cmbParticipante.setEnabled(false);
        this.btnValidar.setEnabled(true);
        this.btnCerrar.setEnabled(false);
        this.txtSalida.setText("");
        this.Listarcurso();
        this.cmbCurso.setSelectedIndex(0);
    }//GEN-LAST:event_btnCerrarActionPerformed
    private void Listarcurso(){
        cmbCurso.removeAllItems();
        cmbCurso.addItem("<NA>");
        for (String curso : this.myFabLab.listarCursosCertifi()) {
            cmbCurso.addItem(curso);
        }
    }
    
    private void listarPart(){
        this.cmbParticipante.removeAllItems();
        this.cmbParticipante.addItem("<NA>");
        String idCurso = this.cmbCurso.getSelectedItem().toString();
        for (String participante : this.myFabLab.buscarParticipanteCurso(idCurso)){
            this.cmbParticipante.addItem(participante);
        }
    }
    private String listarCertificados(){
        String cad = "";
        for (String[] informacion : this.InformacionPart){
            cad += informacion[0].split(" - ")[1].trim() + " | Asistencia: " + informacion[2] + "%" + " | Nota: " + informacion[1]
                 + " | " + this.verificarCert(Double.parseDouble(informacion[1]), Double.parseDouble(informacion[2])) + "\n";
        }
        return cad;
    }
    private String participanteCertificado(String id, double nota, double parti){
        return id.split(" - ")[0].trim() + " - " + verificarCert(nota, parti);
    }
    
    private String verificarCert(double nota, double parti){
        String cad = "";
        if (nota >= 3.0 && parti >= 80){
            return "CERTIFICADO";
        } else if(nota < 3.0 && parti >= 80){
            return "NO CERTIFICADO  / Nota insuficiente";
        } else if(nota >= 3.0 && parti < 80){
            return "NO CERTIFICADO  / Participacion insuficiente";
        }
        return "NO CERTIFICADO";
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnCertificar;
    private javax.swing.JButton btnValidar;
    private javax.swing.JComboBox<String> cmbCurso;
    private javax.swing.JComboBox<String> cmbParticipante;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField txtNota;
    private javax.swing.JTextField txtPorcentaje;
    private javax.swing.JTextArea txtSalida;
    private javax.swing.JTextArea txtSalida2;
    private javax.swing.JTextArea txtSalida3;
    // End of variables declaration//GEN-END:variables
}
