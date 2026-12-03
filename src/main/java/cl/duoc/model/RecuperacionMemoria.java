package cl.duoc.model;

public class RecuperacionMemoria extends OrdenRecuperacion{

    private static final String[] ENTREGA = {"Digital", "Copia Física"};

    private String medio;
    private String entrega;

    public RecuperacionMemoria(int numeroCodigo, String descripcion, int cantidadEquipos, Solicitante solicitante, String estado, String medio, String entrega) {
        super(numeroCodigo, descripcion, cantidadEquipos, solicitante, estado);
        this.medio = medio;
        this.entrega = entrega;
    }
    public static String[] getEntregaOpciones() {
        return ENTREGA.clone(); // Evita que codigo externo modifique los elementos originales de ENTREGA para el comboBox de la interfaz
    }

    public String getMedio() {
        return medio;
    }

    public void setMedio(String medio) {
        if (medio == null || medio.isBlank()) {
            throw new IllegalArgumentException("El medio no puede estar vacío.");
        }
        this.medio = medio.trim();
    }

    public String getEntrega() {
        return entrega;
    }

    public void setEntrega(String entrega) {
        if (entrega == null) {
            throw new IllegalArgumentException("El tipo de entrega no puede ser nulo.");
        }
        String valorLimpio = entrega.trim(); // esto es para limpiar los espacios en bordes
        for (String opcion : ENTREGA) { // recorremos para que cada opcion valida sea "digital" o "Copia fisica"
            if (opcion.equalsIgnoreCase(valorLimpio)) {
                this.entrega = opcion;
                return;
            }
        }
        throw new IllegalArgumentException("La entrega debe ser Digital o Copia Física.");
    }

    @Override
    // USB: $2.000; SD: $3.500; digital: $0; copia física: $500.
    public double calcularValor() {
        int tarifaMedio;
        if ("USB".equalsIgnoreCase(medio)) {
            tarifaMedio = 2000;
        } else if ("SD".equalsIgnoreCase(medio)) {
            tarifaMedio = 3500;
        } else {
            throw new IllegalArgumentException("Medio no valido para el cálculo: " + medio);
        }

        int recargoEntrega;
        if ("Copia Física".equalsIgnoreCase(entrega) || "Copia Fisica".equalsIgnoreCase(entrega)) {
            recargoEntrega = 500;
        } else if ("Digital".equalsIgnoreCase(entrega)) {
            recargoEntrega = 0;
        } else {
            throw new IllegalArgumentException("Tipo de entrega no valido para el calculo:" + entrega);
        }
        // cantidad de equipos × (tarifa por medio + recargo por entrega).
        return getCantidadEquipos() * (tarifaMedio + recargoEntrega);

    }

    @Override
    public String obtenerResumen() {
        return "Código: " + getCodigoFormateado()
                + " | Memoria - Medio: " + medio
                + " | Entrega: " + entrega
                + " | Equipos: " + getCantidadEquipos()
                + " | Estado: " + getEstado()
                + " | Valor: $" + calcularValor();
    }
}