package cl.duoc.model;

public class RecuperacionMemoria extends OrdenRecuperacion implements Resumible{

    private static final String[] ENTREGA = {"Digital", "Copia Física"};

    private String medio;
    private String entrega;

    public RecuperacionMemoria(int codigo, String descripcion, int cantidadEquipos, Solicitante solicitante, String medio, String entrega) {
        super(codigo, descripcion, cantidadEquipos, solicitante);
        this.medio = medio;
        this.entrega = entrega;
    }

    @Override
    public String getEstado() {
        return "";
    }

    @Override
    public void obtenerResumen() {

    }

    @Override
    public double calcularValor() {
        return 0;
    }
}
