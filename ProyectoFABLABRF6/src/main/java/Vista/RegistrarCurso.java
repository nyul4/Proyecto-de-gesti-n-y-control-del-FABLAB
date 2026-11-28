package Vista;
import Control.FabLab;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.TreeSet;

public class RegistrarCurso extends javax.swing.JFrame {
    private FabLab myFabLab;
    private static final DateTimeFormatter F_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter F_HORA =
            DateTimeFormatter.ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegistrarCurso.class.getName());
    public RegistrarCurso(Menu myM) {
        initComponents();
        this.myFabLab = myM.getMyFabLab();
        this.txtCodigoCurso.setText(String.format("C%03d", this.myFabLab.listarCursos() + 1));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtNombreCurso = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cmbTipoLab = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtCodigoCurso = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cmbInstructor = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtCupo = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cmbPoblacionObjetivo = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtSalida = new javax.swing.JTextArea();
        btnRegistrarCurso = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtEntidadSolicitante = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        cmbArea = new javax.swing.JComboBox<>();
        txtFechaInicio = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtFechaFinal = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtHoraInicio = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtHoraFinal = new javax.swing.JTextField();
        btnValidarDispo = new javax.swing.JButton();
        txtDisponibilidad = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Nombre del curso: ");

        jLabel2.setText("Laboratorio: ");

        cmbTipoLab.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>" }));
        cmbTipoLab.setEnabled(false);
        cmbTipoLab.addActionListener(this::cmbTipoLabActionPerformed);

        jLabel3.setText("Codigo: ");

        txtCodigoCurso.setEnabled(false);
        txtCodigoCurso.addActionListener(this::txtCodigoCursoActionPerformed);

        jLabel4.setText("Instructor: ");

        cmbInstructor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>" }));
        cmbInstructor.setEnabled(false);

        jLabel5.setText("Cupo: ");

        txtCupo.setEnabled(false);

        jLabel8.setText("Poblacion objetivo: ");

        cmbPoblacionObjetivo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>", "GENERAL", "VULNERABLE", "EMPRESARIAL" }));
        cmbPoblacionObjetivo.setEnabled(false);

        jScrollPane1.setEnabled(false);

        txtSalida.setEditable(false);
        txtSalida.setColumns(20);
        txtSalida.setRows(5);
        jScrollPane1.setViewportView(txtSalida);

        btnRegistrarCurso.setText("Registar curso");
        btnRegistrarCurso.setEnabled(false);
        btnRegistrarCurso.addActionListener(this::btnRegistrarCursoActionPerformed);

        jLabel11.setText("La hora debe estar en formato de 24 horas (20:00), la fecha debe estar en (DD/MM/AAAA)");

        jLabel12.setText("Entidad solicitante: ");

        txtEntidadSolicitante.setEnabled(false);

        jLabel13.setText("Area tecnologica: ");

        cmbArea.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<NA>", "DRONES", "REALIDAD AUMENTADA", "IMPRESION 3D", "INTERNET DE LAS COSAS", "CONTENIDOS DIGITALES" }));
        cmbArea.setEnabled(false);

        jLabel9.setText("Fecha final: ");

        jLabel10.setText("Fecha inicio: ");

        jLabel6.setText("Hora inicio: ");

        jLabel7.setText("Hora final: ");

        btnValidarDispo.setText("Validar disponibilidad");
        btnValidarDispo.addActionListener(this::btnValidarDispoActionPerformed);

        txtDisponibilidad.setEditable(false);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnRegistrarCurso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(0, 138, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel8)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtEntidadSolicitante)
                            .addComponent(txtNombreCurso)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbInstructor, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbTipoLab, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCupo)
                                    .addComponent(txtCodigoCurso)))
                            .addComponent(cmbPoblacionObjetivo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel10))
                        .addGap(42, 42, 42)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnValidarDispo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtHoraInicio)
                            .addComponent(txtFechaInicio))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtFechaFinal, javax.swing.GroupLayout.DEFAULT_SIZE, 231, Short.MAX_VALUE)
                                    .addComponent(txtHoraFinal)))
                            .addComponent(txtDisponibilidad))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNombreCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHoraInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHoraFinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFechaFinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnValidarDispo)
                    .addComponent(txtDisponibilidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtCodigoCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cmbTipoLab)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cmbInstructor)
                        .addComponent(jLabel5))
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtCupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbPoblacionObjetivo)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtEntidadSolicitante)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addComponent(btnRegistrarCurso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbTipoLabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoLabActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_cmbTipoLabActionPerformed

    private void listarLaboratorios(){
        String horaInicio = this.txtHoraInicio.getText().trim();
        String horaFinal = this.txtHoraFinal.getText().trim();
        String fechaInicio = this.txtFechaInicio.getText().trim();
        String fechaFinal = this.txtFechaFinal.getText().trim();
        String [] labs = this.myFabLab.listarLaboratorios();
        this.cmbTipoLab.removeAllItems();
        this.cmbTipoLab.addItem("<NA>");
        for(int i = 0; i < labs.length; i++){
            if(labs[i] != null && this.myFabLab.horarioDisponible(horaInicio, horaFinal, fechaInicio, fechaFinal, labs[i])){
                this.cmbTipoLab.addItem(labs[i]);
            }
        }
    }
    
    private void listarInstructores(){
        String horaInicio = this.txtHoraInicio.getText().trim();
        String horaFinal = this.txtHoraFinal.getText().trim();
        String fechaInicio = this.txtFechaInicio.getText().trim();
        String fechaFinal = this.txtFechaFinal.getText().trim();
        TreeSet<String> ins = this.myFabLab.listarInstructores();
        this.cmbInstructor.removeAllItems();
        this.cmbInstructor.addItem("<NA>");
        for(String instructor : ins){
            if(ins != null && this.myFabLab.horarioDisponibleIns(horaInicio, horaFinal, fechaInicio, fechaFinal, instructor)){
                this.cmbInstructor.addItem(instructor);
            }
        }
    }
    private void txtCodigoCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoCursoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoCursoActionPerformed

    private void btnRegistrarCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarCursoActionPerformed
        // TODO add your handling code here:
        String nombreC = this.txtNombreCurso.getText().trim();
        String tipoLaboratorio = this.cmbTipoLab.getSelectedItem().toString();
        String codigo = this.txtCodigoCurso.getText().trim();
        String instructor = this.cmbInstructor.getSelectedItem().toString();
        String cupo = this.txtCupo.getText().trim();
        String horaInicio = this.txtHoraInicio.getText().trim();
        String horaFinal = this.txtHoraFinal.getText().trim();
        String fechaInicio = this.txtFechaInicio.getText().trim();
        String fechaFinal = this.txtFechaFinal.getText().trim();
        String poblacion = this.cmbPoblacionObjetivo.getSelectedItem().toString();
        String entidad = this.txtEntidadSolicitante.getText().trim();
        String area = this.cmbArea.getSelectedItem().toString();
        LocalDate fi = null, ff = null;
        LocalTime hi = null, hf = null;
        fi = LocalDate.parse(fechaInicio, F_FECHA);
        ff = LocalDate.parse(fechaFinal, F_FECHA);
        hi = LocalTime.parse(horaInicio, F_HORA);
        hf = LocalTime.parse(horaFinal, F_HORA);
        /*
        if (fi.isBefore(LocalDate.now())){ // viendo la API de java, nos encontramos con esto, que es algo bonito de poner pero no hace falta, estamos indecisos de implementarlo o no, asi que aqui se quedara
            return "LA FECHA DE INICIO NO PUEDE ESTAR EN EL PASADO";
        }
        */
        if(nombreC.isEmpty() || codigo.isEmpty() || cupo.isEmpty() || horaInicio.isEmpty() || horaFinal.isEmpty() || fechaInicio.isEmpty() || fechaFinal.isEmpty() || 
                tipoLaboratorio.equals("<NA>") || instructor.equals("<NA>") || poblacion.equals("<NA>") || entidad.isEmpty() || area.equals("<NA>")){
            this.salidaLimpia("FALTAN VALORES POR SER INGRESADOS");
        } else {
            int numAnterior = this.myFabLab.listarCursos();
            this.salidaSucia(this.myFabLab.registrarCurso(nombreC, tipoLaboratorio, codigo, instructor, cupo, horaInicio, horaFinal, fechaInicio, fechaFinal, poblacion, entidad, area));
            this.txtCodigoCurso.setText(String.format("C%03d", this.myFabLab.listarCursos() + 1));
            int numActual = this.myFabLab.listarCursos();
            if (numActual > numAnterior){
                this.txtFechaFinal.setEnabled(true);
                this.txtFechaInicio.setEnabled(true);
                this.txtHoraFinal.setEnabled(true);
                this.txtHoraInicio.setEnabled(true);
                this.btnRegistrarCurso.setEnabled(false);
                this.cmbArea.setEnabled(false);
                this.cmbInstructor.setEnabled(false);
                this.cmbPoblacionObjetivo.setEnabled(false);
                this.cmbTipoLab.setEnabled(false);
                this.txtCupo.setEnabled(false);
                this.txtEntidadSolicitante.setEnabled(false);
                this.btnValidarDispo.setEnabled(true);
                this.txtDisponibilidad.setText("");
                this.txtNombreCurso.setText("");
                this.txtFechaFinal.setText("");
                this.txtFechaInicio.setText("");
                this.txtHoraFinal.setText("");
                this.txtHoraInicio.setText("");
                this.cmbArea.setSelectedIndex(0);
                this.cmbInstructor.setSelectedIndex(0);
                this.cmbPoblacionObjetivo.setSelectedIndex(0);
                this.cmbTipoLab.setSelectedIndex(0);
            }
        }
        
    }//GEN-LAST:event_btnRegistrarCursoActionPerformed

    private void btnValidarDispoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValidarDispoActionPerformed
        String horaInicio = this.txtHoraInicio.getText().trim();
        String horaFinal = this.txtHoraFinal.getText().trim();
        String fechaInicio = this.txtFechaInicio.getText().trim();
        String fechaFinal = this.txtFechaFinal.getText().trim();
        LocalDate fi = null, ff = null;
        LocalTime hi = null, hf = null;
        try {
            fi = LocalDate.parse(fechaInicio, F_FECHA);
            ff = LocalDate.parse(fechaFinal, F_FECHA);
            hi = LocalTime.parse(horaInicio, F_HORA);
            hf = LocalTime.parse(horaFinal, F_HORA);
        } catch (DateTimeParseException e){
            this.txtDisponibilidad.setText("FECHA U HORA INVALIDA. USE dd/MM/yyyy (ej: 26/12/2026) Y HH:mm (ej: 14:30)");
            return;
        }
        if (!hf.isAfter(hi)){
            this.txtDisponibilidad.setText("LA HORA FINAL DEBE SER POSTERIOR A LA HORA INICIAL");
            return;
        }
        if (ff.isBefore(fi)){
            this.txtDisponibilidad.setText("LA FECHA FINAL NO PUEDE SER ANTERIOR A LA FECHA INICIAL");
            return;
        }
        this.txtDisponibilidad.setText("FECHA Y HORA VALIDOS");
        this.listarLaboratorios();
        this.listarInstructores();
        this.txtFechaFinal.setEnabled(false);
        this.txtFechaInicio.setEnabled(false);
        this.txtHoraFinal.setEnabled(false);
        this.txtHoraInicio.setEnabled(false);
        this.btnRegistrarCurso.setEnabled(true);
        this.cmbArea.setEnabled(true);
        this.cmbInstructor.setEnabled(true);
        this.cmbPoblacionObjetivo.setEnabled(true);
        this.cmbTipoLab.setEnabled(true);
        this.txtCupo.setEnabled(true);
        this.txtEntidadSolicitante.setEnabled(true);
        this.btnValidarDispo.setEnabled(false);
    }//GEN-LAST:event_btnValidarDispoActionPerformed
    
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
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegistrarCurso;
    private javax.swing.JButton btnValidarDispo;
    private javax.swing.JComboBox<String> cmbArea;
    private javax.swing.JComboBox<String> cmbInstructor;
    private javax.swing.JComboBox<String> cmbPoblacionObjetivo;
    private javax.swing.JComboBox<String> cmbTipoLab;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtCodigoCurso;
    private javax.swing.JTextField txtCupo;
    private javax.swing.JTextField txtDisponibilidad;
    private javax.swing.JTextField txtEntidadSolicitante;
    private javax.swing.JTextField txtFechaFinal;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JTextField txtHoraFinal;
    private javax.swing.JTextField txtHoraInicio;
    private javax.swing.JTextField txtNombreCurso;
    private javax.swing.JTextArea txtSalida;
    // End of variables declaration//GEN-END:variables
}
