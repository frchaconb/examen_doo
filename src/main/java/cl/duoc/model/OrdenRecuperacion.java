package cl.duoc.model;

public abstract class OrdenRecuperacion {

    private int codigo;
    private String descripcion;
    private int cantidadEquipos;
    private Solicitante solicitante;

    protected OrdenRecuperacion(int codigo, String descripcion, int cantidadEquipos, Solicitante solicitante) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidadEquipos = cantidadEquipos;
        this.solicitante = solicitante;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo < 0) {
            throw new IllegalArgumentException("El codigo no puede ser negativo.");
        }
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.descripcion = descripcion.trim(); // agregue trim para eliminar espacios
    }

    public int getCantidadEquipos() {
        return cantidadEquipos;
    }

    public void setCantidadEquipos(int cantidadEquipos) {
        if (cantidadEquipos < 0) {
            throw new IllegalArgumentException("La cantidad de equipos no puede ser negativa.");
        }
        this.cantidadEquipos = cantidadEquipos;
    }

    public Solicitante getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Solicitante solicitante) {
        this.solicitante = solicitante;
    }

    public abstract String getEstado();
}
