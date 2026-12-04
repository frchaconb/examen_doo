package cl.duoc.model;

import java.util.regex.Pattern;

public class Solicitante {

    private int codigoSoli;
    private String nombre;
    private String correo;

    // falta definir los formatos
    private static final String FORMATO_CODIGO = "ENT-";
    private static final String FORMATO_CORREO = "";

    public Solicitante(int codigoSoli, String nombre, String correo) {
        this.codigoSoli = codigoSoli;
        this.nombre = nombre;
        this.correo = correo;
    }

    public int getCodigoSoli() {
        return codigoSoli;
    }

    //falta definir autoincrementable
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
        if (correo != null && Pattern.matches(FORMATO_CORREO, correo)) { //Nos aseguramos de que el correo no sea nulo
            this.correo = correo;                                        // y cumpla con el formato.
        } else {
            throw new IllegalArgumentException("El correo no tiene formato valido.");
        }
    }
}
