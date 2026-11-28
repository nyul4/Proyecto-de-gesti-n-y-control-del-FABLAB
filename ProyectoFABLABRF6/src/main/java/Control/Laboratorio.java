package Control;

import java.util.*;
public class Laboratorio {
    private String codigo;
    private String nombre;
    private String tipoLaboratorio;
    private int capMaxima;
    private String estado;
    private ArrayList<Recurso> myRecursosLab;
    private ArrayList<String[]> horario;

    public Laboratorio() {
    }

    public Laboratorio(String codigo, String nombre, String tipoLaboratorio, int capMaxima, String estado, ArrayList<Recurso> myRecursosLab, ArrayList<String[]> horario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipoLaboratorio = tipoLaboratorio;
        this.capMaxima = capMaxima;
        this.estado = estado;
        this.myRecursosLab = new ArrayList<>();
        this.myRecursosLab = myRecursosLab;
        this.horario = new ArrayList<>();
        this.horario = horario;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoLaboratorio() {
        return tipoLaboratorio;
    }

    public void setTipoLaboratorio(String tipoLaboratorio) {
        this.tipoLaboratorio = tipoLaboratorio;
    }

    public int getCapMaxima() {
        return capMaxima;
    }

    public void setCapMaxima(int capMaxima) {
        this.capMaxima = capMaxima;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ArrayList<Recurso> getMyRecursosLab() {
        return myRecursosLab;
    }

    public void setMyRecursosLab(ArrayList<Recurso> myRecursosLab) {
        this.myRecursosLab = myRecursosLab;
    }

    public ArrayList<String[]> getHorario() {
        return horario;
    }

    public void setHorario(ArrayList<String[]> horario) {
        this.horario = horario;
    }

}
