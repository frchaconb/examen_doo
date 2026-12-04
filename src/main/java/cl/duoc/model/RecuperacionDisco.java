package cl.duoc.model;

public class RecuperacionDisco extends OrdenRecuperacion implements Resumible{

    private int gigabytes;
    private String prioridad;

    public RecuperacionDisco(int numeroCodigo, String descripcion, int cantidadEquipos, String estado,
                             Solicitante solicitante, int gigabytes, String prioridad) {
        super(numeroCodigo, descripcion, cantidadEquipos, estado, solicitante);
        this.gigabytes = gigabytes;
        this.prioridad = prioridad;
    }

    public int getGigabytes() {
        return gigabytes;
    }

    public void setGigabytes(int gigabytes) {
        if (gigabytes <= 0) {
            throw new IllegalArgumentException("La cantidad de gigabytes debe ser mayor que 0.");
        }
        this.gigabytes = gigabytes;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        if (prioridad == null || (!prioridad.equalsIgnoreCase("Normal")
                && !prioridad.equalsIgnoreCase("Urgente"))) {
            throw new IllegalArgumentException("La prioridad debe ser Normal o Urgente.");
        }
        if (prioridad.equalsIgnoreCase("Urgente")) {
            this.prioridad = "Urgente";
        } else {
            this.prioridad = "Normal";
        }
    }


    @Override
    //cantidad de equipos × gigabytes × tarifa ($50 para normal, $150 para urgente).
    public double calcularValor() {
        int tarifa;
        if ("Urgente".equalsIgnoreCase(prioridad)) {
            tarifa = 150;
        } else {
            tarifa = 50;
        }
        return getCantidadEquipos() * gigabytes * (double) tarifa;
    }

    public String getCodigoFormateado() {
        return String.valueOf(getCodigo());
    }

    @Override
    public String obtenerResumen() {
        return "Código: " + getCodigoFormateado()
                + " | Disco: " + gigabytes + " GB"
                + " | Prioridad: " + prioridad
                + " | Equipos: " + getCantidadEquipos()
                + " | Estado: " + getEstado()
                + " | Valor: $" + calcularValor();
    }

}
