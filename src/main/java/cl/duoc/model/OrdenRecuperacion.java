package cl.duoc.model;

public abstract class OrdenRecuperacion {

    private int codigo;
    private String descripcion;
    private int cantidadEquipos;
    private String estado;
    private Solicitante solicitante;

    public static final String[] ESTADO = {"Pendiente", "En proceso", "Finalizada"};

    protected OrdenRecuperacion(int codigo, String descripcion, int cantidadEquipos,
                                String estado, Solicitante solicitante) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidadEquipos = cantidadEquipos;
        this.estado = estado;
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
        } else if (cantidadEquipos > 100) {
            throw new IllegalArgumentException("La cantidad de equipos no puede ser mayor a 100."); //parte de requerimiento C7
        }
        this.cantidadEquipos = cantidadEquipos;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El tipo de entrega no puede ser nulo.");
        }
        String valorLimpio = estado.trim();
        for (String opcion : ESTADO) {
            if (opcion.equalsIgnoreCase(valorLimpio)) {
                this.estado = opcion;
                return;
            }
        }
    }

    public Solicitante getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Solicitante solicitante) {
        this.solicitante = solicitante;
    }
}
