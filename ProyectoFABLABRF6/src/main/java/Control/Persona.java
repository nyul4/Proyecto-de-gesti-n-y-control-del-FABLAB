package Control;
import java.util.ArrayList;

public class Persona {
    private String identificacion;
    private String nombre;
    private String telefono;
    private String Correo;
    //private Curso myCurso;
    private String Rol;
    //private ArrayList<SolicitudInscripcion> mySolicitudes;

    public Persona() {
    }

    public Persona(String identificacion, String nombre, String telefono, String Correo, /*Curso myCurso,*/ String Rol/*, ArrayList<SolicitudInscripcion> mySolicitudes*/) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.telefono = telefono;
        this.Correo = Correo;
        //this.myCurso = myCurso;
        this.Rol = Rol;
        //this.mySolicitudes = mySolicitudes;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }
/*
    public Curso getMyCurso() {
        return myCurso;
    }

    public void setMyCurso(Curso myCurso) {
        this.myCurso = myCurso;
    }
*/
    public String getRol() {
        return Rol;
    }

    public void setRol(String Rol) {
        this.Rol = Rol;
    }
/*
    public ArrayList<SolicitudInscripcion> getMySolicitudes() {
        return mySolicitudes;
    }

    public void setMySolicitudes(ArrayList<SolicitudInscripcion> mySolicitudes) {
        this.mySolicitudes = mySolicitudes;
    }
   */ 
}
