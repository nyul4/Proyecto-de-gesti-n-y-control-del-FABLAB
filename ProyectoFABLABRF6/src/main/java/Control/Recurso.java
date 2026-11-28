package Control;

public class Recurso {
    private String recursoId;
    private String descripcion;
    private String tipoRecurso; //Equipo y material
    private int [] cantidades; // 0: Existencias, 1: En uso, 2: Disponible, 3: Dañado, 4: Fuera de servicio
    private int valorUnitario;
    private String estado; // DISPONIBLE, DAÑADO, EN USO
    private int cantidadDisponible;
    
    public Recurso() {
    }

    public Recurso(String recursoId, String descripcion, String tipoRecurso, int[] cantidades, int valorUnitario, String estado, int cantidadDisponible) {
        this.recursoId = recursoId;
        this.descripcion = descripcion;
        this.tipoRecurso = tipoRecurso;
        this.cantidades = cantidades.clone();
        this.valorUnitario = valorUnitario;
        this.estado = estado;
        this.cantidadDisponible = cantidadDisponible;
    }

    public String getRecursoId() {
        return recursoId;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipoRecurso() {
        return tipoRecurso;
    }

    public int[] getCantidades() {
        return cantidades;
    }

    public int getValorUnitario() {
        return valorUnitario;
    }

    public String getEstado() {
        return estado;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setRecursoId(String recursoId) {
        this.recursoId = recursoId;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setTipoRecurso(String tipoRecurso) {
        this.tipoRecurso = tipoRecurso;
    }

    public void setCantidades(int[] cantidades) {
        this.cantidades = cantidades;
    }

    public void setValorUnitario(int valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Recurso{");
        sb.append("recursoId=").append(recursoId);
        sb.append(", descripcion=").append(descripcion);
        sb.append(", tipoRecurso=").append(tipoRecurso);
        sb.append(", cantidades=").append(cantidades);
        sb.append(", valorUnitario=").append(valorUnitario);
        sb.append(", estado=").append(estado);
        sb.append(", cantidadDisponible=").append(cantidadDisponible);
        sb.append('}');
        return sb.toString();
    }
    
}