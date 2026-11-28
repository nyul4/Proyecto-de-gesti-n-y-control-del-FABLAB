package Control;
import java.util.ArrayList;

public class Curso {
    private String nombreCurso;
    private Laboratorio Laboratorio;
    private String fechaInicio;
    private String fechaFin;
    private String horaInicio;
    private String horaFin;
    private int cupo;
    private String poblacionObjetivo;
    private String entidadSolicitante;
    private String estado;
    //private ArrayList<SolicitudInscripcion> MySolicitudesInscripcion;
    private Conciliacion MyConciliacion;
    private String Codigo;
    private String AreaTecnologica;
    private Instructor instructor;
    private ArrayList<MaterialSolicitado> myMaterialSolicitado;

    public Curso() {
    }

    public Curso(String nombreCurso, Laboratorio Laboratorio, String fechaInicio, String fechaFin, String horaInicio, String horaFin, int cupo, String poblacionObjetivo, String entidadSolicitante, String estado, /*ArrayList<SolicitudInscripcion> MySolicitudesInscripcion,*/ Conciliacion MyConciliacion, String Codigo, String AreaTecnologica, Instructor instructor, ArrayList<MaterialSolicitado> myMaterialSolicitado) {
        this.nombreCurso = nombreCurso;
        this.Laboratorio = Laboratorio;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.cupo = cupo;
        this.poblacionObjetivo = poblacionObjetivo;
        this.entidadSolicitante = entidadSolicitante;
        this.estado = estado;
        //this.MySolicitudesInscripcion = MySolicitudesInscripcion;
        this.MyConciliacion = MyConciliacion;
        this.Codigo = Codigo;
        this.AreaTecnologica = AreaTecnologica;
        this.instructor = instructor;
        this.myMaterialSolicitado = new ArrayList<>();
        this.myMaterialSolicitado = myMaterialSolicitado;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public Laboratorio getLaboratorio() {
        return Laboratorio;
    }

    public void setLaboratorio(Laboratorio Laboratorio) {
        this.Laboratorio = Laboratorio;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public String getPoblacionObjetivo() {
        return poblacionObjetivo;
    }

    public void setPoblacionObjetivo(String poblacionObjetivo) {
        this.poblacionObjetivo = poblacionObjetivo;
    }

    public String getEntidadSolicitante() {
        return entidadSolicitante;
    }

    public void setEntidadSolicitante(String entidadSolicitante) {
        this.entidadSolicitante = entidadSolicitante;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    /*
    public ArrayList<SolicitudInscripcion> getMySolicitudesInscripcion() {
        return MySolicitudesInscripcion;
    }

    public void setMySolicitudesInscripcion(ArrayList<SolicitudInscripcion> MySolicitudesInscripcion) {
        this.MySolicitudesInscripcion = MySolicitudesInscripcion;
    }
    */
    public Conciliacion getMyConciliacion() {
        return MyConciliacion;
    }

    public void setMyConciliacion(Conciliacion MyConciliacion) {
        this.MyConciliacion = MyConciliacion;
    }

    public String getCodigo() {
        return Codigo;
    }

    public void setCodigo(String Codigo) {
        this.Codigo = Codigo;
    }

    public String getAreaTecnologica() {
        return AreaTecnologica;
    }

    public void setAreaTecnologica(String AreaTecnologica) {
        this.AreaTecnologica = AreaTecnologica;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public ArrayList<MaterialSolicitado> getMyMaterialSolicitado() {
        return myMaterialSolicitado;
    }

    public void setMyMaterialSolicitado(ArrayList<MaterialSolicitado> myMaterialSolicitado) {
        this.myMaterialSolicitado = myMaterialSolicitado;
    }

}
