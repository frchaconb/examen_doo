package cl.duoc.model;

public class RecuperacionDisco extends OrdenRecuperacion implements Resumible{

    public static final String[] PRIORIDAD = {"Normal", "Urgente"};

    private int gigabytes;
    private String prioridad;

    public RecuperacionDisco(int codigo, String descripcion, int cantidadEquipos, Solicitante solicitante, int gigabytes, String prioridad) {
        super(codigo, descripcion, cantidadEquipos, solicitante);
        this.gigabytes = gigabytes;
        this.prioridad = prioridad;
    }

    @Override
    public String getEstado() {
        return "";
    }

    @Override
    public void obtenerResumen() {

    }

    @Override
    public double calcularValor(int tarifa) {
        int = getCantidadEquipos() *;
    }
}
