package Control;
import java.util.ArrayList;

public class Instructor extends Persona{
    private ArrayList<String[]> horario;
    private Conciliacion myConciliacion;

    public Instructor() {
    }

    public Instructor(ArrayList<String[]> horario, Conciliacion myConciliacion) {
        this.horario = horario;
        this.myConciliacion = myConciliacion;
    }

    public Instructor(ArrayList<String[]> horario, Conciliacion myConciliacion, String identificacion, String nombre, String telefono, String Correo, String Rol) {
        super(identificacion, nombre, telefono, Correo, Rol);
        this.horario = horario;
        this.myConciliacion = myConciliacion;
    }

    public ArrayList<String[]> getHorario() {
        return horario;
    }

    public void setHorario(ArrayList<String[]> horario) {
        this.horario = horario;
    }

    public Conciliacion getMyConciliacion() {
        return myConciliacion;
    }

    public void setMyConciliacion(Conciliacion myConciliacion) {
        this.myConciliacion = myConciliacion;
    }

}