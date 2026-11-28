package Control;
public class MaterialSolicitado{
    private Recurso recursoCurso;
    private int cantidadEntregada;
    private int cantidadB;
    private int cantidadD;
    private int cantidadP;
    private int valorU = 0;
    private double valorDaño = 0;

    public MaterialSolicitado() {
    }

    public MaterialSolicitado(Recurso recursoCurso, int cantidadEntregada, int cantidadB, int cantidadD, int cantidadP) {
        this.recursoCurso = recursoCurso;
        this.cantidadEntregada = cantidadEntregada;
        this.cantidadB = cantidadB;
        this.cantidadD = cantidadD;
        this.cantidadP = cantidadP;
        this.valorU = recursoCurso.getValorUnitario();
        this.valorDaño = valorU * 0.30;
    }

    public Recurso getRecursoCurso() {
        return recursoCurso;
    }

    public void setRecursoCurso(Recurso recursoCurso) {
        this.recursoCurso = recursoCurso;
    }

    public int getCantidadEntregada() {
        return cantidadEntregada;
    }

    public void setCantidadEntregada(int cantidadEntregada) {
        this.cantidadEntregada = cantidadEntregada;
    }

    public int getCantidadB() {
        return cantidadB;
    }

    public void setCantidadB(int cantidadB) {
        this.cantidadB = cantidadB;
    }

    public int getCantidadD() {
        return cantidadD;
    }

    public void setCantidadD(int cantidadD) {
        this.cantidadD = cantidadD;
    }

    public int getCantidadP() {
        return cantidadP;
    }

    public void setCantidadP(int cantidadP) {
        this.cantidadP = cantidadP;
    }

    public int getValorU() {
        return valorU;
    }

    public void setValorU(int valorU) {
        this.valorU = valorU;
    }

    public double getValorDaño() {
        return valorDaño;
    }

    public void setValorDaño(double valorDaño) {
        this.valorDaño = valorDaño;
    }
    
}
