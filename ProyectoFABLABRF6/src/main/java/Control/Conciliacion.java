/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

/**
 *
 * @author Usuario
 */
public class Conciliacion {
    private int cantidadRecibida;
    private String recursoRecibido;
    private String estadoRecurso;
    private int cantidadRecurso;
    private MaterialSolicitado MyMaterialSolicitado[];

    public Conciliacion() {
    }

    public Conciliacion(int cantidadRecibida, String recursoRecibido, String estadoRecurso, int cantidadRecurso, MaterialSolicitado[] MyMaterialSolicitado) {
        this.cantidadRecibida = cantidadRecibida;
        this.recursoRecibido = recursoRecibido;
        this.estadoRecurso = estadoRecurso;
        this.cantidadRecurso = cantidadRecurso;
        this.MyMaterialSolicitado = MyMaterialSolicitado;
    }

    public int getCantidadRecibida() {
        return cantidadRecibida;
    }

    public String getRecursoRecibido() {
        return recursoRecibido;
    }

    public String getEstadoRecurso() {
        return estadoRecurso;
    }

    public int getCantidadRecurso() {
        return cantidadRecurso;
    }

    public MaterialSolicitado[] getMyMaterialSolicitado() {
        return MyMaterialSolicitado;
    }

    public void setCantidadRecibida(int cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
    }

    public void setRecursoRecibido(String recursoRecibido) {
        this.recursoRecibido = recursoRecibido;
    }

    public void setEstadoRecurso(String estadoRecurso) {
        this.estadoRecurso = estadoRecurso;
    }

    public void setCantidadRecurso(int cantidadRecurso) {
        this.cantidadRecurso = cantidadRecurso;
    }

    public void setMyMaterialSolicitado(MaterialSolicitado[] MyMaterialSolicitado) {
        this.MyMaterialSolicitado = MyMaterialSolicitado;
    }

    @Override
    public String toString() {
        return "Conciliacion{" + "cantidadRecibida=" + cantidadRecibida + ", recursoRecibido=" + recursoRecibido + ", estadoRecurso=" + estadoRecurso + ", cantidadRecurso=" + cantidadRecurso + ", MyMaterialSolicitado=" + MyMaterialSolicitado + '}';
    }
    
    
    
}
