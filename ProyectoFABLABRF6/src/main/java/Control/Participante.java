package Control;
import java.util.ArrayList;

public class Participante extends Persona{
    private String comunidadUFPS; // DOCENTE_UFPS, ESTUDIANTE_UFPS, N/A
    private String organizacion;
    private String grupoPoblacional; // general, vulnerable o empresarial

    public Participante() {
    }

    public Participante(String comunidadUFPS, String organizacion, String grupoPoblacional) {
        this.comunidadUFPS = comunidadUFPS;
        this.organizacion = organizacion;
        this.grupoPoblacional = grupoPoblacional;
    }

    public Participante(String comunidadUFPS, String organizacion, String grupoPoblacional, String identificacion, String nombre, String telefono, String Correo, Curso myCurso, String Rol, ArrayList<SolicitudInscripcion> mySolicitudes) {
        super(identificacion, nombre, telefono, Correo,/* myCurso,*/ Rol/*, mySolicitudes*/);
        this.comunidadUFPS = comunidadUFPS;
        this.organizacion = organizacion;
        this.grupoPoblacional = grupoPoblacional;
    }

    public String getComunidadUFPS() {
        return comunidadUFPS;
    }

    public void setComunidadUFPS(String comunidadUFPS) {
        this.comunidadUFPS = comunidadUFPS;
    }

    public String getOrganizacion() {
        return organizacion;
    }

    public void setOrganizacion(String organizacion) {
        this.organizacion = organizacion;
    }

    public String getGrupoPoblacional() {
        return grupoPoblacional;
    }

    public void setGrupoPoblacional(String grupoPoblacional) {
        this.grupoPoblacional = grupoPoblacional;
    }

}