package Control;

public class SolicitudInscripcion {
    private String numInscripcion;
    private String fechaInscripcion;
    private Participante participante;
    private Curso cursoFormacion; //
    private float porcentajeAsistencia;
    private float notaFinal;
    private String estado;
    private boolean certificado;
    private String causaNoCertificado;

    public SolicitudInscripcion() {
    }

    public SolicitudInscripcion(String numInscripcion, String fechaInscripcion, Participante participante, Curso cursoFormacion, float porcentajeAsistencia, float notaFinal, String estado, boolean certificado, String causaNoCertificado) {
        this.numInscripcion = numInscripcion;
        this.fechaInscripcion = fechaInscripcion;
        this.participante = participante;
        this.cursoFormacion = cursoFormacion;
        this.porcentajeAsistencia = porcentajeAsistencia;
        this.notaFinal = notaFinal;
        this.estado = estado;
        this.certificado = certificado;
        this.causaNoCertificado = causaNoCertificado;
    }

    public String getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(String numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(String fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public Participante getParticipante() {
        return participante;
    }

    public void setParticipante(Participante participante) {
        this.participante = participante;
    }

    public Curso getCursoFormacion() {
        return cursoFormacion;
    }

    public void setCursoFormacion(Curso cursoFormacion) {
        this.cursoFormacion = cursoFormacion;
    }

    public float getPorcentajeAsistencia() {
        return porcentajeAsistencia;
    }

    public void setPorcentajeAsistencia(float porcentajeAsistencia) {
        this.porcentajeAsistencia = porcentajeAsistencia;
    }

    public float getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(float notaFinal) {
        this.notaFinal = notaFinal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isCertificado() {
        return certificado;
    }

    public void setCertificado(boolean certificado) {
        this.certificado = certificado;
    }

    public String getCausaNoCertificado() {
        return causaNoCertificado;
    }

    public void setCausaNoCertificado(String causaNoCertificado) {
        this.causaNoCertificado = causaNoCertificado;
    }

}
