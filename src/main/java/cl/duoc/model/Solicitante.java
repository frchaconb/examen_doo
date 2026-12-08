package cl.duoc.model;

import java.util.regex.Pattern;

public class Solicitante {

    private int codigoSoli;
    private String nombre;
    private String correo;

    // falta definir los formatos
    private static final String FORMATO_CODIGO = "^ENT-\\d{4}$";
    private static final String FORMATO_CORREO = "^[^@\\s]+@gmail\\.com$"; //FORMATOS AGREGADOS
    private static int incrementable = 1;

    public Solicitante(int codigoSoli, String nombre, String correo) {
        this.codigoSoli = codigoSoli;
        this.nombre = nombre;
        this.correo = correo;
    }
    //incrementable ya definido

    public static int siguienteCodigo() {
        return incrementable++;
    }
    public int getCodigoSoli() {
        return codigoSoli;
    }
    public void setCodigoSoli(int codigoSoli) {
        if (codigoSoli < 0) {
            throw new IllegalArgumentException("El codigo no puede ser negativo.");
        }
        this.codigoSoli = codigoSoli;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo != null && Pattern.matches(FORMATO_CORREO, correo.trim())){ //Nos aseguramos de que el correo no sea nulo
            this.correo = correo;                                              // y cumpla con el formato.
        } else {
            throw new IllegalArgumentException("El correo no tiene formato valido.");
        }
    }
}
